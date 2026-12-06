package io.github.piotr_janczukowicz.gitlab.api.deploykeys;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectIdentity;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDeployKeysProject(
        @Nullable Long id,
        @Nullable String title,
        @Nullable Instant createdAt,
        @Nullable Instant expiresAt,
        @Nullable Instant lastUsedAt,
        @Nullable String key,
        @Nullable String usageType,
        @Nullable String fingerprint,
        @Nullable String fingerprintSha256,
        @Nullable List<GitLabProjectIdentity> projectsWithWriteAccess,
        @Nullable List<GitLabProjectIdentity> projectsWithReadonlyAccess,
        @Nullable Boolean canPush) {}
