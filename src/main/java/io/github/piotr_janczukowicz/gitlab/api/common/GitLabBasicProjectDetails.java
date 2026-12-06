package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabBasicProjectDetails(
        @Nullable Long id,
        @Nullable String description,
        @Nullable String name,
        @Nullable String nameWithNamespace,
        @Nullable String path,
        @Nullable String pathWithNamespace,
        @Nullable Instant createdAt,
        @Nullable String defaultBranch,
        @Deprecated @Nullable List<String> tagList,
        @Nullable List<String> topics,
        @Nullable String sshUrlToRepo,
        @Nullable String httpUrlToRepo,
        @Nullable String webUrl,
        @Nullable String readmeUrl,
        @Nullable Integer forksCount,
        @Nullable String licenseUrl,
        @Nullable GitLabLicenseBasic license,
        @Nullable String avatarUrl,
        @Nullable Integer starCount,
        @Nullable Instant lastActivityAt,
        @Nullable GitLabVisibility visibility,
        @Nullable GitLabNamespaceBasic namespace,
        @Nullable List<GitLabCustomAttribute> customAttributes,
        @Nullable String repositoryStorage) {}
