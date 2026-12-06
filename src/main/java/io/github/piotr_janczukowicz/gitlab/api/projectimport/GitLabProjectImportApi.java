package io.github.piotr_janczukowicz.gitlab.api.projectimport;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectImportEntity;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitLabProjectImportApi extends GitLabResourceApi {
    private static final PathTemplate CREATE = PathTemplate.of("/import/bitbucket");

    public GitLabProjectImportApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Create ({@code POST /import/bitbucket}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabProjectImportEntity create(final GitLabProjectImportCreatePayload payload) throws IOException {
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(CREATE), payload), GitLabProjectImportEntity.class);
    }
}
