package com.tourism.india.config;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Locale;

/**
 * Validates MongoDB connection URI safety and transport security at application startup.
 *
 * <p>When a production profile ({@code prod} or {@code production}) is active, this validator
 * fails fast if {@code spring.data.mongodb.uri} is missing, does not use a valid MongoDB URI
 * scheme, points to a localhost loop-back host, or explicitly disables TLS/SSL.</p>
 */
@Component
public class DatabaseStartupValidator {

    private static final Logger logger = LoggerFactory.getLogger(DatabaseStartupValidator.class);

    @Value("${spring.data.mongodb.uri:}")
    private String mongoUri;

    @Autowired(required = false)
    private Environment environment;

    @PostConstruct
    public void validateConfiguration() {
        boolean isProdProfile = false;
        if (environment != null) {
            isProdProfile = Arrays.stream(environment.getActiveProfiles())
                    .anyMatch(p -> "prod".equalsIgnoreCase(p) || "production".equalsIgnoreCase(p));
        }

        if (mongoUri == null || mongoUri.isBlank()) {
            throw new IllegalStateException(
                    "MongoDB connection URI is not configured. Set MONGODB_URI (or SPRING_DATA_MONGODB_URI)."
            );
        }

        String trimmedUri = mongoUri.trim();
        String lowerUri = trimmedUri.toLowerCase(Locale.ROOT);
        if (!lowerUri.startsWith("mongodb://") && !lowerUri.startsWith("mongodb+srv://")) {
            throw new IllegalStateException(
                    "Invalid MongoDB connection URI scheme. Expected 'mongodb://' or 'mongodb+srv://'."
            );
        }

        if (!isProdProfile) {
            logger.debug("MongoDB configuration validated for local/development profile.");
            return;
        }

        if (lowerUri.contains("@localhost") || lowerUri.contains("://localhost")
                || lowerUri.contains("@127.0.0.1") || lowerUri.contains("://127.0.0.1")) {
            throw new IllegalStateException(
                    "Production profile cannot connect to a local MongoDB host. Configure a cloud cluster via MONGODB_URI."
            );
        }

        if (lowerUri.contains("tls=false") || lowerUri.contains("ssl=false")) {
            throw new IllegalStateException(
                    "Production MongoDB connection must not disable TLS/SSL."
            );
        }

        logger.info("Production MongoDB connection settings verified.");
    }
}
