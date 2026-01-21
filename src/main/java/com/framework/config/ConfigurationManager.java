package com.framework.config;

import org.aeonbits.owner.ConfigCache;

/**
 * This class uses a Factory pattern to provide a single access point to the configuration.
 * The ConfigCache ensures the properties file is not reloaded every time.
 */
public final class ConfigurationManager {

    private ConfigurationManager() {}

    /**
     * Retrieves the configuration instance.
     * @return The FrameworkConfig instance.
     */
    public static FrameworkConfig configuration() {
        return ConfigCache.getOrCreate(FrameworkConfig.class);
    }
}
