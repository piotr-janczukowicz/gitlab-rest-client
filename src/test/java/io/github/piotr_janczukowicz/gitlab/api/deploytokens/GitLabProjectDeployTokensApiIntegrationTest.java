package io.github.piotr_janczukowicz.gitlab.api.deploytokens;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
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
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectDeployTokensApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectDeployTokensApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectDeployTokensApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectDeployTokensApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectDeployTokensApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/deploy_tokens",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabDeployToken.class, "deploy-token.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/deploy_tokens?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabDeployToken.class, "deploy-token.json") + "]"));

        final List<GitLabDeployToken> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(DeployTokensCatalogFixtures.deployToken(), DeployTokensCatalogFixtures.deployToken());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/deploy_tokens", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/deploy_tokens",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabDeployTokenWithToken.class, "deploy-token-with-token.json")));

        final GitLabDeployTokenWithToken result = call(
                api -> api.create("group/sub/project", DeployTokensCatalogFixtures.projectDeployTokensCreatePayload()));

        assertThat(result).isEqualTo(DeployTokensCatalogFixtures.deployTokenWithToken());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/deploy_tokens");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/deploy_tokens",
                GitLabApiStubSupport.json(DeployTokensCatalogFixtures.projectDeployTokensCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/deploy_tokens", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/deploy_tokens", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectDeployTokensApi, Object> request =
                api -> api.create("group/sub/project", DeployTokensCatalogFixtures.projectDeployTokensCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/deploy_tokens");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/deploy_tokens/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDeployToken.class, "deploy-token.json")));

        final Optional<GitLabDeployToken> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(DeployTokensCatalogFixtures.deployToken());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/deploy_tokens/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/deploy_tokens/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/deploy_tokens/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabDeployToken> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/deploy_tokens/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/deploy_tokens/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/deploy_tokens/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/deploy_tokens/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/deploy_tokens/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectDeployTokensApi> request = api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/deploy_tokens/3000000000");
    }
}
