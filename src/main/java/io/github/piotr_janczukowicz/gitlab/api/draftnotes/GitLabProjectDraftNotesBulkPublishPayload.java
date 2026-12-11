package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectDraftNotesBulkPublishPayload(
        @Nullable GitLabProjectDraftNotesBulkPublishReviewerState reviewerState,
        @Nullable String note,
        @Nullable Boolean internal,
        @Nullable List<Long> ids) {
    public GitLabProjectDraftNotesBulkPublishPayload {
        ids = ListUtils.copy(ids);
    }
}
