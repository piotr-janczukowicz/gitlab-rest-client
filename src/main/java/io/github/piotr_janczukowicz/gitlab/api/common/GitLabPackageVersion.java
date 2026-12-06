package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabPackageVersion(
        @Nullable Long id,
        @Nullable String version,

        @Nullable Instant createdAt,
        @Nullable List<GitLabPackageVersionTag> tags,
        @Nullable GitLabPackagePipeline pipeline) {}
