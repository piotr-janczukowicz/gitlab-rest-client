package io.github.piotr_janczukowicz.gitlab.api.groupapplications;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabApplication;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabApplicationWithSecret;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabListSpec;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPage;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageRequest;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class GitLabGroupApplicationsApi extends GitLabResourceApi {
    private static final String PARAM_ID = "id";
    private static final PathTemplate LIST = PathTemplate.of("/groups/{id}/applications");
    private static final PathTemplate GET = PathTemplate.of("/groups/{id}/applications/{application_id}");
    private static final JsonType<List<GitLabApplication>> APPLICATION_LIST_TYPE =
            JsonTypes.listOf(GitLabApplication.class);
    private static final GitLabListSpec<GitLabApplication> APPLICATION_SPEC =
            GitLabListSpec.pages(APPLICATION_LIST_TYPE);

    public GitLabGroupApplicationsApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * List ({@code GET /groups/{id}/applications}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabApplication> list(final String id) throws IOException {
        return list(id, GitLabPageRequest.byPage());
    }

    /**
     * List ({@code GET /groups/{id}/applications}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabApplication> list(final String id, final GitLabPageRequest request) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(request, "request");
        return list(LIST, Map.of(), request, APPLICATION_SPEC, id);
    }

    /**
     * Create ({@code POST /groups/{id}/applications}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabApplicationWithSecret create(final String id, final GitLabGroupApplicationsCreatePayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST, id), payload), GitLabApplicationWithSecret.class);
    }

    /**
     * Get ({@code GET /groups/{id}/applications/{application_id}}).
     *
     * @param id the id
     * @param applicationId the application id
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabApplication> get(final String id, final long applicationId) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.find(get(GET, id, applicationId), GitLabApplication.class);
    }

    /**
     * Update ({@code PUT /groups/{id}/applications/{application_id}}).
     *
     * @param id the id
     * @param applicationId the application id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabApplication update(
            final String id, final long applicationId, final GitLabGroupApplicationsUpdatePayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(put(GET, id, applicationId), payload), GitLabApplication.class);
    }

    /**
     * Update ({@code PUT /groups/{id}/applications/{application_id}}).
     *
     * @param id the id
     * @param applicationId the application id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabApplication update(final String id, final long applicationId) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(put(GET, id, applicationId), GitLabApplication.class);
    }

    /**
     * Delete ({@code DELETE /groups/{id}/applications/{application_id}}).
     *
     * @param id the id
     * @param applicationId the application id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void delete(final String id, final long applicationId) throws IOException {
        requireNotBlank(id, PARAM_ID);
        caller.send(delete(GET, id, applicationId));
    }
}
