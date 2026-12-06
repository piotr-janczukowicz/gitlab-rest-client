package io.github.piotr_janczukowicz.gitlab.api.groupimportandexport;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupImportAndExportGetExportRelationsStatusFilter(
        @Nullable String relation) {
    public static GitLabGroupImportAndExportGetExportRelationsStatusFilter empty() {
        return GitLabGroupImportAndExportGetExportRelationsStatusFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("relation", relation).build();
    }
}
