package io.github.piotr_janczukowicz.gitlab.api.discussions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectDiscussionsCreateRepositoryCommitsDiscussionsNotePayload(
        String body, @Nullable Instant createdAt) {

    public GitLabProjectDiscussionsCreateRepositoryCommitsDiscussionsNotePayload {
        requireNonNull(body, "body");
    }
}
