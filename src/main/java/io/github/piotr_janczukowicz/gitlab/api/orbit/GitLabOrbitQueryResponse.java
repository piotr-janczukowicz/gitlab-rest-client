package io.github.piotr_janczukowicz.gitlab.api.orbit;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOrbitQueryResponse(
        GitLabOrbitQueryResponseResult result,
        String queryType,
        @Nullable List<String> rawQueryStrings,
        int rowCount) {
    public GitLabOrbitQueryResponse {
        requireNonNull(result, "result");
        requireNonNull(queryType, "queryType");
    }
}
