package io.github.piotr_janczukowicz.gitlab.api.projectclusters;

public final class ProjectClustersCatalogFixtures {

    private ProjectClustersCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectClusterUserCreatePayload projectClusterUserCreatePayload() {
        return GitLabProjectClusterUserCreatePayloadBuilder.builder()
                .name("name")
                .enabled(true)
                .domain("domain")
                .environmentScope("environment_scope")
                .namespacePerEnvironment(true)
                .managementProjectId(3_000_000_000L)
                .managed(true)
                .platformKubernetesAttributes(projectClusterUserCreatePlatformKubernetesAttributes())
                .build();
    }

    public static GitLabProjectClusterUserCreatePlatformKubernetesAttributes
            projectClusterUserCreatePlatformKubernetesAttributes() {
        return GitLabProjectClusterUserCreatePlatformKubernetesAttributesBuilder.builder()
                .apiUrl("api_url")
                .token("token")
                .caCert("ca_cert")
                .namespace("namespace")
                .authorizationType(
                        GitLabProjectClusterUserCreatePlatformKubernetesAttributesAuthorizationType
                                .UNKNOWN_AUTHORIZATION)
                .build();
    }

    public static GitLabProjectClustersUpdatePayload projectClustersUpdatePayload() {
        return GitLabProjectClustersUpdatePayloadBuilder.builder()
                .name("name")
                .domain("domain")
                .environmentScope("environment_scope")
                .namespacePerEnvironment(true)
                .managementProjectId(3_000_000_000L)
                .enabled(true)
                .managed(true)
                .platformKubernetesAttributes(projectClustersUpdatePlatformKubernetesAttributes())
                .build();
    }

    public static GitLabProjectClustersUpdatePlatformKubernetesAttributes
            projectClustersUpdatePlatformKubernetesAttributes() {
        return GitLabProjectClustersUpdatePlatformKubernetesAttributesBuilder.builder()
                .apiUrl("api_url")
                .token("token")
                .caCert("ca_cert")
                .namespace("namespace")
                .build();
    }
}
