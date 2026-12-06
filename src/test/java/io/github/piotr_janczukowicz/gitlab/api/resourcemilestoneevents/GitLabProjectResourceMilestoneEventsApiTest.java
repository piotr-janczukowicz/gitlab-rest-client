package io.github.piotr_janczukowicz.gitlab.api.resourcemilestoneevents;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.pagination.GitLabKeysetRequest;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPage;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageNumberRequest;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageRequest;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabProjectResourceMilestoneEventsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabProjectResourceMilestoneEventsApi api() {
        return new GitLabProjectResourceMilestoneEventsApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectResourceMilestoneEventsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listIssuesResourceMilestoneEvents_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabResourceMilestoneEvent.class, "resource-milestone-event.json")
                                + "]"));

        final GitLabPage<GitLabResourceMilestoneEvent> page =
                api().listIssuesResourceMilestoneEvents("group/sub/project", "eventable_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(ResourceMilestoneEventsCatalogFixtures.resourceMilestoneEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/issues/eventable_id/resource_milestone_events");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listIssuesResourceMilestoneEvents_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabResourceMilestoneEvent.class, "resource-milestone-event.json")
                                + "]"));

        final GitLabPage<GitLabResourceMilestoneEvent> page = api().listIssuesResourceMilestoneEvents(
                        "group/sub/project", "eventable_id", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(ResourceMilestoneEventsCatalogFixtures.resourceMilestoneEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/issues/eventable_id/resource_milestone_events");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listIssuesResourceMilestoneEvents_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectResourceMilestoneEventsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listIssuesResourceMilestoneEvents("group/sub/project", "eventable_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listIssuesResourceMilestoneEvents_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectResourceMilestoneEventsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(
                () -> api.listIssuesResourceMilestoneEvents("group/sub/project", "eventable_id", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listIssuesResourceMilestoneEvents_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectResourceMilestoneEventsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listIssuesResourceMilestoneEvents(value, "eventable_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getIssuesResourceMilestoneEvents_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabResourceMilestoneEvent.class, "resource-milestone-event.json")));

        final Optional<GitLabResourceMilestoneEvent> result =
                api().getIssuesResourceMilestoneEvents("group/sub/project", "eventable_id", "event_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ResourceMilestoneEventsCatalogFixtures.resourceMilestoneEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/issues/eventable_id/resource_milestone_events/event_id");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getIssuesResourceMilestoneEvents_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabResourceMilestoneEvent> result =
                api().getIssuesResourceMilestoneEvents("group/sub/project", "eventable_id", "event_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getIssuesResourceMilestoneEvents_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectResourceMilestoneEventsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getIssuesResourceMilestoneEvents(value, "eventable_id", "event_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRequestsResourceMilestoneEvents_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabResourceMilestoneEvent.class, "resource-milestone-event.json")
                                + "]"));

        final GitLabPage<GitLabResourceMilestoneEvent> page =
                api().listRequestsResourceMilestoneEvents("group/sub/project", "eventable_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(ResourceMilestoneEventsCatalogFixtures.resourceMilestoneEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/eventable_id/resource_milestone_events");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listRequestsResourceMilestoneEvents_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabResourceMilestoneEvent.class, "resource-milestone-event.json")
                                + "]"));

        final GitLabPage<GitLabResourceMilestoneEvent> page = api().listRequestsResourceMilestoneEvents(
                        "group/sub/project", "eventable_id", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(ResourceMilestoneEventsCatalogFixtures.resourceMilestoneEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/eventable_id/resource_milestone_events");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listRequestsResourceMilestoneEvents_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectResourceMilestoneEventsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listRequestsResourceMilestoneEvents("group/sub/project", "eventable_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRequestsResourceMilestoneEvents_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectResourceMilestoneEventsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(
                () -> api.listRequestsResourceMilestoneEvents("group/sub/project", "eventable_id", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRequestsResourceMilestoneEvents_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectResourceMilestoneEventsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRequestsResourceMilestoneEvents(value, "eventable_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRequestsResourceMilestoneEvents_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabResourceMilestoneEvent.class, "resource-milestone-event.json")));

        final Optional<GitLabResourceMilestoneEvent> result =
                api().getRequestsResourceMilestoneEvents("group/sub/project", "eventable_id", "event_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ResourceMilestoneEventsCatalogFixtures.resourceMilestoneEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/eventable_id/resource_milestone_events/event_id");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRequestsResourceMilestoneEvents_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabResourceMilestoneEvent> result =
                api().getRequestsResourceMilestoneEvents("group/sub/project", "eventable_id", "event_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRequestsResourceMilestoneEvents_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectResourceMilestoneEventsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getRequestsResourceMilestoneEvents(value, "eventable_id", "event_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
