package com.gauteng.api.application;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Application submission. The ID number is deliberately absent: it is not
 * collected until the business and privacy requirements are approved.
 */
public record ApplicationRequest(
        @NotBlank @Size(max = 64) String propertyId,
        @NotNull RoomType roomType,
        @NotNull @FutureOrPresent LocalDate moveInDate,

        @NotBlank @Size(max = 120) String fullName,
        @NotBlank @Size(max = 25) @Pattern(regexp = ApplicationPatterns.PHONE) String mobileNumber,
        @NotBlank @Size(max = 254) @Email String email,
        @NotNull Boolean southAfricanCitizen,
        @Size(max = 60) String nationality,

        @NotNull StudyStatus studyStatus,
        @Size(max = 150) String institutionName,
        @NotNull FundingSource fundingSource,
        @Size(max = 150) String fundingDescription,

        FurniturePreference furniturePreference,
        Boolean furnitureLeaseConfirmed,

        @NotBlank @Size(max = 120) String emergencyContactName,
        @NotBlank @Size(max = 25) @Pattern(regexp = ApplicationPatterns.PHONE) String emergencyContactMobile,
        @NotBlank @Size(max = 60) String emergencyContactRelationship,

        @NotBlank @Size(max = 40) String privacyNoticeVersion,

        @NotNull @AssertTrue Boolean accuracyConfirmed,
        @NotNull @AssertTrue Boolean noGuaranteeAcknowledged,
        @NotNull @AssertTrue Boolean consentGiven,
        @NotNull @AssertTrue Boolean accommodationViewed,
        @NotNull @AssertTrue Boolean costsAcknowledged
) {

    public FurniturePreference furniture() {
        return furniturePreference == null ? FurniturePreference.NONE : furniturePreference;
    }

    /** Rules that depend on more than one field. Run after bean validation passes. */
    public Map<String, String> crossFieldErrors() {
        Map<String, String> errors = new LinkedHashMap<>();
        if (!Boolean.TRUE.equals(southAfricanCitizen) && isBlank(nationality)) {
            errors.put("nationality", "Select your nationality.");
        }
        if (fundingSource == FundingSource.OTHER && isBlank(fundingDescription)) {
            errors.put("fundingDescription", "Describe your funding source.");
        }
        if (furniture() != FurniturePreference.NONE && !Boolean.TRUE.equals(furnitureLeaseConfirmed)) {
            errors.put("furnitureLeaseConfirmed", "Confirm the 12-month furniture lease.");
        }
        return errors;
    }

    /** Trims text, keeps only the fields that apply, and standardises phone numbers. */
    public ApplicationRequest normalized() {
        boolean leaseConfirmed = furniture() != FurniturePreference.NONE;
        return new ApplicationRequest(
                propertyId.trim(),
                roomType,
                moveInDate,
                fullName.trim(),
                digitsAndPlus(mobileNumber),
                email.trim().toLowerCase(Locale.ROOT),
                southAfricanCitizen,
                Boolean.TRUE.equals(southAfricanCitizen) ? null : trimToNull(nationality),
                studyStatus,
                studyStatus == StudyStatus.SELF_EMPLOYED ? null : trimToNull(institutionName),
                fundingSource,
                fundingSource == FundingSource.OTHER ? trimToNull(fundingDescription) : null,
                furniture(),
                leaseConfirmed,
                emergencyContactName.trim(),
                digitsAndPlus(emergencyContactMobile),
                emergencyContactRelationship.trim(),
                privacyNoticeVersion.trim(),
                accuracyConfirmed,
                noGuaranteeAcknowledged,
                consentGiven,
                accommodationViewed,
                costsAcknowledged);
    }

    private static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }

    private static String trimToNull(String value) {
        return isBlank(value) ? null : value.trim();
    }

    private static String digitsAndPlus(String value) {
        return value.replaceAll("[^0-9+]", "");
    }
}
