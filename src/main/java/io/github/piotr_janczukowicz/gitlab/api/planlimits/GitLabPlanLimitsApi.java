package io.github.piotr_janczukowicz.gitlab.api.planlimits;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitLabPlanLimitsApi extends GitLabResourceApi {
    private static final PathTemplate GET = PathTemplate.of("/application/plan_limits");

    public GitLabPlanLimitsApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Get ({@code GET /application/plan_limits}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPlanLimit get() throws IOException {
        return get(GitLabPlanLimitsGetFilter.empty());
    }

    /**
     * Get ({@code GET /application/plan_limits}).
     *
     * @param filter the optional query parameters
     * @return the resource
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPlanLimit get(final GitLabPlanLimitsGetFilter filter) throws IOException {
        requireNonNull(filter, "filter");
        return caller.fetch(get(GET).withQuery(filter.toQueryParameters()), GitLabPlanLimit.class);
    }

    /**
     * Update ({@code PUT /application/plan_limits}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPlanLimit update(final GitLabPlanLimitsUpdatePayload payload) throws IOException {
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(put(GET), payload), GitLabPlanLimit.class);
    }
}
