package io.github.piotr_janczukowicz.gitlab.api.glql;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabGlqlApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabGlqlApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabGlqlApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabGlqlApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabGlqlApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/glql",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGlqlResult.class, "glql-result.json")));

        final GitLabGlqlResult result = call(api -> api.create(GlqlCatalogFixtures.glqlCreatePayload()));

        assertThat(result).isEqualTo(GlqlCatalogFixtures.glqlResult());
        HTTP.verifyRequested(POST, "/api/v4/glql");
        HTTP.verifyBody(POST, "/api/v4/glql", GitLabApiStubSupport.json(GlqlCatalogFixtures.glqlCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/glql", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/glql", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGlqlApi, Object> request = api -> api.create(GlqlCatalogFixtures.glqlCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/glql");
    }

    @Test
    void call_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/glql/schema", GitLabApiStubSupport.noContent());

        run(GitLabGlqlApi::call);

        HTTP.verifyRequested(GET, "/api/v4/glql/schema");
        HTTP.verifyAbsentBody(GET, "/api/v4/glql/schema");
    }

    @Test
    void call_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/glql/schema", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGlqlApi> request = GitLabGlqlApi::call;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/glql/schema");
    }
}
