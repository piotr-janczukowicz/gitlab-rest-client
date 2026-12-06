package io.github.piotr_janczukowicz.gitlab.api.suggestions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSuggestionsBatchApplyPayload(
        List<Long> ids, @Nullable String commitMessage) {
    public GitLabSuggestionsBatchApplyPayload {
        ids = ListUtils.copyOf(ids, "ids");
    }
}
