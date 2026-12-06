package io.github.piotr_janczukowicz.gitlab.api.projectwikis;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabWikiAttachment;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabWikiPage;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabWikiPageBasic;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.http.MultipartFormData;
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
class GitLabProjectWikisApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectWikisApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectWikisApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectWikisApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectWikisApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/wikis",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabWikiPageBasic.class, "wiki-page-basic.json") + "]"));

        final List<GitLabWikiPageBasic> result = call(api -> api.list("group/sub/project"));

        assertThat(result).containsExactly(CommonCatalogFixtures.wikiPageBasic());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/wikis");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/wikis", "with_content");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/wikis");
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/wikis",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabWikiPage.class, "wiki-page.json")));

        final GitLabWikiPage result =
                call(api -> api.create("group/sub/project", ProjectWikisCatalogFixtures.projectWikisCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.wikiPage());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/wikis");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/wikis",
                GitLabApiStubSupport.json(ProjectWikisCatalogFixtures.projectWikisCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/projects/group%2Fsub%2Fproject/wikis", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/wikis", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectWikisApi, Object> request =
                api -> api.create("group/sub/project", ProjectWikisCatalogFixtures.projectWikisCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/wikis");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/wikis/slug",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabWikiPage.class, "wiki-page.json")));

        final Optional<GitLabWikiPage> result = call(api -> api.get("group/sub/project", "slug"));

        assertThat(result).contains(CommonCatalogFixtures.wikiPage());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/wikis/slug");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/wikis/slug", "version");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/wikis/slug", "render_html");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/wikis/slug");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/wikis/slug", GitLabApiStubSupport.notFound());

        final Optional<GitLabWikiPage> result = call(api -> api.get("group/sub/project", "slug"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/wikis/slug");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/wikis/slug",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabWikiPage.class, "wiki-page.json")));

        final GitLabWikiPage result = call(api ->
                api.update("group/sub/project", "slug", ProjectWikisCatalogFixtures.projectWikisUpdatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.wikiPage());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/wikis/slug");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/wikis/slug",
                GitLabApiStubSupport.json(ProjectWikisCatalogFixtures.projectWikisUpdatePayload()));
        HTTP.verifyHeader(PUT, "/api/v4/projects/group%2Fsub%2Fproject/wikis/slug", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/wikis/slug", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectWikisApi, Object> request =
                api -> api.update("group/sub/project", "slug", ProjectWikisCatalogFixtures.projectWikisUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/wikis/slug");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/wikis/slug",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabWikiPage.class, "wiki-page.json")));

        final GitLabWikiPage result = call(api -> api.update("group/sub/project", "slug"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.wikiPage());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/wikis/slug");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/wikis/slug");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/wikis/slug", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectWikisApi, Object> request = api -> api.update("group/sub/project", "slug");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/wikis/slug");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/wikis/slug", GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", "slug"));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/wikis/slug");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/wikis/slug");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/wikis/slug", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectWikisApi> request = api -> api.delete("group/sub/project", "slug");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/wikis/slug");
    }

    @Test
    void createAttachment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/wikis/attachments",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabWikiAttachment.class, "wiki-attachment.json")));

        final GitLabWikiAttachment result = call(api -> api.createAttachment(
                "group/sub/project",
                MultipartFormData.builder().text("field", "value").build()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.wikiAttachment());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/wikis/attachments");
    }

    @Test
    void createAttachment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/wikis/attachments", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectWikisApi, Object> request = api -> api.createAttachment(
                "group/sub/project",
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/wikis/attachments");
    }
}
