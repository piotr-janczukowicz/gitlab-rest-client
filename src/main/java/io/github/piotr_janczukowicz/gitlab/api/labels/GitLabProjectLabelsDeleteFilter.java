package io.github.piotr_janczukowicz.gitlab.api.labels;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Deprecated
public record GitLabProjectLabelsDeleteFilter(
        @Nullable Long labelId, @Nullable String name) {
    public static GitLabProjectLabelsDeleteFilter empty() {
        return GitLabProjectLabelsDeleteFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("label_id", labelId)
                .text("name", name)
                .build();
    }
}
