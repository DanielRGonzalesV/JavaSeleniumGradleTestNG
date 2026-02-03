package org.example.utils;

import org.example.webDriver.Browser;

import java.time.Duration;

public final class Config {

    private Config() {}

    private static String get(ConfigKey configKey) {
        String value = System.getProperty(configKey.key());

        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Missing required config property: " + configKey.key()
            );
        }
        return value;
    }

    public static Browser getBrowser() {
        return Browser.valueOf(get(ConfigKey.BROWSER).toUpperCase());
    }

    public static String getBaseUrl() {
        return get(ConfigKey.BASE_URL);
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(get(ConfigKey.HEADLESS));
    }

    public static Duration getTimeout() {
        return Duration.ofSeconds(Long.parseLong(get(ConfigKey.TIMEOUT)));
    }
}