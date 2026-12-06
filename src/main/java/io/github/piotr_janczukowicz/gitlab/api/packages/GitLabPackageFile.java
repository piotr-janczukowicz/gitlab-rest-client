package io.github.piotr_janczukowicz.gitlab.api.packages;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPackagePipeline;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabPackageFile(
        @Nullable Long id,
        @Nullable Long packageId,
        @Nullable Instant createdAt,
        @Nullable String fileName,
        @Nullable Long size,
        @Nullable String fileMd5,
        @Nullable String fileSha1,
        @Nullable String fileSha256,
        @Nullable List<GitLabPackagePipeline> pipelines) {}
