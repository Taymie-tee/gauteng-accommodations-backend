package com.gauteng.api.application;

import com.gauteng.api.property.Property;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "application")
public class RentalApplication {

    @Id
    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(length = 36)
    private UUID id;

    @Column(name = "reference_number", nullable = false, unique = true, length = 20)
    private String referenceNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ApplicationStatus status;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "property_id", nullable = false)
    private Property property;

    @Enumerated(EnumType.STRING)
    @Column(name = "room_type", nullable = false, length = 20)
    private RoomType roomType;

    @Column(name = "move_in_date", nullable = false)
    private LocalDate moveInDate;

    @Column(name = "full_name", nullable = false, length = 120)
    private String fullName;

    @Column(name = "mobile_number", nullable = false, length = 25)
    private String mobileNumber;

    @Column(nullable = false, length = 254)
    private String email;

    @Column(name = "south_african_citizen", nullable = false)
    private boolean southAfricanCitizen;

    @Column(length = 60)
    private String nationality;

    @Enumerated(EnumType.STRING)
    @Column(name = "study_status", nullable = false, length = 20)
    private StudyStatus studyStatus;

    @Column(name = "institution_name", length = 150)
    private String institutionName;

    @Enumerated(EnumType.STRING)
    @Column(name = "funding_source", nullable = false, length = 30)
    private FundingSource fundingSource;

    @Column(name = "funding_description", length = 150)
    private String fundingDescription;

    @Enumerated(EnumType.STRING)
    @Column(name = "furniture_preference", nullable = false, length = 20)
    private FurniturePreference furniturePreference;

    @Column(name = "furniture_lease_confirmed", nullable = false)
    private boolean furnitureLeaseConfirmed;

    @Column(name = "emergency_contact_name", nullable = false, length = 120)
    private String emergencyContactName;

    @Column(name = "emergency_contact_mobile", nullable = false, length = 25)
    private String emergencyContactMobile;

    @Column(name = "emergency_contact_relationship", nullable = false, length = 60)
    private String emergencyContactRelationship;

    @Column(name = "privacy_notice_version", nullable = false, length = 40)
    private String privacyNoticeVersion;

    @Column(name = "consent_given_at", nullable = false)
    private Instant consentGivenAt;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    protected RentalApplication() {
    }

    /** Builds the entity from an already normalised request. */
    RentalApplication(String referenceNumber, Property property, ApplicationRequest r, Instant now) {
        this.id = UUID.randomUUID();
        this.referenceNumber = referenceNumber;
        this.status = ApplicationStatus.RECEIVED;
        this.property = property;
        this.roomType = r.roomType();
        this.moveInDate = r.moveInDate();
        this.fullName = r.fullName();
        this.mobileNumber = r.mobileNumber();
        this.email = r.email();
        this.southAfricanCitizen = Boolean.TRUE.equals(r.southAfricanCitizen());
        this.nationality = r.nationality();
        this.studyStatus = r.studyStatus();
        this.institutionName = r.institutionName();
        this.fundingSource = r.fundingSource();
        this.fundingDescription = r.fundingDescription();
        this.furniturePreference = r.furniture();
        this.furnitureLeaseConfirmed = Boolean.TRUE.equals(r.furnitureLeaseConfirmed());
        this.emergencyContactName = r.emergencyContactName();
        this.emergencyContactMobile = r.emergencyContactMobile();
        this.emergencyContactRelationship = r.emergencyContactRelationship();
        this.privacyNoticeVersion = r.privacyNoticeVersion();
        this.consentGivenAt = now;
        this.createdAt = now;
    }

    public UUID getId() {
        return id;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public Property getProperty() {
        return property;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public LocalDate getMoveInDate() {
        return moveInDate;
    }

    public String getFullName() {
        return fullName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getEmail() {
        return email;
    }

    public boolean isSouthAfricanCitizen() {
        return southAfricanCitizen;
    }

    public String getNationality() {
        return nationality;
    }

    public StudyStatus getStudyStatus() {
        return studyStatus;
    }

    public String getInstitutionName() {
        return institutionName;
    }

    public FundingSource getFundingSource() {
        return fundingSource;
    }

    public String getFundingDescription() {
        return fundingDescription;
    }

    public FurniturePreference getFurniturePreference() {
        return furniturePreference;
    }

    public String getEmergencyContactName() {
        return emergencyContactName;
    }

    public String getEmergencyContactMobile() {
        return emergencyContactMobile;
    }

    public String getEmergencyContactRelationship() {
        return emergencyContactRelationship;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
