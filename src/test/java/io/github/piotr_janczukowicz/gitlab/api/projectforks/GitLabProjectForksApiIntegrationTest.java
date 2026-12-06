package io.github.piotr_janczukowicz.gitlab.api.projectforks;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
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
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectForksApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectForksApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectForksApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectForksApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectForksApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/fork",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProject.class, "project.json")));

        final GitLabProject result =
                call(api -> api.create("group/sub/project", ProjectForksCatalogFixtures.projectForksCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.project());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/fork");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/fork",
                GitLabApiStubSupport.json(ProjectForksCatalogFixtures.projectForksCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/projects/group%2Fsub%2Fproject/fork", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/fork", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectForksApi, Object> request =
                api -> api.create("group/sub/project", ProjectForksCatalogFixtures.projectForksCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/fork");
    }

    @Test
    void createWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/fork",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProject.class, "project.json")));

        final GitLabProject result = call(api -> api.create("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.project());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/fork");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/fork");
    }

    @Test
    void createWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/fork", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectForksApi, Object> request = api -> api.create("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/fork");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/fork", GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project"));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/fork");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/fork");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/fork", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectForksApi> request = api -> api.delete("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/fork");
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/forks",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabProject.class, "project.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/projects/group%2Fsub%2Fproject/forks?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabProject.class, "project.json") + "]"));

        final List<GitLabProject> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.project(), CommonCatalogFixtures.project());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/forks", 2);
    }

    @Test
    void createByForkedFromId_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/fork/forked_from_id",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProject.class, "project.json")));

        final GitLabProject result = call(api -> api.createByForkedFromId("group/sub/project", "forked_from_id"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.project());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/fork/forked_from_id");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/fork/forked_from_id");
    }

    @Test
    void createByForkedFromId_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/fork/forked_from_id", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectForksApi, Object> request =
                api -> api.createByForkedFromId("group/sub/project", "forked_from_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/fork/forked_from_id");
    }
}
