package io.github.piotr_janczukowicz.gitlab.api.resourcelabelevents;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabResourceLabelEvent;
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
class GitLabProjectResourceLabelEventsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectResourceLabelEventsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectResourceLabelEventsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listIssuesResourceLabelEvents_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/eventable_id/resource_label_events",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json")
                                        + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/issues/eventable_id/resource_label_events?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json") + "]"));

        final List<GitLabResourceLabelEvent> items =
                call(api -> api.listIssuesResourceLabelEvents("group/sub/project", "eventable_id")
                        .all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.resourceLabelEvent(), CommonCatalogFixtures.resourceLabelEvent());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/eventable_id/resource_label_events", 2);
    }

    @Test
    void getIssuesResourceLabelEvents_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/eventable_id/resource_label_events/event_id",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json")));

        final Optional<GitLabResourceLabelEvent> result =
                call(api -> api.getIssuesResourceLabelEvents("group/sub/project", "eventable_id", "event_id"));

        assertThat(result).contains(CommonCatalogFixtures.resourceLabelEvent());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/eventable_id/resource_label_events/event_id");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/eventable_id/resource_label_events/event_id");
    }

    @Test
    void getIssuesResourceLabelEvents_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/issues/eventable_id/resource_label_events/event_id",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabResourceLabelEvent> result =
                call(api -> api.getIssuesResourceLabelEvents("group/sub/project", "eventable_id", "event_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/issues/eventable_id/resource_label_events/event_id");
    }

    @Test
    void listRequestsResourceLabelEvents_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/eventable_id/resource_label_events",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json")
                                        + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/eventable_id/resource_label_events?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json") + "]"));

        final List<GitLabResourceLabelEvent> items =
                call(api -> api.listRequestsResourceLabelEvents("group/sub/project", "eventable_id")
                        .all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.resourceLabelEvent(), CommonCatalogFixtures.resourceLabelEvent());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/eventable_id/resource_label_events", 2);
    }

    @Test
    void getRequestsResourceLabelEvents_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/eventable_id/resource_label_events/event_id",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json")));

        final Optional<GitLabResourceLabelEvent> result =
                call(api -> api.getRequestsResourceLabelEvents("group/sub/project", "eventable_id", "event_id"));

        assertThat(result).contains(CommonCatalogFixtures.resourceLabelEvent());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/eventable_id/resource_label_events/event_id");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/eventable_id/resource_label_events/event_id");
    }

    @Test
    void getRequestsResourceLabelEvents_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/eventable_id/resource_label_events/event_id",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabResourceLabelEvent> result =
                call(api -> api.getRequestsResourceLabelEvents("group/sub/project", "eventable_id", "event_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/merge_requests/eventable_id/resource_label_events/event_id");
    }
}
