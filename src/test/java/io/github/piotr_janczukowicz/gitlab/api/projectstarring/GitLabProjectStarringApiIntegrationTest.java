package io.github.piotr_janczukowicz.gitlab.api.projectstarring;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProject;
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
class GitLabProjectStarringApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectStarringApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectStarringApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void createStar_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/star",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProject.class, "project.json")));

        final GitLabProject result = call(api -> api.createStar("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.project());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/star");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/star");
    }

    @Test
    void createStar_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/star", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectStarringApi, Object> request = api -> api.createStar("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/star");
    }

    @Test
    void createUnstar_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/unstar",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProject.class, "project.json")));

        final GitLabProject result = call(api -> api.createUnstar("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.project());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/unstar");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/unstar");
    }

    @Test
    void createUnstar_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/unstar", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectStarringApi, Object> request = api -> api.createUnstar("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/unstar");
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/starrers",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabUserStarsProject.class, "user-stars-project.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/projects/group%2Fsub%2Fproject/starrers?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabUserStarsProject.class, "user-stars-project.json") + "]"));

        final List<GitLabUserStarsProject> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        ProjectStarringCatalogFixtures.userStarsProject(),
                        ProjectStarringCatalogFixtures.userStarsProject());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/starrers", 2);
    }
}
