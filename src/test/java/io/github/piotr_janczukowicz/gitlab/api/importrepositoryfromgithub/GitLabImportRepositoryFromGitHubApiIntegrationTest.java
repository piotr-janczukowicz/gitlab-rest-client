package io.github.piotr_janczukowicz.gitlab.api.importrepositoryfromgithub;

import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectEntity;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectImportEntity;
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
class GitLabImportRepositoryFromGitHubApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabImportRepositoryFromGitHubApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabImportRepositoryFromGitHubApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabImportRepositoryFromGitHubApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabImportRepositoryFromGitHubApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/import/github",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProjectEntity.class, "project-entity.json")));

        final GitLabProjectEntity result = call(
                api -> api.create(ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.projectEntity());
        HTTP.verifyRequested(POST, "/api/v4/import/github");
        HTTP.verifyBody(
                POST,
                "/api/v4/import/github",
                GitLabApiStubSupport.json(
                        ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/import/github", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/import/github", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabImportRepositoryFromGitHubApi, Object> request =
                api -> api.create(ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/import/github");
    }

    @Test
    void cancel_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/import/github/cancel",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProjectImportEntity.class, "project-import-entity.json")));

        final GitLabProjectImportEntity result = call(
                api -> api.cancel(ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCancelPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.projectImportEntity());
        HTTP.verifyRequested(POST, "/api/v4/import/github/cancel");
        HTTP.verifyBody(
                POST,
                "/api/v4/import/github/cancel",
                GitLabApiStubSupport.json(
                        ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCancelPayload()));
        HTTP.verifyHeader(POST, "/api/v4/import/github/cancel", "Content-Type", "application/json");
    }

    @Test
    void cancel_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/import/github/cancel", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabImportRepositoryFromGitHubApi, Object> request =
                api -> api.cancel(ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCancelPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/import/github/cancel");
    }

    @Test
    void createGist_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/import/github/gists", GitLabApiStubSupport.noContent());

        run(api -> api.createGist(
                ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCreateGistPayload()));

        HTTP.verifyRequested(POST, "/api/v4/import/github/gists");
        HTTP.verifyBody(
                POST,
                "/api/v4/import/github/gists",
                GitLabApiStubSupport.json(
                        ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCreateGistPayload()));
        HTTP.verifyHeader(POST, "/api/v4/import/github/gists", "Content-Type", "application/json");
    }

    @Test
    void createGist_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/import/github/gists", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabImportRepositoryFromGitHubApi> request = api ->
                api.createGist(ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCreateGistPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/import/github/gists");
    }
}
