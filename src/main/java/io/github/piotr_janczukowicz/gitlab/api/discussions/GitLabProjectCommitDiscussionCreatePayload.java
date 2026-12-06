package io.github.piotr_janczukowicz.gitlab.api.discussions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCommitDiscussionCreatePayload(
        String body, @Nullable Instant createdAt, @Nullable GitLabProjectCommitDiscussionCreatePosition position) {

    public GitLabProjectCommitDiscussionCreatePayload {
        requireNonNull(body, "body");
    }
}
