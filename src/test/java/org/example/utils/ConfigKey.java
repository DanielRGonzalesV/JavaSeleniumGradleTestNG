package org.example.utils;

public enum ConfigKey {
    BROWSER("browser"),
    BASE_URL("baseUrl"),
    HEADLESS("headless"),
    TIMEOUT("timeout");

    private final String key;

    ConfigKey(String key) {
        this.key = key;
    }

    public String key() {
        return key;
    }
}
