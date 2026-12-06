package io.github.piotr_janczukowicz.gitlab.api.discussions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectDiscussionsCreateRequestsDiscussionsPosition(
        String baseSha,
        String startSha,
        String headSha,
        GitLabProjectDiscussionsCreateRequestsDiscussionsPositionType positionType,
        @Nullable String newPath,
        @Nullable Integer newLine,
        @Nullable String oldPath,
        @Nullable Integer oldLine,
        @Nullable Integer width,
        @Nullable Integer height,
        @Nullable Integer x,
        @Nullable Integer y,
        @Nullable GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRange lineRange) {
    public GitLabProjectDiscussionsCreateRequestsDiscussionsPosition {
        requireNonNull(baseSha, "baseSha");
        requireNonNull(startSha, "startSha");
        requireNonNull(headSha, "headSha");
        requireNonNull(positionType, "positionType");
    }
}
