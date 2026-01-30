package org.example.webDriver;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Supplier;

/**
 * This is the Factory Driver class.
 */
public final class DriverFactory {

    private static final Map<Browser, Supplier<IDriver>> DRIVER_MAP = new EnumMap<>(Browser.class);

    static {
        DRIVER_MAP.put(Browser.CHROME, Chrome::new);
    }

    /**
     * Constructor to prevent instantiation.
     */
    private DriverFactory() {
    }

    /**
     * This Factory method is going to retrieve an instance of the required WebDriver.
     *
     * @param browser is the name of the required WebDriver to use.
     * @return WebDriver instance.
     */
    public static IDriver getDriver(Browser browser) {
        return DRIVER_MAP.getOrDefault(browser, Chrome::new).get();
    }

    public static IDriver getDriverWithException(Browser browser) {
        Supplier<IDriver> supplier = DRIVER_MAP.get(browser);

        if (supplier == null) {
            throw new IllegalArgumentException(
                    "Browser not supported: " + browser
            );
        }

        return supplier.get();
    }
}
