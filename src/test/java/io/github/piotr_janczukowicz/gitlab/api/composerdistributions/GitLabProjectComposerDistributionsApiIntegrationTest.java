package io.github.piotr_janczukowicz.gitlab.api.composerdistributions;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectComposerDistributionsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static void run(final IoConsumer<GitLabProjectComposerDistributionsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectComposerDistributionsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void callGroupPackagesComposerPackages_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/group/group%2Fsub%2Fproject/-/packages/composer/packages",
                GitLabApiStubSupport.noContent());

        run(api -> api.callGroupPackagesComposerPackages("group/sub/project"));

        HTTP.verifyRequested(GET, "/api/v4/group/group%2Fsub%2Fproject/-/packages/composer/packages");
        HTTP.verifyAbsentBody(GET, "/api/v4/group/group%2Fsub%2Fproject/-/packages/composer/packages");
    }

    @Test
    void callGroupPackagesComposerPackages_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/group/group%2Fsub%2Fproject/-/packages/composer/packages",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectComposerDistributionsApi> request =
                api -> api.callGroupPackagesComposerPackages("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/group/group%2Fsub%2Fproject/-/packages/composer/packages");
    }

    @Test
    void callGroupPackagesComposerP_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET, "/api/v4/group/group%2Fsub%2Fproject/-/packages/composer/p/sha", GitLabApiStubSupport.noContent());

        run(api -> api.callGroupPackagesComposerP("group/sub/project", "sha"));

        HTTP.verifyRequested(GET, "/api/v4/group/group%2Fsub%2Fproject/-/packages/composer/p/sha");
        HTTP.verifyAbsentBody(GET, "/api/v4/group/group%2Fsub%2Fproject/-/packages/composer/p/sha");
    }

    @Test
    void callGroupPackagesComposerP_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET, "/api/v4/group/group%2Fsub%2Fproject/-/packages/composer/p/sha", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectComposerDistributionsApi> request =
                api -> api.callGroupPackagesComposerP("group/sub/project", "sha");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/group/group%2Fsub%2Fproject/-/packages/composer/p/sha");
    }

    @Test
    void callGroupPackagesComposerP2_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/group/group%2Fsub%2Fproject/-/packages/composer/p2/package_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.callGroupPackagesComposerP2("group/sub/project", "package_name"));

        HTTP.verifyRequested(GET, "/api/v4/group/group%2Fsub%2Fproject/-/packages/composer/p2/package_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/group/group%2Fsub%2Fproject/-/packages/composer/p2/package_name");
    }

    @Test
    void callGroupPackagesComposerP2_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/group/group%2Fsub%2Fproject/-/packages/composer/p2/package_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectComposerDistributionsApi> request =
                api -> api.callGroupPackagesComposerP2("group/sub/project", "package_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/group/group%2Fsub%2Fproject/-/packages/composer/p2/package_name");
    }

    @Test
    void callGroupPackagesComposer_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/group/group%2Fsub%2Fproject/-/packages/composer/package_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.callGroupPackagesComposer("group/sub/project", "package_name"));

        HTTP.verifyRequested(GET, "/api/v4/group/group%2Fsub%2Fproject/-/packages/composer/package_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/group/group%2Fsub%2Fproject/-/packages/composer/package_name");
    }

    @Test
    void callGroupPackagesComposer_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/group/group%2Fsub%2Fproject/-/packages/composer/package_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectComposerDistributionsApi> request =
                api -> api.callGroupPackagesComposer("group/sub/project", "package_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/group/group%2Fsub%2Fproject/-/packages/composer/package_name");
    }

    @Test
    void create_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/composer", GitLabApiStubSupport.noContent());

        run(api -> api.create(
                "group/sub/project", ComposerDistributionsCatalogFixtures.projectComposerDistributionsCreatePayload()));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/composer");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/composer",
                GitLabApiStubSupport.json(
                        ComposerDistributionsCatalogFixtures.projectComposerDistributionsCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/composer", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/composer", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectComposerDistributionsApi> request = api -> api.create(
                "group/sub/project", ComposerDistributionsCatalogFixtures.projectComposerDistributionsCreatePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/composer");
    }

    @Test
    void createWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/composer", GitLabApiStubSupport.noContent());

        run(api -> api.create("group/sub/project"));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/composer");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/composer");
    }

    @Test
    void createWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/composer", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectComposerDistributionsApi> request = api -> api.create("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/composer");
    }

    @Test
    void callArchive_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/composer/archives/package_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.callArchive(
                "group/sub/project", "package_name", GitLabProjectComposerDistributionsCallArchiveFilter.of("sha")));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/composer/archives/package_name");
        HTTP.verifyQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/composer/archives/package_name", "sha", "sha");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/composer/archives/package_name");
    }

    @Test
    void callArchive_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/composer/archives/package_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectComposerDistributionsApi> request = api -> api.callArchive(
                "group/sub/project", "package_name", GitLabProjectComposerDistributionsCallArchiveFilter.of("sha"));

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/composer/archives/package_name");
    }
}
