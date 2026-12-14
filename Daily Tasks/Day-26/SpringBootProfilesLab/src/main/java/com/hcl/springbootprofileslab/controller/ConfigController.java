
package com.hcl.springbootprofileslab.controller;

import com.hcl.springbootprofileslab.config.AppProperties;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class ConfigController {

    private final AppProperties appProperties;
    private final Environment environment;

    public ConfigController(
            AppProperties appProperties,
            Environment environment) {

        this.appProperties = appProperties;
        this.environment = environment;
    }

    @GetMapping("/config")
    public Map<String, Object> getConfiguration() {

        return Map.of(
                "applicationName",
                appProperties.getApplicationName(),

                "welcomeMessage",
                appProperties.getWelcomeMessage(),

                "maxUsers",
                appProperties.getMaxUsers(),

                "activeProfile",
                environment.getActiveProfiles()
        );
    }
}
