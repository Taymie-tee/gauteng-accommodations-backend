package com.gauteng.api.application;

public final class ApplicationPatterns {

    /**
     * Optional leading plus, then 9 to 15 digits. Spaces, brackets and dashes
     * are allowed as separators.
     */
    public static final String PHONE = "^\\+?(?=(?:\\D*\\d){9,15}\\D*$)[0-9 ()-]+$";

    private ApplicationPatterns() {
    }
}
