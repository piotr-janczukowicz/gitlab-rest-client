package io.github.piotr_janczukowicz.gitlab.api.gitlabduo;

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
class GitLabDuoApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static void run(final IoConsumer<GitLabDuoApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabDuoApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void create_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/duo_code_review/evaluations", GitLabApiStubSupport.noContent());

        run(api -> api.create(DuoCatalogFixtures.duoCreatePayload()));

        HTTP.verifyRequested(POST, "/api/v4/duo_code_review/evaluations");
        HTTP.verifyBody(
                POST,
                "/api/v4/duo_code_review/evaluations",
                GitLabApiStubSupport.json(DuoCatalogFixtures.duoCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/duo_code_review/evaluations", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/duo_code_review/evaluations", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoApi> request = api -> api.create(DuoCatalogFixtures.duoCreatePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/duo_code_review/evaluations");
    }

    @Test
    void directAccess_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/ai/third_party_agents/direct_access", GitLabApiStubSupport.noContent());

        run(GitLabDuoApi::directAccess);

        HTTP.verifyRequested(POST, "/api/v4/ai/third_party_agents/direct_access");
        HTTP.verifyAbsentBody(POST, "/api/v4/ai/third_party_agents/direct_access");
    }

    @Test
    void directAccess_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/ai/third_party_agents/direct_access", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoApi> request = GitLabDuoApi::directAccess;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/ai/third_party_agents/direct_access");
    }

    @Test
    void gitCommand_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/ai/llm/git_command", GitLabApiStubSupport.noContent());

        run(api -> api.gitCommand(DuoCatalogFixtures.duoGitCommandPayload()));

        HTTP.verifyRequested(POST, "/api/v4/ai/llm/git_command");
        HTTP.verifyBody(
                POST,
                "/api/v4/ai/llm/git_command",
                GitLabApiStubSupport.json(DuoCatalogFixtures.duoGitCommandPayload()));
        HTTP.verifyHeader(POST, "/api/v4/ai/llm/git_command", "Content-Type", "application/json");
    }

    @Test
    void gitCommand_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/ai/llm/git_command", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoApi> request = api -> api.gitCommand(DuoCatalogFixtures.duoGitCommandPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/ai/llm/git_command");
    }
}
