package org.egworx.core_springboot.config;

import java.util.List;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix="spring.security")
public record ConfigurationPropertiesRecordConfig(boolean enabled, int tokenTimeout, List<String> allowedRoles) {}
