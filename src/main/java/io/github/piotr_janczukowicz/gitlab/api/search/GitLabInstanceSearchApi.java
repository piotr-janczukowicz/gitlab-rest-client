package io.github.piotr_janczukowicz.gitlab.api.search;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabInstanceSearchListItem;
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

public final class GitLabInstanceSearchApi extends GitLabResourceApi {
    private static final PathTemplate LIST = PathTemplate.of("/search");
    private static final JsonType<List<GitLabInstanceSearchListItem>> INSTANCE_SEARCH_LIST_ITEM_LIST_TYPE =
            JsonTypes.listOf(GitLabInstanceSearchListItem.class);
    private static final GitLabListSpec<GitLabInstanceSearchListItem> INSTANCE_SEARCH_LIST_ITEM_SPEC =
            GitLabListSpec.pages(INSTANCE_SEARCH_LIST_ITEM_LIST_TYPE);

    public GitLabInstanceSearchApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * List ({@code GET /search}).
     *
     * @param filter the query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabInstanceSearchListItem> list(final GitLabInstanceSearchListFilter filter)
            throws IOException {
        return list(filter, GitLabPageRequest.byPage());
    }

    /**
     * List ({@code GET /search}).
     *
     * @param filter the query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabInstanceSearchListItem> list(
            final GitLabInstanceSearchListFilter filter, final GitLabPageRequest request) throws IOException {
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(LIST, filter.toQueryParameters(), request, INSTANCE_SEARCH_LIST_ITEM_SPEC);
    }
}
