package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCluster(
        @Nullable String id,
        @Nullable String name,

        @Nullable Instant createdAt,
        @Nullable String domain,
        @Nullable String enabled,
        @Nullable String managed,
        @Nullable String providerType,
        @Nullable String platformType,
        @Nullable String environmentScope,
        @Nullable String clusterType,
        @Nullable String namespacePerEnvironment,
        @Nullable GitLabUserBasic user,
        @Nullable GitLabPlatformKubernetes platformKubernetes,
        @Nullable GitLabProviderGcp providerGcp,
        @Nullable GitLabProjectIdentity managementProject) {}
