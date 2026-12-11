package io.github.piotr_janczukowicz.gitlab.api.commits;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCommitsCreateCommentPayload(
        String note,
        @Nullable String path,
        @Nullable Integer line,
        @Nullable GitLabProjectCommitsCreateCommentLineType lineType) {
    public GitLabProjectCommitsCreateCommentPayload {
        requireNonNull(note, "note");
        if (path != null && (line == null || lineType == null)) {
            throw new IllegalArgumentException("line and lineType are required when path is given");
        }
    }
}
