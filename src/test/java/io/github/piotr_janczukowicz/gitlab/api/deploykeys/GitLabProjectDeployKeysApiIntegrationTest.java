package io.github.piotr_janczukowicz.gitlab.api.deploykeys;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDeployKey;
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
class GitLabProjectDeployKeysApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectDeployKeysApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectDeployKeysApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectDeployKeysApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectDeployKeysApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabDeployKeysProject.class, "deploy-keys-project.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabDeployKeysProject.class, "deploy-keys-project.json") + "]"));

        final List<GitLabDeployKeysProject> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        DeployKeysCatalogFixtures.deployKeysProject(), DeployKeysCatalogFixtures.deployKeysProject());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabDeployKeysProject.class, "deploy-keys-project.json")));

        final GitLabDeployKeysProject result = call(
                api -> api.create("group/sub/project", DeployKeysCatalogFixtures.projectDeployKeysCreatePayload()));

        assertThat(result).isEqualTo(DeployKeysCatalogFixtures.deployKeysProject());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys",
                GitLabApiStubSupport.json(DeployKeysCatalogFixtures.projectDeployKeysCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectDeployKeysApi, Object> request =
                api -> api.create("group/sub/project", DeployKeysCatalogFixtures.projectDeployKeysCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabDeployKeysProject.class, "deploy-keys-project.json")));

        final Optional<GitLabDeployKeysProject> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(DeployKeysCatalogFixtures.deployKeysProject());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabDeployKeysProject> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabDeployKeysProject.class, "deploy-keys-project.json")));

        final GitLabDeployKeysProject result = call(api -> api.update(
                "group/sub/project", 3_000_000_000L, DeployKeysCatalogFixtures.projectDeployKeysUpdatePayload()));

        assertThat(result).isEqualTo(DeployKeysCatalogFixtures.deployKeysProject());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000",
                GitLabApiStubSupport.json(DeployKeysCatalogFixtures.projectDeployKeysUpdatePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectDeployKeysApi, Object> request = api -> api.update(
                "group/sub/project", 3_000_000_000L, DeployKeysCatalogFixtures.projectDeployKeysUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabDeployKeysProject.class, "deploy-keys-project.json")));

        final GitLabDeployKeysProject result = call(api -> api.update("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(DeployKeysCatalogFixtures.deployKeysProject());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectDeployKeysApi, Object> request =
                api -> api.update("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectDeployKeysApi> request = api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000");
    }

    @Test
    void enable_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000/enable",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDeployKey.class, "deploy-key.json")));

        final GitLabDeployKey result = call(api -> api.enable("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.deployKey());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000/enable");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000/enable");
    }

    @Test
    void enable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000/enable",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectDeployKeysApi, Object> request =
                api -> api.enable("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/deploy_keys/3000000000/enable");
    }
}
