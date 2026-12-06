package io.github.piotr_janczukowicz.gitlab.api.resourcestateevents;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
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
class GitLabProjectResourceStateEventsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectResourceStateEventsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectResourceStateEventsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listIssuesResourceStateEvents_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/resource_state_events",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabResourceStateEvent.class, "resource-state-event.json")
                                        + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/resource_state_events?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabResourceStateEvent.class, "resource-state-event.json") + "]"));

        final List<GitLabResourceStateEvent> items =
                call(api -> api.listIssuesResourceStateEvents("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(
                        ResourceStateEventsCatalogFixtures.resourceStateEvent(),
                        ResourceStateEventsCatalogFixtures.resourceStateEvent());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/resource_state_events", 2);
    }

    @Test
    void getIssuesResourceStateEvents_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/resource_state_events/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabResourceStateEvent.class, "resource-state-event.json")));

        final Optional<GitLabResourceStateEvent> result =
                call(api -> api.getIssuesResourceStateEvents("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(ResourceStateEventsCatalogFixtures.resourceStateEvent());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/resource_state_events/3000000000");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/resource_state_events/3000000000");
    }

    @Test
    void getIssuesResourceStateEvents_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/resource_state_events/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabResourceStateEvent> result =
                call(api -> api.getIssuesResourceStateEvents("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/3000000000/resource_state_events/3000000000");
    }

    @Test
    void listRequestsResourceStateEvents_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/resource_state_events",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabResourceStateEvent.class, "resource-state-event.json")
                                        + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/resource_state_events?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabResourceStateEvent.class, "resource-state-event.json") + "]"));

        final List<GitLabResourceStateEvent> items =
                call(api -> api.listRequestsResourceStateEvents("group/sub/project", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(
                        ResourceStateEventsCatalogFixtures.resourceStateEvent(),
                        ResourceStateEventsCatalogFixtures.resourceStateEvent());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/resource_state_events", 2);
    }

    @Test
    void getRequestsResourceStateEvents_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/resource_state_events/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabResourceStateEvent.class, "resource-state-event.json")));

        final Optional<GitLabResourceStateEvent> result =
                call(api -> api.getRequestsResourceStateEvents("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(ResourceStateEventsCatalogFixtures.resourceStateEvent());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/resource_state_events/3000000000");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/resource_state_events/3000000000");
    }

    @Test
    void getRequestsResourceStateEvents_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/resource_state_events/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabResourceStateEvent> result =
                call(api -> api.getRequestsResourceStateEvents("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/3000000000/resource_state_events/3000000000");
    }
}
