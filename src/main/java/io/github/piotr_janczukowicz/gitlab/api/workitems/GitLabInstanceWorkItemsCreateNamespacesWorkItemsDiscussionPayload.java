package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionPayload(
        String body, @Nullable Boolean internal, @Nullable Instant createdAt) {

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionPayload {
        requireNonNull(body, "body");
    }
}
