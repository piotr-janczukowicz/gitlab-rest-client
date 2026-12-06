package io.github.piotr_janczukowicz.gitlab.api.projectimport;

import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectImportEntity;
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
class GitLabProjectImportApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectImportApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectImportApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/import/bitbucket",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProjectImportEntity.class, "project-import-entity.json")));

        final GitLabProjectImportEntity result =
                call(api -> api.create(ProjectImportCatalogFixtures.projectImportCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.projectImportEntity());
        HTTP.verifyRequested(POST, "/api/v4/import/bitbucket");
        HTTP.verifyBody(
                POST,
                "/api/v4/import/bitbucket",
                GitLabApiStubSupport.json(ProjectImportCatalogFixtures.projectImportCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/import/bitbucket", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/import/bitbucket", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectImportApi, Object> request =
                api -> api.create(ProjectImportCatalogFixtures.projectImportCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/import/bitbucket");
    }
}
