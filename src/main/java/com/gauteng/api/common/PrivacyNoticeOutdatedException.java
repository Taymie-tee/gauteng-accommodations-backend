package com.gauteng.api.common;

/** The client submitted against an older privacy notice than the one the server requires. */
public class PrivacyNoticeOutdatedException extends RuntimeException {

    public PrivacyNoticeOutdatedException() {
        super("Privacy notice version is outdated");
    }
}
