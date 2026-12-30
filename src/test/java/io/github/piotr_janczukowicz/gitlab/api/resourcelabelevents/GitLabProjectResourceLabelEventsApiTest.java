package io.github.piotr_janczukowicz.gitlab.api.resourcelabelevents;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabResourceLabelEvent;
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
class GitLabProjectResourceLabelEventsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabProjectResourceLabelEventsApi api() {
        return new GitLabProjectResourceLabelEventsApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectResourceLabelEventsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listIssuesResourceLabelEvents_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json") + "]"));

        final GitLabPage<GitLabResourceLabelEvent> page =
                api().listIssuesResourceLabelEvents("group/sub/project", "eventable_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.resourceLabelEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/issues/eventable_id/resource_label_events");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listIssuesResourceLabelEvents_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json") + "]"));

        final GitLabPage<GitLabResourceLabelEvent> page =
                api().listIssuesResourceLabelEvents("group/sub/project", "eventable_id", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.resourceLabelEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/issues/eventable_id/resource_label_events");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listIssuesResourceLabelEvents_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectResourceLabelEventsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listIssuesResourceLabelEvents("group/sub/project", "eventable_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listIssuesResourceLabelEvents_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectResourceLabelEventsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listIssuesResourceLabelEvents("group/sub/project", "eventable_id", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listIssuesResourceLabelEvents_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectResourceLabelEventsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listIssuesResourceLabelEvents(value, "eventable_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getIssuesResourceLabelEvents_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json")));

        final Optional<GitLabResourceLabelEvent> result =
                api().getIssuesResourceLabelEvents("group/sub/project", "eventable_id", "event_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.resourceLabelEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/issues/eventable_id/resource_label_events/event_id");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getIssuesResourceLabelEvents_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabResourceLabelEvent> result =
                api().getIssuesResourceLabelEvents("group/sub/project", "eventable_id", "event_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getIssuesResourceLabelEvents_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectResourceLabelEventsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getIssuesResourceLabelEvents(value, "eventable_id", "event_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRequestsResourceLabelEvents_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json") + "]"));

        final GitLabPage<GitLabResourceLabelEvent> page =
                api().listRequestsResourceLabelEvents("group/sub/project", "eventable_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.resourceLabelEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/eventable_id/resource_label_events");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listRequestsResourceLabelEvents_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json") + "]"));

        final GitLabPage<GitLabResourceLabelEvent> page = api().listRequestsResourceLabelEvents(
                        "group/sub/project", "eventable_id", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.resourceLabelEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/eventable_id/resource_label_events");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listRequestsResourceLabelEvents_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectResourceLabelEventsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRequestsResourceLabelEvents("group/sub/project", "eventable_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRequestsResourceLabelEvents_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectResourceLabelEventsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listRequestsResourceLabelEvents("group/sub/project", "eventable_id", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRequestsResourceLabelEvents_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectResourceLabelEventsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRequestsResourceLabelEvents(value, "eventable_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRequestsResourceLabelEvents_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabResourceLabelEvent.class, "resource-label-event.json")));

        final Optional<GitLabResourceLabelEvent> result =
                api().getRequestsResourceLabelEvents("group/sub/project", "eventable_id", "event_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.resourceLabelEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/merge_requests/eventable_id/resource_label_events/event_id");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRequestsResourceLabelEvents_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabResourceLabelEvent> result =
                api().getRequestsResourceLabelEvents("group/sub/project", "eventable_id", "event_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRequestsResourceLabelEvents_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectResourceLabelEventsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getRequestsResourceLabelEvents(value, "eventable_id", "event_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
