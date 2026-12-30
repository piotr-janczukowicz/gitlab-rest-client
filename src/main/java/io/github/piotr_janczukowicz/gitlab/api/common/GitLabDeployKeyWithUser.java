package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitLabDeployKeyWithUser(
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
        @Nullable GitLabUserPublic user,

        @Nullable List<Map<String, Object>> deployKeysProjects)
        implements GitLabKeysGetVariants {}
