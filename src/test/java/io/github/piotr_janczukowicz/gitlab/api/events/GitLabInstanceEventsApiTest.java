package io.github.piotr_janczukowicz.gitlab.api.events;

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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabInstanceEventsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabInstanceEventsApi api() {
        return new GitLabInstanceEventsApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabInstanceEventsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listEvents_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabEvent.class, "event.json") + "]"));

        final GitLabPage<GitLabEvent> page = api().listEvents();
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EventsCatalogFixtures.event());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/events");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listEvents_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabEvent.class, "event.json") + "]"));

        final GitLabPage<GitLabEvent> page = api().listEvents(EventsCatalogFixtures.instanceEventsListEventsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EventsCatalogFixtures.event());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/events");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("scope", "scope");
        });
    }

    @Test
    void listEvents_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabEvent.class, "event.json") + "]"));

        final GitLabPage<GitLabEvent> page = api().listEvents(GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EventsCatalogFixtures.event());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/events");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listEvents_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabEvent.class, "event.json") + "]"));

        final GitLabPage<GitLabEvent> page =
                api().listEvents(EventsCatalogFixtures.instanceEventsListEventsFilter(), GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EventsCatalogFixtures.event());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/events");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("scope", "scope");
        });
    }

    @Test
    void listEvents_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabInstanceEventsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listEvents((GitLabInstanceEventsListEventsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEvents_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabInstanceEventsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listEvents((GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEvents_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabInstanceEventsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listEvents(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listUsersEvents_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabEvent.class, "event.json") + "]"));

        final GitLabPage<GitLabEvent> page = api().listUsersEvents("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EventsCatalogFixtures.event());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/users/group%2Fsub%2Fproject/events");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listUsersEvents_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabEvent.class, "event.json") + "]"));

        final GitLabPage<GitLabEvent> page =
                api().listUsersEvents("group/sub/project", EventsCatalogFixtures.instanceEventsListUsersEventsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EventsCatalogFixtures.event());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/users/group%2Fsub%2Fproject/events");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("action", "action");
        });
    }

    @Test
    void listUsersEvents_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabEvent.class, "event.json") + "]"));

        final GitLabPage<GitLabEvent> page = api().listUsersEvents("group/sub/project", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EventsCatalogFixtures.event());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/users/group%2Fsub%2Fproject/events");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listUsersEvents_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabEvent.class, "event.json") + "]"));

        final GitLabPage<GitLabEvent> page = api().listUsersEvents(
                        "group/sub/project",
                        EventsCatalogFixtures.instanceEventsListUsersEventsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EventsCatalogFixtures.event());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/users/group%2Fsub%2Fproject/events");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("action", "action");
        });
    }

    @Test
    void listUsersEvents_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabInstanceEventsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listUsersEvents("group/sub/project", (GitLabInstanceEventsListUsersEventsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listUsersEvents_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabInstanceEventsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listUsersEvents("group/sub/project", (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listUsersEvents_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabInstanceEventsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listUsersEvents("group/sub/project", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listUsersEvents_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabInstanceEventsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listUsersEvents(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
