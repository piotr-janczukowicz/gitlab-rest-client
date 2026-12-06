package io.github.piotr_janczukowicz.gitlab.api.validategitlabciymlfile;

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
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectValidateGitlabCiYmlFileApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectValidateGitlabCiYmlFileApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectValidateGitlabCiYmlFileApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ci/lint",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCiLintResult.class, "ci-lint-result.json")));

        final GitLabCiLintResult result = call(api -> api.get("group/sub/project"));

        assertThat(result).isEqualTo(ValidateGitlabCiYmlFileCatalogFixtures.ciLintResult());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/ci/lint");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/ci/lint", "sha");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/ci/lint", "content_ref");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/ci/lint", "dry_run");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/ci/lint", "include_jobs");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/ci/lint", "ref");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/ci/lint", "dry_run_ref");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/ci/lint");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/ci/lint", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectValidateGitlabCiYmlFileApi, Object> request = api -> api.get("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/ci/lint");
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ci/lint",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCiLintResult.class, "ci-lint-result.json")));

        final GitLabCiLintResult result = call(api -> api.create(
                "group/sub/project",
                ValidateGitlabCiYmlFileCatalogFixtures.projectValidateGitlabCiYmlFileCreatePayload()));

        assertThat(result).isEqualTo(ValidateGitlabCiYmlFileCatalogFixtures.ciLintResult());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/ci/lint");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ci/lint",
                GitLabApiStubSupport.json(
                        ValidateGitlabCiYmlFileCatalogFixtures.projectValidateGitlabCiYmlFileCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/projects/group%2Fsub%2Fproject/ci/lint", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/ci/lint", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectValidateGitlabCiYmlFileApi, Object> request = api -> api.create(
                "group/sub/project",
                ValidateGitlabCiYmlFileCatalogFixtures.projectValidateGitlabCiYmlFileCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/ci/lint");
    }
}
