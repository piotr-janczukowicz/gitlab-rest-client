package io.github.piotr_janczukowicz.gitlab.api.goproxy;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectGoProxyApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectGoProxyApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectGoProxyApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectGoProxyApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectGoProxyApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void callVList_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/go/module_name/@v/list",
                GitLabApiStubSupport.noContent());

        run(api -> api.callVList("group/sub/project", "module_name"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/go/module_name/@v/list");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/go/module_name/@v/list");
    }

    @Test
    void callVList_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/go/module_name/@v/list",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectGoProxyApi> request = api -> api.callVList("group/sub/project", "module_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/go/module_name/@v/list");
    }

    @Test
    void getVModuleVersionInfo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/go/module_name/@v/module_version.info",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabGoModuleVersion.class, "go-module-version.json")));

        final Optional<GitLabGoModuleVersion> result =
                call(api -> api.getVModuleVersionInfo("group/sub/project", "module_name", "module_version"));

        assertThat(result).contains(GoProxyCatalogFixtures.goModuleVersion());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/go/module_name/@v/module_version.info");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/go/module_name/@v/module_version.info");
    }

    @Test
    void getVModuleVersionInfo_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/go/module_name/@v/module_version.info",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabGoModuleVersion> result =
                call(api -> api.getVModuleVersionInfo("group/sub/project", "module_name", "module_version"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/go/module_name/@v/module_version.info");
    }

    @Test
    void callVModuleVersionMod_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/go/module_name/@v/module_version.mod",
                GitLabApiStubSupport.noContent());

        run(api -> api.callVModuleVersionMod("group/sub/project", "module_name", "module_version"));

        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/go/module_name/@v/module_version.mod");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/go/module_name/@v/module_version.mod");
    }

    @Test
    void callVModuleVersionMod_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/go/module_name/@v/module_version.mod",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectGoProxyApi> request =
                api -> api.callVModuleVersionMod("group/sub/project", "module_name", "module_version");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/go/module_name/@v/module_version.mod");
    }

    @Test
    void callVModuleVersionZip_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/go/module_name/@v/module_version.zip",
                GitLabApiStubSupport.noContent());

        run(api -> api.callVModuleVersionZip("group/sub/project", "module_name", "module_version"));

        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/go/module_name/@v/module_version.zip");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/go/module_name/@v/module_version.zip");
    }

    @Test
    void callVModuleVersionZip_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/go/module_name/@v/module_version.zip",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectGoProxyApi> request =
                api -> api.callVModuleVersionZip("group/sub/project", "module_name", "module_version");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/go/module_name/@v/module_version.zip");
    }
}
