package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.OffsetDateTime;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabBlameRangeCommit(
        @Nullable String id,
        @Nullable List<String> parentIds,
        @Nullable String message,

        @Nullable OffsetDateTime authoredDate,
        @Nullable String authorName,
        @Nullable String authorEmail,

        @Nullable OffsetDateTime committedDate,
        @Nullable String committerName,
        @Nullable String committerEmail) {}
