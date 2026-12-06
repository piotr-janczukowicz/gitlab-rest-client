package io.github.piotr_janczukowicz.gitlab.api.generic;

import static io.github.piotr_janczukowicz.http.HttpHeaderNames.LINK;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.test.http.StubHttpServer.status;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.gitlab.GitLabHeaders;
import io.github.piotr_janczukowicz.gitlab.client.GitLabAuthenticationProviders;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClientConfiguration;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClients;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabKeysetRequest;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPage;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageRequest;
import io.github.piotr_janczukowicz.http.HttpBody;
import io.github.piotr_janczukowicz.http.HttpHeaders;
import io.github.piotr_janczukowicz.http.HttpMethod;
import io.github.piotr_janczukowicz.http.client.HttpGenericApi;
import io.github.piotr_janczukowicz.http.client.authentication.AuthenticationProvider;
import io.github.piotr_janczukowicz.http.client.authentication.AuthenticationProviders;
import io.github.piotr_janczukowicz.http.transport.HttpTransportConfiguration;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.test.http.StubHttpServer.RecordedRequest;
import io.github.piotr_janczukowicz.test.http.StubHttpServer.StubResponse;
import io.github.piotr_janczukowicz.testsupport.client.AbstractGenericApiIntegrationTest;
import io.github.piotr_janczukowicz.testsupport.client.CredentialCase;
import io.github.piotr_janczukowicz.testsupport.client.WireOptions;
import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

class GitLabGenericApiIntegrationTest extends AbstractGenericApiIntegrationTest<GitLabClient, GitLabGenericRequest> {

    private static final String API_ROOT = "/api/v4";
    private static final String ITEMS = "/items";
    private static final JsonType<List<String>> STRINGS = JsonTypes.listOf(String.class);
    private static final JsonType<Wrapper> WRAPPER = JsonTypes.of(Wrapper.class);

    private record Wrapper(int totalCount, List<String> items) {}

    @Override
    protected GitLabClient client(final URI server, final WireOptions options) {
        return client(server, options, AuthenticationProviders.bearer(options.token()), HttpHeaders.empty());
    }

    private static GitLabClient client(
            final URI server,
            final WireOptions options,
            final AuthenticationProvider authentication,
            final HttpHeaders extraDefaults) {
        final HttpTransportConfiguration transport = HttpTransportConfiguration.builder()
                .maxSlotWait(options.maxSlotWait())
                .connectTimeout(options.connectTimeout())
                .responseTimeout(options.responseTimeout())
                .maxResponseBytes(options.maxResponseBytes())
                .maxConcurrentRequests(options.maxConcurrentRequests())
                .build();
        final GitLabClientConfiguration configuration = GitLabClientConfiguration.builder()
                .baseUri(server)
                .transport(transport)
                .retry(options.retry())
                .pagination(options.pagination())
                .mutationInterval(options.mutationInterval())
                .defaultHeaders(HttpHeaders.of(options.defaultHeaders()).merge(extraDefaults))
                .build();
        return GitLabClients.create(authentication, "gitlab-test/1.0", configuration);
    }

    @Override
    protected HttpGenericApi<GitLabGenericRequest> api(final GitLabClient client) {
        return new GitLabGenericApi(GitLabCaller.of(client));
    }

    @Override
    protected GitLabGenericRequest request(
            final HttpMethod method,
            final String path,
            final List<String> pathVariables,
            final Map<String, List<String>> query,
            final HttpHeaders headers,
            final @Nullable HttpBody body) {
        return new GitLabGenericRequest(method, path, pathVariables, query, headers, body);
    }

    @Override
    protected String apiRoot() {
        return API_ROOT;
    }

    @Override
    protected List<CredentialCase<GitLabClient>> credentialCases() {
        final WireOptions options = WireOptions.defaults();
        final String token = options.token();
        return List.of(
                credential(
                        "bearer",
                        GitLabAuthenticationProviders.personalToken(token),
                        HttpHeaders.empty(),
                        Map.of("Authorization", "Bearer " + token)),
                credential(
                        "JOB-TOKEN",
                        GitLabAuthenticationProviders.jobToken(token),
                        HttpHeaders.empty(),
                        Map.of("JOB-TOKEN", token)),
                credential(
                        "PRIVATE-TOKEN",
                        AuthenticationProviders.header("PRIVATE-TOKEN", token),
                        HttpHeaders.empty(),
                        Map.of("PRIVATE-TOKEN", token)),
                credential(
                        "Sudo",
                        GitLabAuthenticationProviders.personalToken(token),
                        HttpHeaders.of("Sudo", "alice"),
                        Map.of("Authorization", "Bearer " + token, "Sudo", "alice")));
    }

    private static CredentialCase<GitLabClient> credential(
            final String name,
            final AuthenticationProvider authentication,
            final HttpHeaders defaultHeaders,
            final Map<String, String> sentHeaders) {
        return new CredentialCase<>(
                name, server -> client(server, WireOptions.defaults(), authentication, defaultHeaders), sentHeaders);
    }

    @Override
    protected StubResponse rateLimitedResponse() {
        return status(429).header("Retry-After", "0");
    }

    @Override
    protected Class<GitLabNotFoundException> notFoundException() {
        return GitLabNotFoundException.class;
    }

    @Override
    protected Class<GitLabApiException> badRequestException() {
        return GitLabApiException.class;
    }

    @Test
    void fetch_shouldSendTheRequestUnderTheRelativeUrlRoot_whenTheInstanceLivesBelowAPath() throws Exception {
        HTTP.stub(GET, "/gitlab" + API_ROOT + ITEMS, json("[\"a\"]"));
        final List<String> items;
        try (GitLabClient client = client(HTTP.uri("/gitlab"), WireOptions.defaults())) {
            items = new GitLabGenericApi(GitLabCaller.of(client)).fetch(get(ITEMS), STRINGS);
        }

        assertSoftly(softly -> {
            softly.assertThat(items).containsExactly("a");
            softly.assertThat(HTTP.requests())
                    .extracting(RecordedRequest::path)
                    .containsExactly("/gitlab" + API_ROOT + ITEMS);
        });
    }

    @Test
    void list_shouldWalkThePages_whenTheLinkIsRelativeToTheServerRoot() throws Exception {
        stub(GET, ITEMS, json("[\"a\"]").header(LINK, relativeNext(2)), json("[\"b\"]"));
        final GitLabClient client = client();

        final GitLabPage<String> first = new GitLabGenericApi(GitLabCaller.of(client))
                .list(GitLabGenericRequest.get(ITEMS), GitLabPageRequest.byPage(), STRINGS);
        final Optional<GitLabPage<String>> second = first.next();

        assertSoftly(softly -> {
            softly.assertThat(first.items()).containsExactly("a");
            softly.assertThat(second).isPresent();
            softly.assertThat(second.orElseThrow().items()).containsExactly("b");
            softly.assertThat(HTTP.requests())
                    .extracting(RecordedRequest::path)
                    .containsExactly(API_ROOT + ITEMS, API_ROOT + ITEMS);
            softly.assertThat(HTTP.requests().getLast().rawQuery()).contains("page=2");
        });
    }

    @Test
    void list_shouldWalkThePages_whenTheLinkIsAbsolute() throws Exception {
        stub(
                GET,
                ITEMS,
                json("[\"a\"]").header(LINK, "<" + HTTP.baseUri() + API_ROOT + ITEMS + "?page=2>; rel=\"next\""),
                json("[\"b\"]"));
        final GitLabClient client = client();

        final List<String> all = new GitLabGenericApi(GitLabCaller.of(client))
                .list(GitLabGenericRequest.get(ITEMS), GitLabPageRequest.byPage(), STRINGS)
                .all();

        assertThat(all).containsExactly("a", "b");
    }

    @Test
    void list_shouldRequestTheNextPageNumber_whenTheResponseHasOnlyXNextPage() throws Exception {
        stub(GET, ITEMS, json("[\"a\"]").header(GitLabHeaders.NEXT_PAGE, "2"), json("[\"b\"]"));
        final GitLabClient client = client();

        final List<String> all = new GitLabGenericApi(GitLabCaller.of(client))
                .list(GitLabGenericRequest.get(ITEMS), GitLabPageRequest.byPage(), STRINGS)
                .all();

        assertSoftly(softly -> {
            softly.assertThat(all).containsExactly("a", "b");
            softly.assertThat(HTTP.requests()).hasSize(2);
            softly.assertThat(HTTP.requests().getLast().rawQuery()).contains("page=2");
        });
    }

    @Test
    void list_shouldEndTheWalk_whenAKeysetResponseHasOnlyXNextPage() throws Exception {
        stub(GET, ITEMS, json("[\"a\"]").header(GitLabHeaders.NEXT_PAGE, "2"), json("[\"b\"]"));
        final GitLabClient client = client();

        final List<String> all = new GitLabGenericApi(GitLabCaller.of(client))
                .list(GitLabGenericRequest.get(ITEMS), GitLabKeysetRequest.of("id", "asc"), STRINGS)
                .all();

        assertSoftly(softly -> {
            softly.assertThat(all).containsExactly("a");
            softly.assertThat(HTTP.requests()).hasSize(1);
        });
    }

    @Test
    void list_shouldWalkThePages_whenTheRequestPagesByKeyset() throws Exception {
        stub(GET, ITEMS, json("[\"a\"]").header(LINK, relativeNext(2)), json("[\"b\"]"));
        final GitLabClient client = client();

        final List<String> all = new GitLabGenericApi(GitLabCaller.of(client))
                .list(GitLabGenericRequest.get(ITEMS), GitLabKeysetRequest.of("id", "asc"), STRINGS)
                .all();

        assertThat(all).containsExactly("a", "b");
    }

    @Test
    void list_shouldWalkThePages_whenTheBodyWrapsTheArray() throws Exception {
        stub(
                GET,
                ITEMS,
                json("{\"total_count\":2,\"items\":[\"a\"]}").header(LINK, relativeNext(2)),
                json("{\"total_count\":2,\"items\":[\"b\"]}"));
        final GitLabClient client = client();

        final List<String> all = new GitLabGenericApi(GitLabCaller.of(client))
                .list(GitLabGenericRequest.get(ITEMS), GitLabPageRequest.byPage(), WRAPPER, Wrapper::items)
                .all();

        assertThat(all).containsExactly("a", "b");
    }

    private static String relativeNext(final int page) {
        return "<" + API_ROOT + ITEMS + "?page=" + page + ">; rel=\"next\"";
    }
}
