package io.github.piotr_janczukowicz.gitlab.api.dependencylistexports;

import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDependencyListExport;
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
class GitLabDependencyListExportsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabDependencyListExportsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabDependencyListExportsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/pipelines/group%2Fsub%2Fproject/dependency_list_exports",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabDependencyListExport.class, "dependency-list-export.json")));

        final GitLabDependencyListExport result = call(api -> api.create(
                "group/sub/project", DependencyListExportsCatalogFixtures.dependencyListExportsCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.dependencyListExport());
        HTTP.verifyRequested(POST, "/api/v4/pipelines/group%2Fsub%2Fproject/dependency_list_exports");
        HTTP.verifyBody(
                POST,
                "/api/v4/pipelines/group%2Fsub%2Fproject/dependency_list_exports",
                GitLabApiStubSupport.json(DependencyListExportsCatalogFixtures.dependencyListExportsCreatePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/pipelines/group%2Fsub%2Fproject/dependency_list_exports",
                "Content-Type",
                "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/pipelines/group%2Fsub%2Fproject/dependency_list_exports",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabDependencyListExportsApi, Object> request = api -> api.create(
                "group/sub/project", DependencyListExportsCatalogFixtures.dependencyListExportsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/pipelines/group%2Fsub%2Fproject/dependency_list_exports");
    }

    @Test
    void createWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/pipelines/group%2Fsub%2Fproject/dependency_list_exports",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabDependencyListExport.class, "dependency-list-export.json")));

        final GitLabDependencyListExport result = call(api -> api.create("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.dependencyListExport());
        HTTP.verifyRequested(POST, "/api/v4/pipelines/group%2Fsub%2Fproject/dependency_list_exports");
        HTTP.verifyAbsentBody(POST, "/api/v4/pipelines/group%2Fsub%2Fproject/dependency_list_exports");
    }

    @Test
    void createWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/pipelines/group%2Fsub%2Fproject/dependency_list_exports",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabDependencyListExportsApi, Object> request = api -> api.create("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/pipelines/group%2Fsub%2Fproject/dependency_list_exports");
    }
}
