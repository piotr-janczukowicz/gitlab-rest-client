package io.github.piotr_janczukowicz.gitlab.api.importrepositoryfrombitbucketserver;

import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectEntity;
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
class GitLabImportRepositoryFromBitbucketServerApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabImportRepositoryFromBitbucketServerApi, R> request)
            throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabImportRepositoryFromBitbucketServerApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/import/bitbucket_server",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProjectEntity.class, "project-entity.json")));

        final GitLabProjectEntity result = call(api -> api.create(
                ImportRepositoryFromBitbucketServerCatalogFixtures.importRepositoryFromBitbucketServerCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.projectEntity());
        HTTP.verifyRequested(POST, "/api/v4/import/bitbucket_server");
        HTTP.verifyBody(
                POST,
                "/api/v4/import/bitbucket_server",
                GitLabApiStubSupport.json(
                        ImportRepositoryFromBitbucketServerCatalogFixtures
                                .importRepositoryFromBitbucketServerCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/import/bitbucket_server", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/import/bitbucket_server", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabImportRepositoryFromBitbucketServerApi, Object> request = api -> api.create(
                ImportRepositoryFromBitbucketServerCatalogFixtures.importRepositoryFromBitbucketServerCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/import/bitbucket_server");
    }
}
