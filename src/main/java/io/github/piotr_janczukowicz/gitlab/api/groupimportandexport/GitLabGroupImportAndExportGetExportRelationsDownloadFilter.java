package io.github.piotr_janczukowicz.gitlab.api.groupimportandexport;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupImportAndExportGetExportRelationsDownloadFilter(
        String relation,
        @Nullable Boolean batched,
        @Nullable Integer batchNumber) {
    public GitLabGroupImportAndExportGetExportRelationsDownloadFilter {
        requireNotBlank(relation, "relation");
    }

    public static GitLabGroupImportAndExportGetExportRelationsDownloadFilter of(final String relation) {
        return GitLabGroupImportAndExportGetExportRelationsDownloadFilterBuilder.builder()
                .relation(relation)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("relation", relation)
                .value("batched", batched)
                .value("batch_number", batchNumber)
                .build();
    }
}
