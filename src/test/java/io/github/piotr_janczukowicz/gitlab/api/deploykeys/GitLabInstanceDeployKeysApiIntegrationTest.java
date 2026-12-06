package io.github.piotr_janczukowicz.gitlab.api.deploykeys;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabInstanceDeployKeysApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabInstanceDeployKeysApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabInstanceDeployKeysApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/deploy_keys",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabDeployKey.class, "deploy-key.json") + "]")
                        .header("Link", "<" + base + "/api/v4/deploy_keys?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabDeployKey.class, "deploy-key.json") + "]"));

        final List<GitLabDeployKey> items = call(api -> api.list().all());

        assertThat(items).containsExactly(CommonCatalogFixtures.deployKey(), CommonCatalogFixtures.deployKey());
        HTTP.verifyRequested(GET, "/api/v4/deploy_keys", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/deploy_keys",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDeployKey.class, "deploy-key.json")));

        final GitLabDeployKey result =
                call(api -> api.create(DeployKeysCatalogFixtures.instanceDeployKeysCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.deployKey());
        HTTP.verifyRequested(POST, "/api/v4/deploy_keys");
        HTTP.verifyBody(
                POST,
                "/api/v4/deploy_keys",
                GitLabApiStubSupport.json(DeployKeysCatalogFixtures.instanceDeployKeysCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/deploy_keys", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/deploy_keys", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabInstanceDeployKeysApi, Object> request =
                api -> api.create(DeployKeysCatalogFixtures.instanceDeployKeysCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/deploy_keys");
    }
}
