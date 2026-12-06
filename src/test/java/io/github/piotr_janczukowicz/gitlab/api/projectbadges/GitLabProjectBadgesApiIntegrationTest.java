package io.github.piotr_janczukowicz.gitlab.api.projectbadges;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBadge;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBasicBadgeDetails;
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
class GitLabProjectBadgesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectBadgesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectBadgesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectBadgesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectBadgesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/badges",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabBadge.class, "badge.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/projects/group%2Fsub%2Fproject/badges?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabBadge.class, "badge.json") + "]"));

        final List<GitLabBadge> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.badge(), CommonCatalogFixtures.badge());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/badges", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/badges",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabBadge.class, "badge.json")));

        final GitLabBadge result =
                call(api -> api.create("group/sub/project", ProjectBadgesCatalogFixtures.projectBadgesCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.badge());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/badges");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/badges",
                GitLabApiStubSupport.json(ProjectBadgesCatalogFixtures.projectBadgesCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/projects/group%2Fsub%2Fproject/badges", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/badges", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectBadgesApi, Object> request =
                api -> api.create("group/sub/project", ProjectBadgesCatalogFixtures.projectBadgesCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/badges");
    }

    @Test
    void getRender_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/badges/render",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabBasicBadgeDetails.class, "basic-badge-details.json")));

        final GitLabBasicBadgeDetails result = call(api ->
                api.getRender("group/sub/project", GitLabProjectBadgesGetRenderFilter.of("link_url", "image_url")));

        assertThat(result).isEqualTo(CommonCatalogFixtures.basicBadgeDetails());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/badges/render");
        HTTP.verifyQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/badges/render", "link_url", "link_url");
        HTTP.verifyQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/badges/render", "image_url", "image_url");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/badges/render");
    }

    @Test
    void getRender_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/badges/render", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectBadgesApi, Object> request = api ->
                api.getRender("group/sub/project", GitLabProjectBadgesGetRenderFilter.of("link_url", "image_url"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/badges/render");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/badges/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabBadge.class, "badge.json")));

        final Optional<GitLabBadge> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.badge());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/badges/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/badges/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/badges/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabBadge> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/badges/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/badges/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabBadge.class, "badge.json")));

        final GitLabBadge result = call(api -> api.update(
                "group/sub/project", 3_000_000_000L, ProjectBadgesCatalogFixtures.projectBadgesUpdatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.badge());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/badges/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/badges/3000000000",
                GitLabApiStubSupport.json(ProjectBadgesCatalogFixtures.projectBadgesUpdatePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/badges/3000000000", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/badges/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectBadgesApi, Object> request = api -> api.update(
                "group/sub/project", 3_000_000_000L, ProjectBadgesCatalogFixtures.projectBadgesUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/badges/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/badges/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabBadge.class, "badge.json")));

        final GitLabBadge result = call(api -> api.update("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.badge());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/badges/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/badges/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/badges/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectBadgesApi, Object> request =
                api -> api.update("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/badges/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/badges/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/badges/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/badges/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/badges/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectBadgesApi> request = api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/badges/3000000000");
    }
}
