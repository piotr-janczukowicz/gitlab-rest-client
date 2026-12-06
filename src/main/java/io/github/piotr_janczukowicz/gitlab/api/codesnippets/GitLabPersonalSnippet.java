package io.github.piotr_janczukowicz.gitlab.api.codesnippets;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabPersonalSnippet(
        @Nullable Long id,
        @Nullable String title,
        @Nullable String description,
        @Nullable GitLabVisibility visibility,
        @Nullable GitLabUserBasic author,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable Long projectId,
        @Nullable String webUrl,
        @Nullable String rawUrl,
        @Nullable String sshUrlToRepo,
        @Nullable String httpUrlToRepo,
        @Nullable String fileName,

        @Nullable List<Map<String, Object>> files,
        @Nullable Boolean imported,
        @Nullable String importedFrom,
        @Nullable String repositoryStorage) {}
