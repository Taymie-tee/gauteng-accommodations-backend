package com.gauteng.api.application;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

/**
 * Runs against H2 in MySQL mode with the real Flyway migrations.
 * Each test is transactional, so its data is rolled back afterwards.
 */
@SpringBootTest
@ActiveProfiles("test")
@Transactional
class ApplicationApiTest {

    private static final String PRIVACY_VERSION = "2026-12-draft";

    private static final String VALID_BODY = """
            {
              "propertyId": "hatfield-001",
              "roomType": "SINGLE",
              "moveInDate": "2030-01-15",
              "fullName": "Ada Lovelace",
              "mobileNumber": "+27 71 234 5678",
              "email": "Ada@Example.com",
              "southAfricanCitizen": true,
              "studyStatus": "STUDENT",
              "institutionName": "University of Pretoria",
              "fundingSource": "PARENT_OR_GUARDIAN",
              "furniturePreference": "NONE",
              "emergencyContactName": "Charles Babbage",
              "emergencyContactMobile": "071 765 4321",
              "emergencyContactRelationship": "Friend",
              "privacyNoticeVersion": "2026-12-draft",
              "accuracyConfirmed": true,
              "noGuaranteeAcknowledged": true,
              "consentGiven": true,
              "accommodationViewed": true,
              "costsAcknowledged": true
            }
            """;

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private JdbcTemplate jdbc;

    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.webAppContextSetup(context).build();
        // Seed data is inactive; publish one property for the happy path.
        jdbc.update("UPDATE property SET active = TRUE WHERE id = ?", "hatfield-001");
    }

    private org.springframework.test.web.servlet.ResultActions submit(String body) throws Exception {
        return mvc.perform(post("/api/applications")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body));
    }

    private static String replace(String from, String to) {
        if (!VALID_BODY.contains(from)) {
            throw new IllegalArgumentException("Test body does not contain: " + from);
        }
        return VALID_BODY.replace(from, to);
    }

    @Test
    void acceptsValidApplicationAndReturnsReferenceNumber() throws Exception {
        submit(VALID_BODY)
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.referenceNumber").value(org.hamcrest.Matchers.matchesPattern("GA-[A-Z2-9]{8}")))
                .andExpect(jsonPath("$.status").value("RECEIVED"));
    }

    @Test
    void storesNormalisedContactDetails() throws Exception {
        submit(VALID_BODY).andExpect(status().isCreated());

        String mobile = jdbc.queryForObject(
                "SELECT mobile_number FROM application WHERE full_name = 'Ada Lovelace'", String.class);
        String email = jdbc.queryForObject(
                "SELECT email FROM application WHERE full_name = 'Ada Lovelace'", String.class);
        org.assertj.core.api.Assertions.assertThat(mobile).isEqualTo("+27712345678");
        org.assertj.core.api.Assertions.assertThat(email).isEqualTo("ada@example.com");
    }

    @Test
    void reportsEachInvalidFieldWithoutStoringAnything() throws Exception {
        String body = replace("\"fullName\": \"Ada Lovelace\"", "\"fullName\": \"   \"")
                .replace("\"Ada@Example.com\"", "\"not-an-email\"");

        submit(body)
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.fullName").exists())
                .andExpect(jsonPath("$.errors.email").exists());

        org.assertj.core.api.Assertions.assertThat(
                jdbc.queryForObject("SELECT COUNT(*) FROM application", Integer.class)).isZero();
    }

    @Test
    void rejectsPhoneNumbersWithTooFewDigits() throws Exception {
        submit(replace("\"+27 71 234 5678\"", "\"12-34\""))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.mobileNumber").exists());
    }

    @Test
    void rejectsInactiveProperty() throws Exception {
        submit(replace("\"hatfield-001\"", "\"midrand-001\""))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.propertyId").exists());
    }

    @Test
    void rejectsUnknownProperty() throws Exception {
        submit(replace("\"hatfield-001\"", "\"does-not-exist\""))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.propertyId").exists());
    }

    @Test
    void requiresNationalityForNonSouthAfricanCitizens() throws Exception {
        submit(replace("\"southAfricanCitizen\": true", "\"southAfricanCitizen\": false"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.nationality").exists());
    }

    @Test
    void acceptsNonSouthAfricanCitizenWithNationality() throws Exception {
        String body = replace("\"southAfricanCitizen\": true", "\"southAfricanCitizen\": false")
                .replace("\"studyStatus\"", "\"nationality\": \"Zimbabwean\",\n  \"studyStatus\"");
        submit(body).andExpect(status().isCreated());
    }

    @Test
    void requiresFundingDescriptionWhenFundingIsOther() throws Exception {
        submit(replace("\"PARENT_OR_GUARDIAN\"", "\"OTHER\""))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.fundingDescription").exists());
    }

    @Test
    void requiresLeaseConfirmationForFurniture() throws Exception {
        submit(replace("\"furniturePreference\": \"NONE\"", "\"furniturePreference\": \"USED\""))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.furnitureLeaseConfirmed").exists());
    }

    @Test
    void requiresConsentDeclaration() throws Exception {
        submit(replace("\"consentGiven\": true", "\"consentGiven\": false"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.consentGiven").exists());
    }

    @Test
    void rejectsSubmissionAgainstOutdatedPrivacyNotice() throws Exception {
        submit(replace("\"privacyNoticeVersion\": \"" + PRIVACY_VERSION + "\"",
                "\"privacyNoticeVersion\": \"2020-01-old\""))
                .andExpect(status().isConflict());
    }

    @Test
    void listsOnlyActiveProperties() throws Exception {
        mvc.perform(get("/api/properties"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].id").value("hatfield-001"))
                .andExpect(jsonPath("$[0].description").exists())
                .andExpect(jsonPath("$[0].rentSingle").value(2500));
    }
}
