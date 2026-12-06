package io.github.piotr_janczukowicz.gitlab.api.projectclusters;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import java.time.Instant;

public final class ProjectClustersCatalogFixtures {

    private ProjectClustersCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabClusterProject clusterProject() {
        return GitLabClusterProjectBuilder.builder()
                .id("id")
                .name("name")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .domain("domain")
                .enabled("enabled")
                .managed("managed")
                .providerType("provider_type")
                .platformType("platform_type")
                .environmentScope("environment_scope")
                .clusterType("cluster_type")
                .namespacePerEnvironment("namespace_per_environment")
                .user(CommonCatalogFixtures.userBasic())
                .platformKubernetes(CommonCatalogFixtures.platformKubernetes())
                .providerGcp(CommonCatalogFixtures.providerGcp())
                .managementProject(CommonCatalogFixtures.projectIdentity())
                .project(CommonCatalogFixtures.basicProjectDetails())
                .build();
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
