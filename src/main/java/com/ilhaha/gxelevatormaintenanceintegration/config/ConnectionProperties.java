package com.ilhaha.gxelevatormaintenanceintegration.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "connection")
public class ConnectionProperties {

    private String baseUrl;

    private String loginUrl;

    private String username;

    private String password;
}
