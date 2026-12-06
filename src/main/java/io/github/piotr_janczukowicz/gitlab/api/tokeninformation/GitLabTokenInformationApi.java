package io.github.piotr_janczukowicz.gitlab.api.tokeninformation;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitLabTokenInformationApi extends GitLabResourceApi {
    private static final PathTemplate CREATE = PathTemplate.of("/admin/token");

    public GitLabTokenInformationApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Create ({@code POST /admin/token}).
     *
     * @param payload the request body
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void create(final GitLabTokenInformationCreatePayload payload) throws IOException {
        requireNonNull(payload, "payload");
        caller.send(caller.json(post(CREATE), payload));
    }

    /**
     * Delete ({@code DELETE /admin/token}).
     *
     * @param filter the query parameters
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void delete(final GitLabTokenInformationDeleteFilter filter) throws IOException {
        requireNonNull(filter, "filter");
        caller.send(delete(CREATE).withQuery(filter.toQueryParameters()));
    }
}
