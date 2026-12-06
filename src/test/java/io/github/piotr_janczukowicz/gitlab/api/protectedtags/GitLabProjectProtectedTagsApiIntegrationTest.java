package io.github.piotr_janczukowicz.gitlab.api.protectedtags;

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
class GitLabProjectProtectedTagsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectProtectedTagsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectProtectedTagsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectProtectedTagsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectProtectedTagsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/protected_tags",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabProtectedTag.class, "protected-tag.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/protected_tags?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabProtectedTag.class, "protected-tag.json") + "]"));

        final List<GitLabProtectedTag> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        ProtectedTagsCatalogFixtures.protectedTag(), ProtectedTagsCatalogFixtures.protectedTag());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/protected_tags", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/protected_tags",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProtectedTag.class, "protected-tag.json")));

        final GitLabProtectedTag result = call(api ->
                api.create("group/sub/project", ProtectedTagsCatalogFixtures.projectProtectedTagsCreatePayload()));

        assertThat(result).isEqualTo(ProtectedTagsCatalogFixtures.protectedTag());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/protected_tags");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/protected_tags",
                GitLabApiStubSupport.json(ProtectedTagsCatalogFixtures.projectProtectedTagsCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/protected_tags", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/protected_tags", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectProtectedTagsApi, Object> request = api ->
                api.create("group/sub/project", ProtectedTagsCatalogFixtures.projectProtectedTagsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/protected_tags");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/protected_tags/name",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProtectedTag.class, "protected-tag.json")));

        final Optional<GitLabProtectedTag> result = call(api -> api.get("group/sub/project", "name"));

        assertThat(result).contains(ProtectedTagsCatalogFixtures.protectedTag());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/protected_tags/name");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/protected_tags/name");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/protected_tags/name", GitLabApiStubSupport.notFound());

        final Optional<GitLabProtectedTag> result = call(api -> api.get("group/sub/project", "name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/protected_tags/name");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/protected_tags/name", GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", "name"));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/protected_tags/name");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/protected_tags/name");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/protected_tags/name", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectProtectedTagsApi> request = api -> api.delete("group/sub/project", "name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/protected_tags/name");
    }
}
