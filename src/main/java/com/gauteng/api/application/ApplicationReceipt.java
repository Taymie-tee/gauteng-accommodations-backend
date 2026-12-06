package com.gauteng.api.application;

import java.time.Instant;

/** Returned after a successful submission. Contains no personal data. */
public record ApplicationReceipt(String referenceNumber, ApplicationStatus status, Instant submittedAt) {
}
