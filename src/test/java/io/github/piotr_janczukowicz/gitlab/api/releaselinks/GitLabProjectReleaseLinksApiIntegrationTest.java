package io.github.piotr_janczukowicz.gitlab.api.releaselinks;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabReleaseLink;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectReleaseLinksApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectReleaseLinksApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectReleaseLinksApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabReleaseLink.class, "release-link.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabReleaseLink.class, "release-link.json") + "]"));

        final List<GitLabReleaseLink> items =
                call(api -> api.list("group/sub/project", "tag_name").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.releaseLink(), CommonCatalogFixtures.releaseLink());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabReleaseLink.class, "release-link.json")));

        final GitLabReleaseLink result = call(api -> api.create(
                "group/sub/project", "tag_name", ReleaseLinksCatalogFixtures.projectReleaseLinksCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.releaseLink());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links",
                GitLabApiStubSupport.json(ReleaseLinksCatalogFixtures.projectReleaseLinksCreatePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links",
                "Content-Type",
                "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectReleaseLinksApi, Object> request = api -> api.create(
                "group/sub/project", "tag_name", ReleaseLinksCatalogFixtures.projectReleaseLinksCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabReleaseLink.class, "release-link.json")));

        final Optional<GitLabReleaseLink> result =
                call(api -> api.get("group/sub/project", "tag_name", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.releaseLink());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabReleaseLink> result =
                call(api -> api.get("group/sub/project", "tag_name", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabReleaseLink.class, "release-link.json")));

        final GitLabReleaseLink result = call(api -> api.update(
                "group/sub/project",
                "tag_name",
                3_000_000_000L,
                ReleaseLinksCatalogFixtures.projectReleaseLinksUpdatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.releaseLink());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links/3000000000",
                GitLabApiStubSupport.json(ReleaseLinksCatalogFixtures.projectReleaseLinksUpdatePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectReleaseLinksApi, Object> request = api -> api.update(
                "group/sub/project",
                "tag_name",
                3_000_000_000L,
                ReleaseLinksCatalogFixtures.projectReleaseLinksUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabReleaseLink.class, "release-link.json")));

        final GitLabReleaseLink result = call(api -> api.update("group/sub/project", "tag_name", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.releaseLink());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectReleaseLinksApi, Object> request =
                api -> api.update("group/sub/project", "tag_name", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links/3000000000");
    }

    @Test
    void delete_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabReleaseLink.class, "release-link.json")));

        final Optional<GitLabReleaseLink> result =
                call(api -> api.delete("group/sub/project", "tag_name", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.releaseLink());
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectReleaseLinksApi, Object> request =
                api -> api.delete("group/sub/project", "tag_name", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links/3000000000");
    }

    @Test
    void delete_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links/3000000000",
                GitLabApiStubSupport.noContent());

        final Optional<GitLabReleaseLink> result =
                call(api -> api.delete("group/sub/project", "tag_name", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/assets/links/3000000000");
    }
}
