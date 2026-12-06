package io.github.piotr_janczukowicz.gitlab.api.debiandistributions;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPackageDebianDistribution;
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
class GitLabProjectDebianDistributionsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectDebianDistributionsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectDebianDistributionsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectDebianDistributionsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectDebianDistributionsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabPackageDebianDistribution.class, "package-debian-distribution.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabPackageDebianDistribution.class, "package-debian-distribution.json")
                        + "]"));

        final List<GitLabPackageDebianDistribution> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.packageDebianDistribution(),
                        CommonCatalogFixtures.packageDebianDistribution());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPackageDebianDistribution.class, "package-debian-distribution.json")));

        final GitLabPackageDebianDistribution result = call(api -> api.create(
                "group/sub/project", DebianDistributionsCatalogFixtures.projectDebianDistributionsCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.packageDebianDistribution());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions",
                GitLabApiStubSupport.json(
                        DebianDistributionsCatalogFixtures.projectDebianDistributionsCreatePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions",
                "Content-Type",
                "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectDebianDistributionsApi, Object> request = api -> api.create(
                "group/sub/project", DebianDistributionsCatalogFixtures.projectDebianDistributionsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPackageDebianDistribution.class, "package-debian-distribution.json")));

        final Optional<GitLabPackageDebianDistribution> result = call(api -> api.get("group/sub/project", "codename"));

        assertThat(result).contains(CommonCatalogFixtures.packageDebianDistribution());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabPackageDebianDistribution> result = call(api -> api.get("group/sub/project", "codename"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPackageDebianDistribution.class, "package-debian-distribution.json")));

        final GitLabPackageDebianDistribution result = call(api -> api.update(
                "group/sub/project",
                "codename",
                DebianDistributionsCatalogFixtures.projectDebianDistributionsUpdatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.packageDebianDistribution());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename",
                GitLabApiStubSupport.json(
                        DebianDistributionsCatalogFixtures.projectDebianDistributionsUpdatePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectDebianDistributionsApi, Object> request = api -> api.update(
                "group/sub/project",
                "codename",
                DebianDistributionsCatalogFixtures.projectDebianDistributionsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPackageDebianDistribution.class, "package-debian-distribution.json")));

        final GitLabPackageDebianDistribution result = call(api -> api.update("group/sub/project", "codename"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.packageDebianDistribution());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectDebianDistributionsApi, Object> request =
                api -> api.update("group/sub/project", "codename");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", "codename"));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename", "suite");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename", "origin");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename", "label");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename", "version");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename", "description");
        HTTP.verifyNoQueryParam(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename",
                "valid_time_duration_seconds");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename", "components");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename", "architectures");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectDebianDistributionsApi> request =
                api -> api.delete("group/sub/project", "codename");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename");
    }

    @Test
    void getKeyAsc_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename/key.asc",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPackageDebianDistribution.class, "package-debian-distribution.json")));

        final Optional<GitLabPackageDebianDistribution> result =
                call(api -> api.getKeyAsc("group/sub/project", "codename"));

        assertThat(result).contains(CommonCatalogFixtures.packageDebianDistribution());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename/key.asc");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename/key.asc");
    }

    @Test
    void getKeyAsc_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename/key.asc",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabPackageDebianDistribution> result =
                call(api -> api.getKeyAsc("group/sub/project", "codename"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/debian_distributions/codename/key.asc");
    }
}
