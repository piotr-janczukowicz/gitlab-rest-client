package io.github.piotr_janczukowicz.gitlab.api.rubygems;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.io.TempDir;

@IntegrationTest
class GitLabProjectRubyGemsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectRubyGemsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectRubyGemsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectRubyGemsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectRubyGemsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void get_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/specs.4.8.gz",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.get("group/sub/project", GitLabProjectRubyGemsGetFileName.SPECS_4_8_GZ, out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/specs.4.8.gz");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/specs.4.8.gz");
        HTTP.verifyHeader(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/specs.4.8.gz",
                "Accept",
                "application/octet-stream, */*;q=0.1");
    }

    @Test
    void get_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/specs.4.8.gz",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written =
                call(api -> api.get("group/sub/project", GitLabProjectRubyGemsGetFileName.SPECS_4_8_GZ, target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void getQuickMarshal48_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/quick/Marshal.4.8/file_name",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getQuickMarshal48("group/sub/project", "file_name", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/quick/Marshal.4.8/file_name");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/quick/Marshal.4.8/file_name");
        HTTP.verifyHeader(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/quick/Marshal.4.8/file_name",
                "Accept",
                "application/octet-stream, */*;q=0.1");
    }

    @Test
    void getQuickMarshal48_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/quick/Marshal.4.8/file_name",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getQuickMarshal48("group/sub/project", "file_name", target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void getGem_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/gems/file_name",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getGem("group/sub/project", "file_name", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/gems/file_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/gems/file_name");
        HTTP.verifyHeader(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/gems/file_name",
                "Accept",
                "application/octet-stream, */*;q=0.1");
    }

    @Test
    void getGem_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/gems/file_name",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getGem("group/sub/project", "file_name", target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void authorizeApiV1Gem_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/api/v1/gems/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorizeApiV1Gem("group/sub/project"));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/api/v1/gems/authorize");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/api/v1/gems/authorize");
    }

    @Test
    void authorizeApiV1Gem_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/api/v1/gems/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectRubyGemsApi> request = api -> api.authorizeApiV1Gem("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/api/v1/gems/authorize");
    }

    @Test
    void createApiV1Gem_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/api/v1/gems",
                GitLabApiStubSupport.noContent());

        run(api -> api.createApiV1Gem(
                "group/sub/project",
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/api/v1/gems");
    }

    @Test
    void createApiV1Gem_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/api/v1/gems",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectRubyGemsApi> request = api -> api.createApiV1Gem(
                "group/sub/project",
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/api/v1/gems");
    }

    @Test
    void getApiV1Dependencies_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/api/v1/dependencies",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getApiV1Dependencies("group/sub/project", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/api/v1/dependencies");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/api/v1/dependencies", "gems");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/api/v1/dependencies");
        HTTP.verifyHeader(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/api/v1/dependencies",
                "Accept",
                "application/octet-stream, */*;q=0.1");
    }

    @Test
    void getApiV1Dependencies_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/rubygems/api/v1/dependencies",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getApiV1Dependencies("group/sub/project", target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }
}
