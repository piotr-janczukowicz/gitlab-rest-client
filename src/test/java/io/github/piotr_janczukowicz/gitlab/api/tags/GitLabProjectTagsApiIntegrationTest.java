package io.github.piotr_janczukowicz.gitlab.api.tags;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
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
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectTagsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectTagsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectTagsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectTagsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectTagsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/tags",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabTag.class, "tag.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/repository/tags?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabTag.class, "tag.json") + "]"));

        final List<GitLabTag> items = call(api -> api.list("group/sub/project").all());

        assertThat(items).containsExactly(TagsCatalogFixtures.tag(), TagsCatalogFixtures.tag());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/tags", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/tags",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabTag.class, "tag.json")));

        final GitLabTag result =
                call(api -> api.create("group/sub/project", TagsCatalogFixtures.projectTagsCreatePayload()));

        assertThat(result).isEqualTo(TagsCatalogFixtures.tag());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/tags");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/tags",
                GitLabApiStubSupport.json(TagsCatalogFixtures.projectTagsCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/tags", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/tags", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectTagsApi, Object> request =
                api -> api.create("group/sub/project", TagsCatalogFixtures.projectTagsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository/tags");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/tags/tag_name",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabTag.class, "tag.json")));

        final Optional<GitLabTag> result = call(api -> api.get("group/sub/project", "tag_name"));

        assertThat(result).contains(TagsCatalogFixtures.tag());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/tags/tag_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/tags/tag_name");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/tags/tag_name",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabTag> result = call(api -> api.get("group/sub/project", "tag_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/tags/tag_name");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/tags/tag_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", "tag_name"));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/repository/tags/tag_name");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/repository/tags/tag_name");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/tags/tag_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectTagsApi> request = api -> api.delete("group/sub/project", "tag_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/repository/tags/tag_name");
    }

    @Test
    void getSignature_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/tags/tag_name/signature",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabTagSignature.class, "tag-signature.json")));

        final Optional<GitLabTagSignature> result = call(api -> api.getSignature("group/sub/project", "tag_name"));

        assertThat(result).contains(TagsCatalogFixtures.tagSignature());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/tags/tag_name/signature");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/tags/tag_name/signature");
    }

    @Test
    void getSignature_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository/tags/tag_name/signature",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabTagSignature> result = call(api -> api.getSignature("group/sub/project", "tag_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository/tags/tag_name/signature");
    }
}
