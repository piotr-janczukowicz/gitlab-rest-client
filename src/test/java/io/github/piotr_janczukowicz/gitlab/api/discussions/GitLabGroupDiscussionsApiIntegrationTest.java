package io.github.piotr_janczukowicz.gitlab.api.discussions;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDiscussion;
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
class GitLabGroupDiscussionsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabGroupDiscussionsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabGroupDiscussionsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabDiscussion.class, "discussion.json") + "]"));

        final List<GitLabDiscussion> items =
                call(api -> api.list("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.discussion(), CommonCatalogFixtures.discussion());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final GitLabDiscussion result = call(api -> api.create(
                "group/sub/project", 3_000_000_000L, DiscussionsCatalogFixtures.groupDiscussionsCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.discussion());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions",
                GitLabApiStubSupport.json(DiscussionsCatalogFixtures.groupDiscussionsCreatePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions",
                "Content-Type",
                "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupDiscussionsApi, Object> request = api -> api.create(
                "group/sub/project", 3_000_000_000L, DiscussionsCatalogFixtures.groupDiscussionsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final Optional<GitLabDiscussion> result =
                call(api -> api.get("group/sub/project", 3_000_000_000L, "discussion_id"));

        assertThat(result).contains(CommonCatalogFixtures.discussion());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabDiscussion> result =
                call(api -> api.get("group/sub/project", 3_000_000_000L, "discussion_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabDiscussion.class, "discussion.json")));

        final GitLabDiscussion result = call(api -> api.update(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                DiscussionsCatalogFixtures.groupDiscussionsUpdatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.discussion());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.json(DiscussionsCatalogFixtures.groupDiscussionsUpdatePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id",
                "Content-Type",
                "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupDiscussionsApi, Object> request = api -> api.update(
                "group/sub/project",
                3_000_000_000L,
                "discussion_id",
                DiscussionsCatalogFixtures.groupDiscussionsUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/discussions/discussion_id");
    }
}
