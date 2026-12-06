package io.github.piotr_janczukowicz.gitlab.api.projecttemplates;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectTemplatesGetFilter(
        @Nullable Long sourceTemplateProjectId,
        @Nullable String project,
        @Nullable String fullname) {
    public static GitLabProjectTemplatesGetFilter empty() {
        return GitLabProjectTemplatesGetFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("source_template_project_id", sourceTemplateProjectId)
                .text("project", project)
                .text("fullname", fullname)
                .build();
    }
}
