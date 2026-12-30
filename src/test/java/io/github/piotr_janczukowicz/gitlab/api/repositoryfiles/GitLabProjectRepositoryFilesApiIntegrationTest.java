package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.HEAD;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.io.TempDir;

@IntegrationTest
class GitLabProjectRepositoryFilesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectRepositoryFilesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectRepositoryFilesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectRepositoryFilesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectRepositoryFilesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listBlame_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path/blame",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabBlameRange.class, "blame-range.json") + "]"));

        final List<GitLabBlameRange> result = call(api -> api.listBlame(
                "group/sub/project", "file_path", GitLabProjectRepositoryFilesListBlameFilter.of("ref", 1, 1)));

        assertThat(result).containsExactly(RepositoryFilesCatalogFixtures.blameRange());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path/blame");
        HTTP.verifyQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path/blame", "ref", "ref");
        HTTP.verifyQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path/blame", "range[start]", "1");
        HTTP.verifyQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path/blame", "range[end]", "1");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path/blame", "range");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path/blame");
    }

    @Test
    void headBlame_shouldReturnTrue_whenTheResourceExists() throws Exception {
        HTTP.stub(HEAD, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path/blame", 200);

        final boolean exists = call(api ->
                api.headBlame("group/sub/project", "file_path", GitLabProjectRepositoryFilesHeadBlameFilter.of("ref")));

        assertThat(exists).isTrue();
    }

    @Test
    void getRaw_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path/raw",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getRaw("group/sub/project", "file_path", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path/raw");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path/raw", "ref");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path/raw", "lfs");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path/raw");
        HTTP.verifyHeader(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path/raw",
                "Accept",
                "application/octet-stream, */*;q=0.1");
    }

    @Test
    void getRaw_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path/raw",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getRaw("group/sub/project", "file_path", target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabProjectRepositoryFilesGetResponse.class, "project-repository-files-get-response.json")));

        final Optional<GitLabProjectRepositoryFilesGetResponse> result =
                call(api -> api.get("group/sub/project", "file_path", GitLabProjectRepositoryFilesGetFilter.of("ref")));

        assertThat(result).contains(RepositoryFilesCatalogFixtures.projectRepositoryFilesGetResponse());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path");
        HTTP.verifyQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path", "ref", "ref");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabProjectRepositoryFilesGetResponse> result =
                call(api -> api.get("group/sub/project", "file_path", GitLabProjectRepositoryFilesGetFilter.of("ref")));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path");
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabProjectRepositoryFilesCreateResponse.class,
                        "project-repository-files-create-response.json")));

        final GitLabProjectRepositoryFilesCreateResponse result = call(api -> api.create(
                "group/sub/project",
                "file_path",
                RepositoryFilesCatalogFixtures.projectRepositoryFilesCreatePayload()));

        assertThat(result).isEqualTo(RepositoryFilesCatalogFixtures.projectRepositoryFilesCreateResponse());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path",
                GitLabApiStubSupport.json(RepositoryFilesCatalogFixtures.projectRepositoryFilesCreatePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path",
                "Content-Type",
                "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectRepositoryFilesApi, Object> request = api -> api.create(
                "group/sub/project", "file_path", RepositoryFilesCatalogFixtures.projectRepositoryFilesCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabProjectRepositoryFilesUpdateResponse.class,
                        "project-repository-files-update-response.json")));

        final GitLabProjectRepositoryFilesUpdateResponse result = call(api -> api.update(
                "group/sub/project",
                "file_path",
                RepositoryFilesCatalogFixtures.projectRepositoryFilesUpdatePayload()));

        assertThat(result).isEqualTo(RepositoryFilesCatalogFixtures.projectRepositoryFilesUpdateResponse());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path",
                GitLabApiStubSupport.json(RepositoryFilesCatalogFixtures.projectRepositoryFilesUpdatePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectRepositoryFilesApi, Object> request = api -> api.update(
                "group/sub/project", "file_path", RepositoryFilesCatalogFixtures.projectRepositoryFilesUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete(
                "group/sub/project",
                "file_path",
                GitLabProjectRepositoryFilesDeleteFilter.of("branch", "commit_message")));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path");
        HTTP.verifyQueryParam(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path", "branch", "branch");
        HTTP.verifyQueryParam(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path",
                "commit_message",
                "commit_message");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path", "start_branch");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path", "author_email");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path", "author_name");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path", "last_commit_id");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectRepositoryFilesApi> request = api -> api.delete(
                "group/sub/project",
                "file_path",
                GitLabProjectRepositoryFilesDeleteFilter.of("branch", "commit_message"));

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path");
    }

    @Test
    void head_shouldReturnTrue_whenTheResourceExists() throws Exception {
        HTTP.stub(HEAD, "/api/v4/projects/group%2Fsub%2Fproject/repository/files/file_path", 200);

        final boolean exists = call(
                api -> api.head("group/sub/project", "file_path", GitLabProjectRepositoryFilesHeadFilter.of("ref")));

        assertThat(exists).isTrue();
    }
}
