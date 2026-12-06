package io.github.piotr_janczukowicz.gitlab.api.sidekiq;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabSidekiqApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabSidekiqApi api() {
        return new GitLabSidekiqApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabSidekiqApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getConcurrencyLimit_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabSidekiqConcurrencyLimit.class, "sidekiq-concurrency-limit.json")));

        final Optional<GitLabSidekiqConcurrencyLimit> result = api().getConcurrencyLimit("worker_class");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(SidekiqCatalogFixtures.sidekiqConcurrencyLimit());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/admin/sidekiq/concurrency_limits/worker_class");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getConcurrencyLimit_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabSidekiqConcurrencyLimit> result = api().getConcurrencyLimit("worker_class");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getConcurrencyLimit_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabSidekiqApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getConcurrencyLimit(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workerClass");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateConcurrencyLimit_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabSidekiqConcurrencyLimit.class, "sidekiq-concurrency-limit.json")));

        final GitLabSidekiqConcurrencyLimit result = api().updateConcurrencyLimit(
                        "worker_class", SidekiqCatalogFixtures.sidekiqUpdateConcurrencyLimitPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(SidekiqCatalogFixtures.sidekiqConcurrencyLimit());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/admin/sidekiq/concurrency_limits/worker_class");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"limit\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateConcurrencyLimit_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateConcurrencyLimit(
                        "worker_class", SidekiqCatalogFixtures.sidekiqUpdateConcurrencyLimitPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateConcurrencyLimit_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabSidekiqApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateConcurrencyLimit("worker_class", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateConcurrencyLimit_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabSidekiqApi api = api();
        final GitLabSidekiqUpdateConcurrencyLimitPayload payload =
                SidekiqCatalogFixtures.sidekiqUpdateConcurrencyLimitPayload();

        final Throwable thrown = catchThrowable(() -> api.updateConcurrencyLimit(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workerClass");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteConcurrencyLimit_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabSidekiqConcurrencyLimit.class, "sidekiq-concurrency-limit.json")));

        final Optional<GitLabSidekiqConcurrencyLimit> result = api().deleteConcurrencyLimit("worker_class");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(SidekiqCatalogFixtures.sidekiqConcurrencyLimit());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/admin/sidekiq/concurrency_limits/worker_class");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteConcurrencyLimit_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteConcurrencyLimit("worker_class"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void deleteConcurrencyLimit_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitLabSidekiqConcurrencyLimit> result = api().deleteConcurrencyLimit("worker_class");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteConcurrencyLimit_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabSidekiqApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteConcurrencyLimit(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workerClass");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
