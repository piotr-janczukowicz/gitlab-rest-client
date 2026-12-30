package io.github.piotr_janczukowicz.gitlab.api.projectsnippets;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserAgentDetail;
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
class GitLabProjectSnippetsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectSnippetsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectSnippetsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectSnippetsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectSnippetsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabProjectSnippet.class, "project-snippet.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/projects/group%2Fsub%2Fproject/snippets?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabProjectSnippet.class, "project-snippet.json") + "]"));

        final List<GitLabProjectSnippet> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        ProjectSnippetsCatalogFixtures.projectSnippet(),
                        ProjectSnippetsCatalogFixtures.projectSnippet());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProjectSnippet.class, "project-snippet.json")));

        final GitLabProjectSnippet result = call(
                api -> api.create("group/sub/project", ProjectSnippetsCatalogFixtures.projectSnippetsCreatePayload()));

        assertThat(result).isEqualTo(ProjectSnippetsCatalogFixtures.projectSnippet());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/snippets");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets",
                GitLabApiStubSupport.json(ProjectSnippetsCatalogFixtures.projectSnippetsCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/projects/group%2Fsub%2Fproject/snippets", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/snippets", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectSnippetsApi, Object> request =
                api -> api.create("group/sub/project", ProjectSnippetsCatalogFixtures.projectSnippetsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/snippets");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProjectSnippet.class, "project-snippet.json")));

        final Optional<GitLabProjectSnippet> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(ProjectSnippetsCatalogFixtures.projectSnippet());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabProjectSnippet> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProjectSnippet.class, "project-snippet.json")));

        final GitLabProjectSnippet result = call(api -> api.update(
                "group/sub/project", 3_000_000_000L, ProjectSnippetsCatalogFixtures.projectSnippetsUpdatePayload()));

        assertThat(result).isEqualTo(ProjectSnippetsCatalogFixtures.projectSnippet());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000",
                GitLabApiStubSupport.json(ProjectSnippetsCatalogFixtures.projectSnippetsUpdatePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectSnippetsApi, Object> request = api -> api.update(
                "group/sub/project", 3_000_000_000L, ProjectSnippetsCatalogFixtures.projectSnippetsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProjectSnippet.class, "project-snippet.json")));

        final GitLabProjectSnippet result = call(api -> api.update("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(ProjectSnippetsCatalogFixtures.projectSnippet());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectSnippetsApi, Object> request =
                api -> api.update("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectSnippetsApi> request = api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000");
    }

    @Test
    void getRaw_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/raw",
                GitLabApiStubSupport.okJson("echo hi"));

        final String text = call(api -> api.getRaw("group/sub/project", 3_000_000_000L));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/raw");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/raw");
        HTTP.verifyHeader(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/raw",
                "Accept",
                "text/plain, */*;q=0.1");
    }

    @Test
    void getFilesRaw_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/files/ref/file_path/raw",
                GitLabApiStubSupport.okJson("echo hi"));

        final String text = call(api -> api.getFilesRaw("group/sub/project", 3_000_000_000L, "ref", "file_path"));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/files/ref/file_path/raw");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/files/ref/file_path/raw");
        HTTP.verifyHeader(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/files/ref/file_path/raw",
                "Accept",
                "text/plain, */*;q=0.1");
    }

    @Test
    void getUserAgentDetail_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/user_agent_detail",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabUserAgentDetail.class, "user-agent-detail.json")));

        final Optional<GitLabUserAgentDetail> result =
                call(api -> api.getUserAgentDetail("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.userAgentDetail());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/user_agent_detail");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/user_agent_detail");
    }

    @Test
    void getUserAgentDetail_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/user_agent_detail",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabUserAgentDetail> result =
                call(api -> api.getUserAgentDetail("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/snippets/3000000000/user_agent_detail");
    }
}
