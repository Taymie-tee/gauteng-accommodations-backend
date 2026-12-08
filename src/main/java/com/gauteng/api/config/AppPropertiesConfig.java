package com.gauteng.api.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties({AdminProperties.class, UploadProperties.class})
public class AppPropertiesConfig {
}
