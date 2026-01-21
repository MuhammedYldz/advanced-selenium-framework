package com.framework.config;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
    "system:properties",
    "system:env",
    "file:${user.dir}/src/test/resources/config.properties"
})
public interface FrameworkConfig extends Config {

    @DefaultValue("chrome")
    String browser();

    @DefaultValue("https://www.google.com")
    String url();

    @DefaultValue("10")
    Long timeout();

    @Key("headless")
    @DefaultValue("false")
    Boolean headless();
}
