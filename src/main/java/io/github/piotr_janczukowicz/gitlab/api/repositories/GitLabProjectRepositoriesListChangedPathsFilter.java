package io.github.piotr_janczukowicz.gitlab.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRepositoriesListChangedPathsFilter(
        String from, String to, @Nullable Boolean findRenames) {
    private static final String PARAM_FROM = "from";
    private static final String PARAM_TO = "to";

    public GitLabProjectRepositoriesListChangedPathsFilter {
        requireNotBlank(from, PARAM_FROM);
        requireMaxLength(from, 255, PARAM_FROM);
        requireNotBlank(to, PARAM_TO);
        requireMaxLength(to, 255, PARAM_TO);
    }

    public static GitLabProjectRepositoriesListChangedPathsFilter of(final String from, final String to) {
        return GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder()
                .from(from)
                .to(to)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text(PARAM_FROM, from)
                .text(PARAM_TO, to)
                .value("find_renames", findRenames)
                .build();
    }
}
