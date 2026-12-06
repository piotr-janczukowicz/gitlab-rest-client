package io.github.piotr_janczukowicz.gitlab.api.generic;

import static io.github.piotr_janczukowicz.http.HttpHeaderNames.ACCEPT;
import static io.github.piotr_janczukowicz.http.HttpHeaderNames.CONTENT_TYPE;
import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabKeysetRequest;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPage;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageRequest;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpBody;
import io.github.piotr_janczukowicz.http.HttpHeaders;
import io.github.piotr_janczukowicz.http.HttpMethod;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.HttpResponse;
import io.github.piotr_janczukowicz.http.HttpStatus;
import io.github.piotr_janczukowicz.http.client.HttpEmptyResponseException;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGenericApiTest {

    private static final JsonType<List<String>> STRINGS = JsonTypes.listOf(String.class);
    private static final JsonType<Wrapper> WRAPPER = JsonTypes.of(Wrapper.class);

    private HttpTransport transport;

    @BeforeEach
    void setUpTransport() {
        transport = HttpTransportMocks.mock();
    }

    @Test
    void constructor_shouldThrow_whenCallerNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabGenericApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void fetch_shouldDecodeBody_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(HttpStatus.OK.code(), "[\"a\",\"b\"]"));

        final List<String> values = api().fetch(GitLabGenericRequest.get("/versions"), STRINGS);
        final HttpRequest request = HttpTransportMocks.captureSingleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(values).containsExactly("a", "b");
            softly.assertThat(request.method()).isEqualTo(HttpMethod.GET);
            softly.assertThat(request.uri()).hasToString("https://gitlab.example.test/api/v4/versions");
        });
    }

    @Test
    void fetch_shouldThrowGitLabApiException_whenStatusIsNotFound() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(HttpStatus.NOT_FOUND.code(), "{\"message\":\"404 Not Found\"}"));
        final GitLabGenericApi api = api();
        final GitLabGenericRequest request = GitLabGenericRequest.get("/missing");

        final Throwable thrown = catchThrowable(() -> api.fetch(request, STRINGS));

        assertThat(thrown).isInstanceOf(GitLabApiException.class);
    }

    @Test
    void fetch_shouldSendBodyAndContentTypeHeader_whenPostWithBodyAndContentType() throws Exception {
        when(transport.execute(any())).thenReturn(response(HttpStatus.OK.code(), "[]"));
        final GitLabGenericRequest request = GitLabGenericRequest.post("/x")
                .withHeaders(HttpHeaders.of(CONTENT_TYPE, "application/json"))
                .withBody(HttpBody.of("{\"a\":1}".getBytes(StandardCharsets.UTF_8)));

        api().fetch(request, STRINGS);
        final HttpRequest sent = HttpTransportMocks.captureSingleRequest(transport);
        final String body = sent.mapBody(bytes -> new String(bytes, StandardCharsets.UTF_8), () -> "");

        assertSoftly(softly -> {
            softly.assertThat(sent.method()).isEqualTo(HttpMethod.POST);
            softly.assertThat(body).isEqualTo("{\"a\":1}");
            softly.assertThat(sent.headers().get(CONTENT_TYPE))
                    .hasValueSatisfying(value -> assertThat(value).contains("application/json"));
        });
    }

    @Test
    void fetch_shouldSendCustomHeaderAndCredentials_whenRequestHasCustomHeaders() throws Exception {
        when(transport.execute(any())).thenReturn(response(HttpStatus.OK.code(), "[]"));
        final GitLabGenericRequest request =
                GitLabGenericRequest.get("/x").withHeaders(HttpHeaders.of(ACCEPT, "text/plain", "X-Custom", "1"));

        api().fetch(request, STRINGS);
        final HttpRequest sent = HttpTransportMocks.captureSingleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(sent.headers().get("Authorization")).contains("Bearer token");
            softly.assertThat(sent.headers().get("X-Custom")).contains("1");
        });
    }

    @Test
    void fetch_shouldThrowHttpEmptyResponseException_whenSuccessfulResponseHasNoBody() throws Exception {
        when(transport.execute(any())).thenReturn(response(HttpStatus.NO_CONTENT.code(), ""));
        final GitLabGenericApi api = api();
        final GitLabGenericRequest request = GitLabGenericRequest.delete("/x");

        final Throwable thrown = catchThrowable(() -> api.fetch(request, STRINGS));

        assertThat(thrown).isInstanceOf(HttpEmptyResponseException.class);
    }

    @Test
    void send_shouldReturnStatus_whenResponseHasNoBody() throws Exception {
        when(transport.execute(any())).thenReturn(response(HttpStatus.NO_CONTENT.code(), ""));

        final HttpResponse sent = api().send(GitLabGenericRequest.delete("/x"));

        assertThat(sent.hasStatus(HttpStatus.NO_CONTENT)).isTrue();
    }

    @Test
    void send_shouldSendHead_whenRequestIsHead() throws Exception {
        when(transport.execute(any())).thenReturn(response(HttpStatus.OK.code(), ""));

        final HttpResponse sent = api().send(GitLabGenericRequest.of(HttpMethod.HEAD, "/x"));
        final HttpRequest request = HttpTransportMocks.captureSingleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(request.method()).isEqualTo(HttpMethod.HEAD);
            softly.assertThat(sent.hasStatus(HttpStatus.OK)).isTrue();
        });
    }

    @Test
    void findText_shouldReturnTextWithRequestedAccept_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(HttpStatus.OK.code(), "diff --git"));

        final Optional<String> text = api().findText(GitLabGenericRequest.get("/x"), "text/x-diff");
        final HttpRequest sent = HttpTransportMocks.captureSingleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).contains("diff --git");
            softly.assertThat(sent.headers().get(ACCEPT)).contains("text/x-diff");
        });
    }

    @Test
    void findText_shouldReturnEmpty_whenStatusIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(HttpStatus.NOT_FOUND.code(), "{}"));

        final Optional<String> text = api().findText(GitLabGenericRequest.get("/x"), "text/plain");

        assertThat(text).isEmpty();
    }

    @Test
    void fetch_shouldThrow_whenRequestNull() {
        final GitLabGenericApi api = api();

        final Throwable thrown = catchThrowable(() -> api.fetch(null, STRINGS));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
    }

    @Test
    void fetch_shouldThrow_whenTypeNull() {
        final GitLabGenericApi api = api();
        final GitLabGenericRequest request = GitLabGenericRequest.get("/x");

        final Throwable thrown = catchThrowable(() -> api.fetch(request, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void send_shouldThrow_whenRequestNull() {
        final GitLabGenericApi api = api();

        final Throwable thrown = catchThrowable(() -> api.send(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
    }

    @Test
    void findText_shouldThrow_whenRequestNull() {
        final GitLabGenericApi api = api();

        final Throwable thrown = catchThrowable(() -> api.findText(null, "text/plain"));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
    }

    @Test
    void findText_shouldThrow_whenMediaTypeNull() {
        final GitLabGenericApi api = api();
        final GitLabGenericRequest request = GitLabGenericRequest.get("/x");

        final Throwable thrown = catchThrowable(() -> api.findText(request, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("mediaType");
    }

    @Test
    void list_shouldReturnFirstPage_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(HttpStatus.OK.code(), "[\"a\",\"b\"]"));

        final GitLabPage<String> page =
                api().list(GitLabGenericRequest.get("/versions"), GitLabPageRequest.byPage(), STRINGS);
        final HttpRequest sent = HttpTransportMocks.captureSingleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly("a", "b");
            softly.assertThat(sent.uri().getQuery()).contains("page=1");
        });
    }

    @Test
    void list_shouldReturnFirstPage_whenRequestPagesByKeyset() throws Exception {
        when(transport.execute(any())).thenReturn(response(HttpStatus.OK.code(), "[\"a\"]"));

        final GitLabPage<String> page =
                api().list(GitLabGenericRequest.get("/projects"), GitLabKeysetRequest.of("id", "asc"), STRINGS);
        final HttpRequest sent = HttpTransportMocks.captureSingleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly("a");
            softly.assertThat(sent.uri().getQuery())
                    .contains("pagination=keyset")
                    .contains("order_by=id")
                    .contains("sort=asc");
        });
    }

    @Test
    void list_shouldReturnFirstPage_whenRequestHasNoPaging() throws Exception {
        when(transport.execute(any())).thenReturn(response(HttpStatus.OK.code(), "[\"a\"]"));

        final GitLabPage<String> page =
                api().list(GitLabGenericRequest.get("/versions"), GitLabPageRequest.none(), STRINGS);
        final HttpRequest sent = HttpTransportMocks.captureSingleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly("a");
            softly.assertThat(sent.uri().getQuery()).isNull();
        });
    }

    @Test
    void list_shouldThrow_whenRequestIsPost() {
        final GitLabGenericApi api = api();
        final GitLabGenericRequest request = GitLabGenericRequest.post("/versions");
        final GitLabPageRequest page = GitLabPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.list(request, page, STRINGS));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("GET");
    }

    @Test
    void list_shouldThrow_whenRequestHasBody() {
        final GitLabGenericApi api = api();
        final GitLabGenericRequest request =
                GitLabGenericRequest.get("/versions").withBody(HttpBody.of(new byte[] {1}));
        final GitLabPageRequest page = GitLabPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.list(request, page, STRINGS));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void list_shouldThrow_whenPageNull() {
        final GitLabGenericApi api = api();
        final GitLabGenericRequest request = GitLabGenericRequest.get("/versions");

        final Throwable thrown = catchThrowable(() -> api.list(request, null, STRINGS));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
    }

    @Test
    void list_shouldThrow_whenTypeNull() {
        final GitLabGenericApi api = api();
        final GitLabGenericRequest request = GitLabGenericRequest.get("/versions");
        final GitLabPageRequest page = GitLabPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.list(request, page, (JsonType<List<String>>) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void list_shouldReadItemsOfWrapper_whenBodyWrapsTheArray() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(HttpStatus.OK.code(), "{\"total_count\":2,\"runs\":[\"a\",\"b\"]}"));

        final GitLabPage<String> page =
                api().list(GitLabGenericRequest.get("/runs"), GitLabPageRequest.byPage(), WRAPPER, Wrapper::runs);

        assertThat(page.items()).containsExactly("a", "b");
    }

    @Test
    void list_shouldReturnNoItems_whenWrapperHasNoArray() throws Exception {
        when(transport.execute(any())).thenReturn(response(HttpStatus.OK.code(), "{\"total_count\":0}"));

        final GitLabPage<String> page =
                api().list(GitLabGenericRequest.get("/runs"), GitLabPageRequest.byPage(), WRAPPER, Wrapper::runs);

        assertThat(page.items()).isEmpty();
    }

    @Test
    void list_shouldThrow_whenWrapperItemsNull() {
        final GitLabGenericApi api = api();
        final GitLabGenericRequest request = GitLabGenericRequest.get("/runs");
        final GitLabPageRequest page = GitLabPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.list(request, page, WRAPPER, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("items");
    }

    @Test
    void list_shouldThrow_whenWrapperTypeNull() {
        final GitLabGenericApi api = api();
        final GitLabGenericRequest request = GitLabGenericRequest.get("/runs");
        final GitLabPageRequest page = GitLabPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.list(request, page, null, Wrapper::runs));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    private record Wrapper(int totalCount, @Nullable List<String> runs) {}

    private GitLabGenericApi api() {
        final GitLabCaller caller = GitLabApiTestClients.caller(transport);
        return new GitLabGenericApi(caller);
    }
}
