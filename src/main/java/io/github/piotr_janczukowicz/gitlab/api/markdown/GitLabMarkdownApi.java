package io.github.piotr_janczukowicz.gitlab.api.markdown;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitLabMarkdownApi extends GitLabResourceApi {
    private static final PathTemplate CREATE = PathTemplate.of("/markdown");

    public GitLabMarkdownApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Create ({@code POST /markdown}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabMarkdown create(final GitLabMarkdownCreatePayload payload) throws IOException {
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(CREATE), payload), GitLabMarkdown.class);
    }
}
