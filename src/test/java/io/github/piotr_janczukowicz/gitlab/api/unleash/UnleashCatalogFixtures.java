package io.github.piotr_janczukowicz.gitlab.api.unleash;

import java.util.List;

public final class UnleashCatalogFixtures {

    private UnleashCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabUnleashCallFilter unleashCallFilter() {
        return GitLabUnleashCallFilterBuilder.builder()
                .instanceId("instance_id")
                .appName("app_name")
                .build();
    }

    public static GitLabUnleashClientFeatureFlags unleashClientFeatureFlags() {
        return GitLabUnleashClientFeatureFlagsBuilder.builder()
                .version(1)
                .features(List.of(unleashFeature()))
                .build();
    }

    public static GitLabUnleashCreateClientMetricPayload unleashCreateClientMetricPayload() {
        return GitLabUnleashCreateClientMetricPayloadBuilder.builder()
                .instanceId("instance_id")
                .appName("app_name")
                .build();
    }

    public static GitLabUnleashFeature unleashFeature() {
        return GitLabUnleashFeatureBuilder.builder()
                .name("name")
                .description("description")
                .enabled(true)
                .build();
    }

    public static GitLabUnleashGetClientFeaturesFilter unleashGetClientFeaturesFilter() {
        return GitLabUnleashGetClientFeaturesFilterBuilder.builder()
                .instanceId("instance_id")
                .appName("app_name")
                .build();
    }

    public static GitLabUnleashGetFeaturesFilter unleashGetFeaturesFilter() {
        return GitLabUnleashGetFeaturesFilterBuilder.builder()
                .instanceId("instance_id")
                .appName("app_name")
                .build();
    }

    public static GitLabUnleashRegisterClientPayload unleashRegisterClientPayload() {
        return GitLabUnleashRegisterClientPayloadBuilder.builder()
                .instanceId("instance_id")
                .appName("app_name")
                .build();
    }
}
