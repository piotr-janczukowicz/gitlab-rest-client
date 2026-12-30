package io.github.piotr_janczukowicz.gitlab.api.projecttemplates;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectTemplatesGetVariants;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabTemplateList;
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

public final class GitLabProjectTemplatesApi extends GitLabResourceApi {
    private static final PathTemplate LIST = PathTemplate.of("/projects/{id}/templates/{type}");
    private static final PathTemplate GET = PathTemplate.of("/projects/{id}/templates/{type}/{name}");
    private static final JsonType<List<GitLabTemplateList>> TEMPLATE_LIST_LIST_TYPE =
            JsonTypes.listOf(GitLabTemplateList.class);
    private static final GitLabListSpec<GitLabTemplateList> TEMPLATE_LIST_SPEC =
            GitLabListSpec.pages(TEMPLATE_LIST_LIST_TYPE);

    public GitLabProjectTemplatesApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * List ({@code GET /projects/{id}/templates/{type}}).
     *
     * @param id the id
     * @param type the type
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code type} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabTemplateList> list(final String id, final GitLabTemplateType type) throws IOException {
        return list(id, type, GitLabPageRequest.byPage());
    }

    /**
     * List ({@code GET /projects/{id}/templates/{type}}).
     *
     * @param id the id
     * @param type the type
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code type} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabTemplateList> list(
            final String id, final GitLabTemplateType type, final GitLabPageRequest request) throws IOException {
        requireNotBlank(id, "id");
        requireNonNull(type, "type");
        requireNonNull(request, "request");
        return list(LIST, Map.of(), request, TEMPLATE_LIST_SPEC, id, type.value());
    }

    /**
     * Get ({@code GET /projects/{id}/templates/{type}/{name}}).
     *
     * @param id the id
     * @param type the type
     * @param name the name
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} or {@code name} is blank
     * @throws NullPointerException if {@code type} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabProjectTemplatesGetVariants> get(
            final String id, final GitLabTemplateType type, final String name) throws IOException {
        return get(id, type, name, GitLabProjectTemplatesGetFilter.empty());
    }

    /**
     * Get ({@code GET /projects/{id}/templates/{type}/{name}}).
     *
     * @param id the id
     * @param type the type
     * @param name the name
     * @param filter the optional query parameters
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} or {@code name} is blank
     * @throws NullPointerException if {@code type} or {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabProjectTemplatesGetVariants> get(
            final String id,
            final GitLabTemplateType type,
            final String name,
            final GitLabProjectTemplatesGetFilter filter)
            throws IOException {
        requireNotBlank(id, "id");
        requireNonNull(type, "type");
        requireNotBlank(name, "name");
        requireNonNull(filter, "filter");
        return caller.find(
                get(GET, id, type.value(), name).withQuery(filter.toQueryParameters()),
                GitLabProjectTemplatesGetVariants.class);
    }
}
