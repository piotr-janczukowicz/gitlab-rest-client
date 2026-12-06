package io.github.piotr_janczukowicz.gitlab.api.projectimportexport;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectImportExportCreateProjectPayload(
        @Nullable String description,
        @Nullable GitLabProjectImportExportCreateProjectUpload upload,
        @Nullable List<String> excludedRelations) {
    public GitLabProjectImportExportCreateProjectPayload {
        excludedRelations = ListUtils.copy(excludedRelations);
    }
}
