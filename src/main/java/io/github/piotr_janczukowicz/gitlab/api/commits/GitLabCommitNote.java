package io.github.piotr_janczukowicz.gitlab.api.commits;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCommitNote(
        @Nullable String note,
        @Nullable String path,
        @Nullable Integer line,
        @Nullable String lineType,
        @Nullable GitLabUserBasic author,
        @Nullable Instant createdAt) {}
