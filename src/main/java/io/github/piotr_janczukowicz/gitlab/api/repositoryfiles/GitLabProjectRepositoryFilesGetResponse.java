package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRepositoryFilesGetResponse(
        @Nullable String fileName,
        @Nullable String filePath,
        @Nullable Long size,
        @Nullable String encoding,
        @Nullable String content,
        @Nullable String contentSha256,
        @Nullable String ref,
        @Nullable String blobId,
        @Nullable String commitId,
        @Nullable String lastCommitId,
        @Nullable Boolean executeFilemode) {}
