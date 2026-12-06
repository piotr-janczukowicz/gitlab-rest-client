package io.github.piotr_janczukowicz.gitlab.api.unleash;

public final class UnleashCatalogFixtures {

    private UnleashCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabUnleashCallClientFeaturesFilter unleashCallClientFeaturesFilter() {
        return GitLabUnleashCallClientFeaturesFilterBuilder.builder()
                .instanceId("instance_id")
                .appName("app_name")
                .build();
    }

    public static GitLabUnleashCallFeaturesFilter unleashCallFeaturesFilter() {
        return GitLabUnleashCallFeaturesFilterBuilder.builder()
                .instanceId("instance_id")
                .appName("app_name")
                .build();
    }

    public static GitLabUnleashCallFilter unleashCallFilter() {
        return GitLabUnleashCallFilterBuilder.builder()
                .instanceId("instance_id")
                .appName("app_name")
                .build();
    }

    public static GitLabUnleashCreateClientMetricPayload unleashCreateClientMetricPayload() {
        return GitLabUnleashCreateClientMetricPayloadBuilder.builder()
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
