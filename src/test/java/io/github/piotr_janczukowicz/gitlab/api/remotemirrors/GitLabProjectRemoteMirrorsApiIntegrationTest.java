package io.github.piotr_janczukowicz.gitlab.api.remotemirrors;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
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
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectRemoteMirrorsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectRemoteMirrorsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectRemoteMirrorsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectRemoteMirrorsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectRemoteMirrorsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabRemoteMirror.class, "remote-mirror.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabRemoteMirror.class, "remote-mirror.json") + "]"));

        final List<GitLabRemoteMirror> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        RemoteMirrorsCatalogFixtures.remoteMirror(), RemoteMirrorsCatalogFixtures.remoteMirror());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabRemoteMirror.class, "remote-mirror.json")));

        final GitLabRemoteMirror result = call(api ->
                api.create("group/sub/project", RemoteMirrorsCatalogFixtures.projectRemoteMirrorsCreatePayload()));

        assertThat(result).isEqualTo(RemoteMirrorsCatalogFixtures.remoteMirror());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors",
                GitLabApiStubSupport.json(RemoteMirrorsCatalogFixtures.projectRemoteMirrorsCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectRemoteMirrorsApi, Object> request = api ->
                api.create("group/sub/project", RemoteMirrorsCatalogFixtures.projectRemoteMirrorsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabRemoteMirror.class, "remote-mirror.json")));

        final Optional<GitLabRemoteMirror> result = call(api -> api.get("group/sub/project", "mirror_id"));

        assertThat(result).contains(RemoteMirrorsCatalogFixtures.remoteMirror());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabRemoteMirror> result = call(api -> api.get("group/sub/project", "mirror_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabRemoteMirror.class, "remote-mirror.json")));

        final GitLabRemoteMirror result = call(api -> api.update(
                "group/sub/project", "mirror_id", RemoteMirrorsCatalogFixtures.projectRemoteMirrorsUpdatePayload()));

        assertThat(result).isEqualTo(RemoteMirrorsCatalogFixtures.remoteMirror());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id",
                GitLabApiStubSupport.json(RemoteMirrorsCatalogFixtures.projectRemoteMirrorsUpdatePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectRemoteMirrorsApi, Object> request = api -> api.update(
                "group/sub/project", "mirror_id", RemoteMirrorsCatalogFixtures.projectRemoteMirrorsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabRemoteMirror.class, "remote-mirror.json")));

        final GitLabRemoteMirror result = call(api -> api.update("group/sub/project", "mirror_id"));

        assertThat(result).isEqualTo(RemoteMirrorsCatalogFixtures.remoteMirror());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectRemoteMirrorsApi, Object> request =
                api -> api.update("group/sub/project", "mirror_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", "mirror_id"));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectRemoteMirrorsApi> request = api -> api.delete("group/sub/project", "mirror_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id");
    }

    @Test
    void sync_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id/sync",
                GitLabApiStubSupport.noContent());

        run(api -> api.sync("group/sub/project", "mirror_id"));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id/sync");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id/sync");
    }

    @Test
    void sync_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id/sync",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectRemoteMirrorsApi> request = api -> api.sync("group/sub/project", "mirror_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id/sync");
    }

    @Test
    void callPublicKey_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id/public_key",
                GitLabApiStubSupport.noContent());

        run(api -> api.callPublicKey("group/sub/project", "mirror_id"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id/public_key");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id/public_key");
    }

    @Test
    void callPublicKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id/public_key",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectRemoteMirrorsApi> request =
                api -> api.callPublicKey("group/sub/project", "mirror_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/remote_mirrors/mirror_id/public_key");
    }
}
