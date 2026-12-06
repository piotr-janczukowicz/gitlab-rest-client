package io.github.piotr_janczukowicz.gitlab.api.search;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectSearchGetSemanticFilter(
        String q,
        @Nullable String directoryPath,
        @Nullable Integer knn,
        @Nullable Integer limit) {
    private static final String PARAM_Q = "q";

    public GitLabProjectSearchGetSemanticFilter {
        requireNotBlank(q, PARAM_Q);
        requireMaxLength(q, 1000, PARAM_Q);
        requireMaxLength(directoryPath, 100, "directoryPath");
        requireBetween(knn, 1, 100, "knn");
        requireBetween(limit, 1, 100, "limit");
    }

    public static GitLabProjectSearchGetSemanticFilter of(final String q) {
        return GitLabProjectSearchGetSemanticFilterBuilder.builder().q(q).build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text(PARAM_Q, q)
                .text("directory_path", directoryPath)
                .value("knn", knn)
                .value("limit", limit)
                .build();
    }
}
