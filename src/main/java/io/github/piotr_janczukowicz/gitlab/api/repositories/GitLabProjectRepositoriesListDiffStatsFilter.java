package io.github.piotr_janczukowicz.gitlab.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRepositoriesListDiffStatsFilter(String from, String to) {
    private static final String PARAM_FROM = "from";
    private static final String PARAM_TO = "to";

    public GitLabProjectRepositoriesListDiffStatsFilter {
        requireNotBlank(from, PARAM_FROM);
        requireMaxLength(from, 255, PARAM_FROM);
        requireNotBlank(to, PARAM_TO);
        requireMaxLength(to, 255, PARAM_TO);
    }

    public static GitLabProjectRepositoriesListDiffStatsFilter of(final String from, final String to) {
        return GitLabProjectRepositoriesListDiffStatsFilterBuilder.builder()
                .from(from)
                .to(to)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text(PARAM_FROM, from)
                .text(PARAM_TO, to)
                .build();
    }
}
