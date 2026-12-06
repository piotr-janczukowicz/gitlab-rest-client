package io.github.piotr_janczukowicz.gitlab.api.search;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectSearchListItem;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabListSpec;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPage;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageRequest;
import io.github.piotr_janczukowicz.http.HttpStatus;
import io.github.piotr_janczukowicz.http.client.HttpAcceptedPolling;
import io.github.piotr_janczukowicz.http.client.HttpComputed;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public final class GitLabProjectSearchApi extends GitLabResourceApi {
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_ID = "id";
    private static final PathTemplate GET_SEMANTIC = PathTemplate.of("/projects/{id}/search/semantic");
    private static final PathTemplate LIST = PathTemplate.of("/projects/{id}/search");
    private static final JsonType<List<GitLabProjectSearchListItem>> PROJECT_SEARCH_LIST_ITEM_LIST_TYPE =
            JsonTypes.listOf(GitLabProjectSearchListItem.class);
    private static final GitLabListSpec<GitLabProjectSearchListItem> PROJECT_SEARCH_LIST_ITEM_SPEC =
            GitLabListSpec.pages(PROJECT_SEARCH_LIST_ITEM_LIST_TYPE);

    public GitLabProjectSearchApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Get semantic ({@code GET /projects/{id}/(-/)search/semantic}).
     *
     * @param id the id
     * @param filter the query parameters
     * @return the resource, or empty while the answer is still being computed (HTTP 202) or has no data
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabAiSemanticCodeResponse> getSemantic(
            final String id, final GitLabProjectSearchGetSemanticFilter filter) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetchExcept(
                get(GET_SEMANTIC, id).withQuery(filter.toQueryParameters()),
                GitLabAiSemanticCodeResponse.class,
                HttpStatus.ACCEPTED,
                HttpStatus.NO_CONTENT);
    }

    /**
     * Get semantic ({@code GET /projects/{id}/(-/)search/semantic}).
     *
     * @param id the id
     * @param filter the query parameters
     * @param polling the number of tries and the pause between them
     * @return the result, HttpComputed.NotReady when the server is still computing after the last try, or
     *     HttpComputed.NoData when it has none
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code polling} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public HttpComputed<GitLabAiSemanticCodeResponse> getSemantic(
            final String id, final GitLabProjectSearchGetSemanticFilter filter, final HttpAcceptedPolling polling)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(polling, "polling");
        return caller.awaitFetch(
                get(GET_SEMANTIC, id).withQuery(filter.toQueryParameters()),
                GitLabAiSemanticCodeResponse.class,
                polling);
    }

    /**
     * List ({@code GET /projects/{id}/(-/)search}).
     *
     * @param id the id
     * @param filter the query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabProjectSearchListItem> list(final String id, final GitLabProjectSearchListFilter filter)
            throws IOException {
        return list(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List ({@code GET /projects/{id}/(-/)search}).
     *
     * @param id the id
     * @param filter the query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabProjectSearchListItem> list(
            final String id, final GitLabProjectSearchListFilter filter, final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, "request");
        return list(LIST, filter.toQueryParameters(), request, PROJECT_SEARCH_LIST_ITEM_SPEC, id);
    }
}
