package io.github.piotr_janczukowicz.gitlab.api.cicatalog;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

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

public final class GitLabCiCatalogApi extends GitLabResourceApi {
    private static final String PARAM_FILTER = "filter";
    private static final PathTemplate LIST_BUNDLED_COMPONENTS = PathTemplate.of("/ci/catalog/bundled_components");
    private static final PathTemplate GET_BUNDLED_COMPONENTS_VERSION =
            PathTemplate.of("/ci/catalog/bundled_components/version");
    private static final PathTemplate GET_BUNDLED_COMPONENTS_COMPONENT =
            PathTemplate.of("/ci/catalog/bundled_components/component");
    private static final JsonType<List<GitLabCiCatalogBundledComponent>> CI_CATALOG_BUNDLED_COMPONENT_LIST_TYPE =
            JsonTypes.listOf(GitLabCiCatalogBundledComponent.class);
    private static final GitLabListSpec<GitLabCiCatalogBundledComponent> CI_CATALOG_BUNDLED_COMPONENT_SPEC =
            GitLabListSpec.pages(CI_CATALOG_BUNDLED_COMPONENT_LIST_TYPE);

    public GitLabCiCatalogApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * List bundled components ({@code GET /ci/catalog/bundled_components}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabCiCatalogBundledComponent> listBundledComponents() throws IOException {
        return listBundledComponents(GitLabCiCatalogListBundledComponentsFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List bundled components ({@code GET /ci/catalog/bundled_components}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabCiCatalogBundledComponent> listBundledComponents(final GitLabPageRequest request)
            throws IOException {
        return listBundledComponents(GitLabCiCatalogListBundledComponentsFilter.empty(), request);
    }

    /**
     * List bundled components ({@code GET /ci/catalog/bundled_components}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabCiCatalogBundledComponent> listBundledComponents(
            final GitLabCiCatalogListBundledComponentsFilter filter) throws IOException {
        return listBundledComponents(filter, GitLabPageRequest.byPage());
    }

    /**
     * List bundled components ({@code GET /ci/catalog/bundled_components}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabCiCatalogBundledComponent> listBundledComponents(
            final GitLabCiCatalogListBundledComponentsFilter filter, final GitLabPageRequest request)
            throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, "request");
        return list(LIST_BUNDLED_COMPONENTS, filter.toQueryParameters(), request, CI_CATALOG_BUNDLED_COMPONENT_SPEC);
    }

    /**
     * Get bundled components version ({@code GET /ci/catalog/bundled_components/version}).
     *
     * @param filter the query parameters
     * @return the resource
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabCiCatalogBundledVersion getBundledComponentsVersion(
            final GitLabCiCatalogGetBundledComponentsVersionFilter filter) throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_BUNDLED_COMPONENTS_VERSION).withQuery(filter.toQueryParameters()),
                GitLabCiCatalogBundledVersion.class);
    }

    /**
     * Get bundled components component ({@code GET /ci/catalog/bundled_components/component}).
     *
     * @param filter the query parameters
     * @return the resource
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabCiCatalogBundledComponentContent getBundledComponentsComponent(
            final GitLabCiCatalogGetBundledComponentsComponentFilter filter) throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_BUNDLED_COMPONENTS_COMPONENT).withQuery(filter.toQueryParameters()),
                GitLabCiCatalogBundledComponentContent.class);
    }
}
