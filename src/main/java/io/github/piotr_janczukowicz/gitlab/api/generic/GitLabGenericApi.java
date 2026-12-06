package io.github.piotr_janczukowicz.gitlab.api.generic;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabListSpec;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPage;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageRequest;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageRequestKind;
import io.github.piotr_janczukowicz.http.client.HttpCall;
import io.github.piotr_janczukowicz.http.client.HttpGenericApi;
import io.github.piotr_janczukowicz.json.JsonType;
import java.io.IOException;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/**
 * Sends calls to the GitLab REST API that the typed APIs do not cover, or cover incorrectly. <strong>A last
 * resort:</strong> use the typed APIs where they exist. A generic call has no models, no validation and no check of the
 * GitLab tier or version; the caller owns its correctness and compatibility.
 *
 * <p>A call goes through the same client as the typed APIs, so it gets the conditional cache, retry and rate-limit
 * handling, mutation pacing, error mapping and credential renewal. The API version stays fixed to {@code v4} by the API
 * base of the client: {@link GitLabGenericRequest} refuses the headers that would change the credentials, and refuses
 * paths that could leave the API base.
 *
 * <p>Any request can be sent with {@code fetch} (decoded body), {@code send} (raw response) or {@code findText}; a list
 * is walked with {@code list}.
 *
 * <p>Unsuccessful statuses become {@link GitLabApiException} or a subtype; transport failures are {@link IOException}.
 */
public final class GitLabGenericApi extends HttpGenericApi<GitLabGenericRequest> {

    private static final Set<GitLabPageRequestKind> LINK_KINDS =
            Set.of(GitLabPageRequestKind.PAGE, GitLabPageRequestKind.KEYSET);
    private static final String PARAM_TYPE = "type";

    private final GitLabCaller caller;

    /**
     * Generic resource over {@code caller}.
     *
     * @param caller executes and decodes the calls of this resource
     * @throws NullPointerException if {@code caller} is {@code null}
     */
    public GitLabGenericApi(final GitLabCaller caller) {
        super(caller);
        this.caller = caller;
    }

    /**
     * Sends a GET list {@code request} whose body is a JSON array and returns the first page; the page walks the
     * {@code Link} headers of the response, and the {@code X-Next-Page} header of an offset walk whose response has no
     * {@code Link}. {@code page} binds its query parameters, for example {@code page} and {@code per_page}. Every kind
     * of page request is accepted: none, by page and by keyset. Whether an endpoint supports keyset paging is for the
     * caller to know.
     *
     * @param request GET call without body
     * @param page page token, for example {@link GitLabPageRequest#byPage()}
     * @param type type of the list in the response body
     * @param <T> item type
     * @return first page
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws NullPointerException if an argument is {@code null}
     * @throws IllegalArgumentException if {@code request} is not a GET or has a body, or its query already holds a
     *     parameter that {@code page} sets
     */
    public <T> GitLabPage<T> list(
            final GitLabGenericRequest request, final GitLabPageRequest page, final JsonType<List<T>> type)
            throws IOException {
        requireNonNull(type, PARAM_TYPE);
        return caller.list(callOf(request), page, GitLabListSpec.array(LINK_KINDS, type));
    }

    /**
     * Sends a GET list {@code request} whose body is a JSON object that holds the items as one array and returns the
     * first page. The walk and the accepted kinds of {@code page} are those of {@link #list(GitLabGenericRequest,
     * GitLabPageRequest, JsonType)}. The page reports no total.
     *
     * @param request GET call without body
     * @param page page token, for example {@link GitLabPageRequest#byPage()}
     * @param type type of the JSON object in the response body
     * @param items takes the array out of the object; {@code null} stands for an empty list
     * @param <W> type of the object
     * @param <T> item type
     * @return first page
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws NullPointerException if an argument is {@code null}
     * @throws IllegalArgumentException if {@code request} is not a GET or has a body, or its query already holds a
     *     parameter that {@code page} sets
     */
    public <W, T> GitLabPage<T> list(
            final GitLabGenericRequest request,
            final GitLabPageRequest page,
            final JsonType<W> type,
            final Function<W, @Nullable List<T>> items)
            throws IOException {
        requireNonNull(type, PARAM_TYPE);
        return caller.list(callOf(request), page, GitLabListSpec.wrapped(LINK_KINDS, type, items));
    }

    private static HttpCall callOf(final GitLabGenericRequest request) {
        return requireNonNull(request, "request").toCall();
    }
}
