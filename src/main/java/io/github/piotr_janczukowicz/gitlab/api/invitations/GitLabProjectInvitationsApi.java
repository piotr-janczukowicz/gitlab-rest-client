package io.github.piotr_janczukowicz.gitlab.api.invitations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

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

public final class GitLabProjectInvitationsApi extends GitLabResourceApi {
    private static final String PARAM_EMAIL = "email";
    private static final String PARAM_ID = "id";
    private static final PathTemplate LIST = PathTemplate.of("/projects/{id}/invitations");
    private static final PathTemplate UPDATE = PathTemplate.of("/projects/{id}/invitations/{email}");
    private static final JsonType<List<GitLabInvitation>> INVITATION_LIST_TYPE =
            JsonTypes.listOf(GitLabInvitation.class);
    private static final GitLabListSpec<GitLabInvitation> INVITATION_SPEC = GitLabListSpec.pages(INVITATION_LIST_TYPE);

    public GitLabProjectInvitationsApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * List ({@code GET /projects/{id}/invitations}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabInvitation> list(final String id) throws IOException {
        return list(id, GitLabProjectInvitationsListFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List ({@code GET /projects/{id}/invitations}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabInvitation> list(final String id, final GitLabPageRequest request) throws IOException {
        return list(id, GitLabProjectInvitationsListFilter.empty(), request);
    }

    /**
     * List ({@code GET /projects/{id}/invitations}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabInvitation> list(final String id, final GitLabProjectInvitationsListFilter filter)
            throws IOException {
        return list(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List ({@code GET /projects/{id}/invitations}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabInvitation> list(
            final String id, final GitLabProjectInvitationsListFilter filter, final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(LIST, filter.toQueryParameters(), request, INVITATION_SPEC, id);
    }

    /**
     * Create ({@code POST /projects/{id}/invitations}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabInvitation create(final String id, final GitLabProjectInvitationsCreatePayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST, id), payload), GitLabInvitation.class);
    }

    /**
     * Update ({@code PUT /projects/{id}/invitations/{email}}).
     *
     * @param id the id
     * @param email the email
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} or {@code email} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabInvitation update(
            final String id, final String email, final GitLabProjectInvitationsUpdatePayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(email, PARAM_EMAIL);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(put(UPDATE, id, email), payload), GitLabInvitation.class);
    }

    /**
     * Update ({@code PUT /projects/{id}/invitations/{email}}).
     *
     * @param id the id
     * @param email the email
     * @return the resource
     * @throws IllegalArgumentException if {@code id} or {@code email} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabInvitation update(final String id, final String email) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(email, PARAM_EMAIL);
        return caller.fetch(put(UPDATE, id, email), GitLabInvitation.class);
    }

    /**
     * Delete ({@code DELETE /projects/{id}/invitations/{email}}).
     *
     * @param id the id
     * @param email the email
     * @throws IllegalArgumentException if {@code id} or {@code email} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void delete(final String id, final String email) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(email, PARAM_EMAIL);
        caller.send(delete(UPDATE, id, email));
    }
}
