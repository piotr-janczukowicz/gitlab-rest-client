package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabWebHookLog;
import io.github.piotr_janczukowicz.gitlab.client.GitLabTier;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabTierException;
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
class GitLabGroupWebhooksApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabGroupWebhooksApi api() {
        return new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabGroupWebhooksApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void list_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.list("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void list_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.list("group/sub/project"));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void list_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabGroupHook.class, "group-hook.json") + "]"));

        final GitLabPage<GitLabGroupHook> page = api().list("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(GroupWebhooksCatalogFixtures.groupHook());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/hooks");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabGroupHook.class, "group-hook.json") + "]"));

        final GitLabPage<GitLabGroupHook> page = api().list("group/sub/project", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(GroupWebhooksCatalogFixtures.groupHook());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/hooks");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void list_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabGroupWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabGroupWebhooksApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.list("group/sub/project", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void list_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void create_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(
                () -> lowTier.create("group/sub/project", GroupWebhooksCatalogFixtures.groupWebhooksCreatePayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void create_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(
                () -> lowTier.create("group/sub/project", GroupWebhooksCatalogFixtures.groupWebhooksCreatePayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabGroupHook.class, "group-hook.json")));

        final GitLabGroupHook result =
                api().create("group/sub/project", GroupWebhooksCatalogFixtures.groupWebhooksCreatePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(GroupWebhooksCatalogFixtures.groupHook());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/groups/group%2Fsub%2Fproject/hooks");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void create_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().create("group/sub/project", GroupWebhooksCatalogFixtures.groupWebhooksCreatePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void create_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.create("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void create_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupWebhooksApi api = api();
        final GitLabGroupWebhooksCreatePayload payload = GroupWebhooksCatalogFixtures.groupWebhooksCreatePayload();

        final Throwable thrown = catchThrowable(() -> api.create(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void get_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.get("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void get_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.get("group/sub/project", 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabGroupHook.class, "group-hook.json")));

        final Optional<GitLabGroupHook> result = api().get("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(GroupWebhooksCatalogFixtures.groupHook());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/hooks/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void get_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabGroupHook> result = api().get("group/sub/project", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void get_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.get(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void update_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.update(
                "group/sub/project", 3_000_000_000L, GroupWebhooksCatalogFixtures.groupWebhooksUpdatePayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void update_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.update(
                "group/sub/project", 3_000_000_000L, GroupWebhooksCatalogFixtures.groupWebhooksUpdatePayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabGroupHook.class, "group-hook.json")));

        final GitLabGroupHook result = api().update(
                        "group/sub/project", 3_000_000_000L, GroupWebhooksCatalogFixtures.groupWebhooksUpdatePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(GroupWebhooksCatalogFixtures.groupHook());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/hooks/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void update_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().update(
                        "group/sub/project",
                        3_000_000_000L,
                        GroupWebhooksCatalogFixtures.groupWebhooksUpdatePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void update_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.update("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void update_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupWebhooksApi api = api();
        final GitLabGroupWebhooksUpdatePayload payload = GroupWebhooksCatalogFixtures.groupWebhooksUpdatePayload();

        final Throwable thrown = catchThrowable(() -> api.update(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWithoutBody_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.update("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void updateWithoutBody_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.update("group/sub/project", 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabGroupHook.class, "group-hook.json")));

        final GitLabGroupHook result = api().update("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(GroupWebhooksCatalogFixtures.groupHook());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/hooks/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().update("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.update(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void delete_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.delete("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void delete_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.delete("group/sub/project", 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().delete("group/sub/project", 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/groups/group%2Fsub%2Fproject/hooks/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void delete_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().delete("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void delete_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.delete(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEvents_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.listEvents("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void listEvents_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.listEvents("group/sub/project", 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listEvents_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabWebHookLog.class, "web-hook-log.json") + "]"));

        final GitLabPage<GitLabWebHookLog> page = api().listEvents("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.webHookLog());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/hooks/3000000000/events");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listEvents_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabWebHookLog.class, "web-hook-log.json") + "]"));

        final GitLabPage<GitLabWebHookLog> page = api().listEvents(
                        "group/sub/project",
                        3_000_000_000L,
                        GroupWebhooksCatalogFixtures.groupWebhooksListEventsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.webHookLog());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/hooks/3000000000/events");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("status", "100");
        });
    }

    @Test
    void listEvents_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabWebHookLog.class, "web-hook-log.json") + "]"));

        final GitLabPage<GitLabWebHookLog> page =
                api().listEvents("group/sub/project", 3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.webHookLog());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/hooks/3000000000/events");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listEvents_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabWebHookLog.class, "web-hook-log.json") + "]"));

        final GitLabPage<GitLabWebHookLog> page = api().listEvents(
                        "group/sub/project",
                        3_000_000_000L,
                        GroupWebhooksCatalogFixtures.groupWebhooksListEventsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.webHookLog());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/hooks/3000000000/events");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("status", "100");
        });
    }

    @Test
    void listEvents_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabGroupWebhooksApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listEvents("group/sub/project", 3_000_000_000L, (GitLabGroupWebhooksListEventsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEvents_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabGroupWebhooksApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listEvents("group/sub/project", 3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEvents_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabGroupWebhooksApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listEvents("group/sub/project", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listEvents_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listEvents(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateUrlVariable_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.updateUrlVariable(
                "group/sub/project",
                3_000_000_000L,
                "key",
                GroupWebhooksCatalogFixtures.groupWebhooksUpdateUrlVariablePayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void updateUrlVariable_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.updateUrlVariable(
                "group/sub/project",
                3_000_000_000L,
                "key",
                GroupWebhooksCatalogFixtures.groupWebhooksUpdateUrlVariablePayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateUrlVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updateUrlVariable(
                        "group/sub/project",
                        3_000_000_000L,
                        "key",
                        GroupWebhooksCatalogFixtures.groupWebhooksUpdateUrlVariablePayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/hooks/3000000000/url_variables/key");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"value\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateUrlVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateUrlVariable(
                        "group/sub/project",
                        3_000_000_000L,
                        "key",
                        GroupWebhooksCatalogFixtures.groupWebhooksUpdateUrlVariablePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateUrlVariable_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupWebhooksApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateUrlVariable("group/sub/project", 3_000_000_000L, "key", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateUrlVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupWebhooksApi api = api();
        final GitLabGroupWebhooksUpdateUrlVariablePayload payload =
                GroupWebhooksCatalogFixtures.groupWebhooksUpdateUrlVariablePayload();

        final Throwable thrown = catchThrowable(() -> api.updateUrlVariable(value, 3_000_000_000L, "key", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteUrlVariable_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.deleteUrlVariable("group/sub/project", 3_000_000_000L, "key"));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void deleteUrlVariable_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.deleteUrlVariable("group/sub/project", 3_000_000_000L, "key"));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteUrlVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteUrlVariable("group/sub/project", 3_000_000_000L, "key");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/groups/group%2Fsub%2Fproject/hooks/3000000000/url_variables/key");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteUrlVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteUrlVariable("group/sub/project", 3_000_000_000L, "key"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteUrlVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteUrlVariable(value, 3_000_000_000L, "key"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateCustomHeader_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.updateCustomHeader(
                "group/sub/project",
                3_000_000_000L,
                "key",
                GroupWebhooksCatalogFixtures.groupWebhooksUpdateCustomHeaderPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void updateCustomHeader_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.updateCustomHeader(
                "group/sub/project",
                3_000_000_000L,
                "key",
                GroupWebhooksCatalogFixtures.groupWebhooksUpdateCustomHeaderPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateCustomHeader_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updateCustomHeader(
                        "group/sub/project",
                        3_000_000_000L,
                        "key",
                        GroupWebhooksCatalogFixtures.groupWebhooksUpdateCustomHeaderPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/groups/group%2Fsub%2Fproject/hooks/3000000000/custom_headers/key");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"value\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateCustomHeader_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateCustomHeader(
                        "group/sub/project",
                        3_000_000_000L,
                        "key",
                        GroupWebhooksCatalogFixtures.groupWebhooksUpdateCustomHeaderPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateCustomHeader_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupWebhooksApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateCustomHeader("group/sub/project", 3_000_000_000L, "key", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateCustomHeader_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupWebhooksApi api = api();
        final GitLabGroupWebhooksUpdateCustomHeaderPayload payload =
                GroupWebhooksCatalogFixtures.groupWebhooksUpdateCustomHeaderPayload();

        final Throwable thrown = catchThrowable(() -> api.updateCustomHeader(value, 3_000_000_000L, "key", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteCustomHeader_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.deleteCustomHeader("group/sub/project", 3_000_000_000L, "key"));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void deleteCustomHeader_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.deleteCustomHeader("group/sub/project", 3_000_000_000L, "key"));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteCustomHeader_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteCustomHeader("group/sub/project", 3_000_000_000L, "key");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/groups/group%2Fsub%2Fproject/hooks/3000000000/custom_headers/key");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteCustomHeader_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteCustomHeader("group/sub/project", 3_000_000_000L, "key"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteCustomHeader_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteCustomHeader(value, 3_000_000_000L, "key"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createTest_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createTest(
                "group/sub/project", 3_000_000_000L, GitLabGroupWebhooksCreateTestTrigger.CONFIDENTIAL_ISSUES_EVENTS));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createTest_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createTest(
                "group/sub/project", 3_000_000_000L, GitLabGroupWebhooksCreateTestTrigger.CONFIDENTIAL_ISSUES_EVENTS));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createTest_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createTest(
                        "group/sub/project",
                        3_000_000_000L,
                        GitLabGroupWebhooksCreateTestTrigger.CONFIDENTIAL_ISSUES_EVENTS);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/groups/group%2Fsub%2Fproject/hooks/3000000000/test/confidential_issues_events");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createTest_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createTest(
                        "group/sub/project",
                        3_000_000_000L,
                        GitLabGroupWebhooksCreateTestTrigger.CONFIDENTIAL_ISSUES_EVENTS));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createTest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.createTest(value, 3_000_000_000L, GitLabGroupWebhooksCreateTestTrigger.CONFIDENTIAL_ISSUES_EVENTS));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void resendEvent_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.resendEvent("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void resendEvent_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGroupWebhooksApi lowTier =
                new GitLabGroupWebhooksApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.resendEvent("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void resendEvent_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().resendEvent("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/groups/group%2Fsub%2Fproject/hooks/3000000000/events/3000000000/resend");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void resendEvent_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().resendEvent("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void resendEvent_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.resendEvent(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
