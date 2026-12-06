package io.github.piotr_janczukowicz.gitlab.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRepositoriesGetCompareFilter(
        String from,
        String to,
        @Nullable Long fromProjectId,
        @Nullable Boolean straight,
        @Nullable Boolean unidiff) {
    public GitLabProjectRepositoriesGetCompareFilter {
        requireNotBlank(from, "from");
        requireNotBlank(to, "to");
    }

    public static GitLabProjectRepositoriesGetCompareFilter of(final String from, final String to) {
        return GitLabProjectRepositoriesGetCompareFilterBuilder.builder()
                .from(from)
                .to(to)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("from", from)
                .text("to", to)
                .value("from_project_id", fromProjectId)
                .value("straight", straight)
                .value("unidiff", unidiff)
                .build();
    }
}
