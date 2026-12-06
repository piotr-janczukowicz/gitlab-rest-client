package io.github.piotr_janczukowicz.gitlab.api.tokeninformation;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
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
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabTokenInformationApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static void run(final IoConsumer<GitLabTokenInformationApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabTokenInformationApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void create_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/admin/token", GitLabApiStubSupport.noContent());

        run(api -> api.create(TokenInformationCatalogFixtures.tokenInformationCreatePayload()));

        HTTP.verifyRequested(POST, "/api/v4/admin/token");
        HTTP.verifyBody(
                POST,
                "/api/v4/admin/token",
                GitLabApiStubSupport.json(TokenInformationCatalogFixtures.tokenInformationCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/admin/token", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/admin/token", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabTokenInformationApi> request =
                api -> api.create(TokenInformationCatalogFixtures.tokenInformationCreatePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/admin/token");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/admin/token", GitLabApiStubSupport.noContent());

        run(api -> api.delete(GitLabTokenInformationDeleteFilter.of("token")));

        HTTP.verifyRequested(DELETE, "/api/v4/admin/token");
        HTTP.verifyQueryParam(DELETE, "/api/v4/admin/token", "token", "token");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/admin/token");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/admin/token", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabTokenInformationApi> request =
                api -> api.delete(GitLabTokenInformationDeleteFilter.of("token"));

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/admin/token");
    }
}
