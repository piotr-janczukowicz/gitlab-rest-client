package io.github.piotr_janczukowicz.gitlab.api.repositorysubmodules;

import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCommitDetail;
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
class GitLabProjectRepositorySubmodulesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectRepositorySubmodulesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectRepositorySubmodulesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/submodules/submodule",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCommitDetail.class, "commit-detail.json")));

        final GitLabCommitDetail result = call(api -> api.update(
                "group/sub/project",
                "submodule",
                RepositorySubmodulesCatalogFixtures.projectRepositorySubmodulesUpdatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.commitDetail());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/repository/submodules/submodule");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/submodules/submodule",
                GitLabApiStubSupport.json(
                        RepositorySubmodulesCatalogFixtures.projectRepositorySubmodulesUpdatePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/submodules/submodule",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/submodules/submodule",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectRepositorySubmodulesApi, Object> request = api -> api.update(
                "group/sub/project",
                "submodule",
                RepositorySubmodulesCatalogFixtures.projectRepositorySubmodulesUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/repository/submodules/submodule");
    }
}
