package io.github.piotr_janczukowicz.gitlab.api.mobilepushsubscriptions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitLabMobilePushSubscriptionsApi extends GitLabResourceApi {
    private static final PathTemplate CREATE = PathTemplate.of("/user/push_subscriptions");

    public GitLabMobilePushSubscriptionsApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Create ({@code POST /user/push_subscriptions}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabMobilePushSubscription create(final GitLabMobilePushSubscriptionsCreatePayload payload)
            throws IOException {
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(CREATE), payload), GitLabMobilePushSubscription.class);
    }

    /**
     * Delete ({@code DELETE /user/push_subscriptions}).
     *
     * @param filter the query parameters
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void delete(final GitLabMobilePushSubscriptionsDeleteFilter filter) throws IOException {
        requireNonNull(filter, "filter");
        caller.send(delete(CREATE).withQuery(filter.toQueryParameters()));
    }
}
