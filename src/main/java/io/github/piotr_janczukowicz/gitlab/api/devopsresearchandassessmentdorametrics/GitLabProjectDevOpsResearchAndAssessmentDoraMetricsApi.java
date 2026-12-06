package io.github.piotr_janczukowicz.gitlab.api.devopsresearchandassessmentdorametrics;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.GitLabTier;
import io.github.piotr_janczukowicz.gitlab.client.RequiresTier;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabTierException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;

public final class GitLabProjectDevOpsResearchAndAssessmentDoraMetricsApi extends GitLabResourceApi {
    private static final PathTemplate LIST = PathTemplate.of("/projects/{id}/dora/metrics");
    private static final JsonType<List<GitLabDoraMetric>> DORA_METRIC_LIST_TYPE =
            JsonTypes.listOf(GitLabDoraMetric.class);

    public GitLabProjectDevOpsResearchAndAssessmentDoraMetricsApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * List ({@code GET /projects/{id}/dora/metrics}).
     *
     * @param id the id
     * @param filter the query parameters
     * @return the items
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public List<GitLabDoraMetric> list(
            final String id, final GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilter filter)
            throws IOException {
        requireTier(GitLabTier.ULTIMATE, "getApiV4ProjectsIdDoraMetrics");
        requireNotBlank(id, "id");
        requireNonNull(filter, "filter");
        return caller.fetch(get(LIST, id).withQueryValues(filter.toQueryValues()), DORA_METRIC_LIST_TYPE);
    }
}
