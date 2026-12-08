package com.gauteng.api.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.uploads")
public record UploadProperties(String dir, long maxBytes) {
}
