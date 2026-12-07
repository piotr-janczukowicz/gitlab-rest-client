package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceWorkItemsUpdateNamespacesWorkItemsNotePayload(String body) {
    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemsNotePayload {
        requireNonNull(body, "body");
        requireMinLength(body, 1, "body");
    }
}
