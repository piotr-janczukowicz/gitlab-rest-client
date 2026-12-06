package io.github.piotr_janczukowicz.gitlab.api.releases;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabRelease;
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
class GitLabProjectReleasesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectReleasesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectReleasesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectReleasesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectReleasesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/releases",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabRelease.class, "release.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/projects/group%2Fsub%2Fproject/releases?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabRelease.class, "release.json") + "]"));

        final List<GitLabRelease> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.release(), CommonCatalogFixtures.release());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/releases", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/releases",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabRelease.class, "release.json")));

        final GitLabRelease result =
                call(api -> api.create("group/sub/project", ReleasesCatalogFixtures.projectReleasesCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.release());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/releases");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/releases",
                GitLabApiStubSupport.json(ReleasesCatalogFixtures.projectReleasesCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/projects/group%2Fsub%2Fproject/releases", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/releases", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectReleasesApi, Object> request =
                api -> api.create("group/sub/project", ReleasesCatalogFixtures.projectReleasesCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/releases");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabRelease.class, "release.json")));

        final Optional<GitLabRelease> result = call(api -> api.get("group/sub/project", "tag_name"));

        assertThat(result).contains(CommonCatalogFixtures.release());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name", "include_html_description");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name", GitLabApiStubSupport.notFound());

        final Optional<GitLabRelease> result = call(api -> api.get("group/sub/project", "tag_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabRelease.class, "release.json")));

        final GitLabRelease result = call(api ->
                api.update("group/sub/project", "tag_name", ReleasesCatalogFixtures.projectReleasesUpdatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.release());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name",
                GitLabApiStubSupport.json(ReleasesCatalogFixtures.projectReleasesUpdatePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectReleasesApi, Object> request = api ->
                api.update("group/sub/project", "tag_name", ReleasesCatalogFixtures.projectReleasesUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabRelease.class, "release.json")));

        final GitLabRelease result = call(api -> api.update("group/sub/project", "tag_name"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.release());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectReleasesApi, Object> request = api -> api.update("group/sub/project", "tag_name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name");
    }

    @Test
    void delete_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabRelease.class, "release.json")));

        final Optional<GitLabRelease> result = call(api -> api.delete("group/sub/project", "tag_name"));

        assertThat(result).contains(CommonCatalogFixtures.release());
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectReleasesApi, Object> request = api -> api.delete("group/sub/project", "tag_name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name");
    }

    @Test
    void delete_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name", GitLabApiStubSupport.noContent());

        final Optional<GitLabRelease> result = call(api -> api.delete("group/sub/project", "tag_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name");
    }

    @Test
    void callDownload_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/downloads/direct_asset_path",
                GitLabApiStubSupport.noContent());

        run(api -> api.callDownload("group/sub/project", "tag_name", "direct_asset_path"));

        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/downloads/direct_asset_path");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/downloads/direct_asset_path");
    }

    @Test
    void callDownload_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/downloads/direct_asset_path",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectReleasesApi> request =
                api -> api.callDownload("group/sub/project", "tag_name", "direct_asset_path");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/downloads/direct_asset_path");
    }

    @Test
    void callPermalinkLatest_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/permalink/latest",
                GitLabApiStubSupport.noContent());

        run(api -> api.callPermalinkLatest("group/sub/project"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/releases/permalink/latest");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/releases/permalink/latest");
    }

    @Test
    void callPermalinkLatest_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/permalink/latest",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectReleasesApi> request = api -> api.callPermalinkLatest("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/releases/permalink/latest");
    }

    @Test
    void callPermalinkLatestBySuffixPath_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/permalink/latest/suffix_path",
                GitLabApiStubSupport.noContent());

        run(api -> api.callPermalinkLatestBySuffixPath("group/sub/project", "suffix_path"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/releases/permalink/latest/suffix_path");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/releases/permalink/latest/suffix_path");
    }

    @Test
    void callPermalinkLatestBySuffixPath_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/permalink/latest/suffix_path",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectReleasesApi> request =
                api -> api.callPermalinkLatestBySuffixPath("group/sub/project", "suffix_path");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/releases/permalink/latest/suffix_path");
    }

    @Test
    void evidence_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/evidence",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabRelease.class, "release.json")));

        final GitLabRelease result = call(api -> api.evidence("group/sub/project", "tag_name"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.release());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/evidence");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/evidence");
    }

    @Test
    void evidence_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/evidence",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectReleasesApi, Object> request =
                api -> api.evidence("group/sub/project", "tag_name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/releases/tag_name/evidence");
    }
}
