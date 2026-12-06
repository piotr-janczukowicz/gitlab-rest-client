package io.github.piotr_janczukowicz.gitlab.api.projectrelationsexport;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRelationsExportGetDownloadFilter(
        String relation,
        @Nullable Boolean batched,
        @Nullable Integer batchNumber) {
    public GitLabProjectRelationsExportGetDownloadFilter {
        requireNotBlank(relation, "relation");
    }

    public static GitLabProjectRelationsExportGetDownloadFilter of(final String relation) {
        return GitLabProjectRelationsExportGetDownloadFilterBuilder.builder()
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
