package io.github.piotr_janczukowicz.gitlab.api.mergetrains;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.client.GitLabTier;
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
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabProjectMergeTrainsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabProjectMergeTrainsApi api() {
        return new GitLabProjectMergeTrainsApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectMergeTrainsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void list_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectMergeTrainsApi lowTier =
                new GitLabProjectMergeTrainsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.list("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void list_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectMergeTrainsApi lowTier =
                new GitLabProjectMergeTrainsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.list("group/sub/project"));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void list_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabMergeTrainsCar.class, "merge-trains-car.json") + "]"));

        final GitLabPage<GitLabMergeTrainsCar> page = api().list("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(MergeTrainsCatalogFixtures.mergeTrainsCar());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/merge_trains");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabMergeTrainsCar.class, "merge-trains-car.json") + "]"));

        final GitLabPage<GitLabMergeTrainsCar> page =
                api().list("group/sub/project", MergeTrainsCatalogFixtures.projectMergeTrainsListFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(MergeTrainsCatalogFixtures.mergeTrainsCar());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/merge_trains");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("scope", "active");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabMergeTrainsCar.class, "merge-trains-car.json") + "]"));

        final GitLabPage<GitLabMergeTrainsCar> page = api().list("group/sub/project", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(MergeTrainsCatalogFixtures.mergeTrainsCar());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/merge_trains");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabMergeTrainsCar.class, "merge-trains-car.json") + "]"));

        final GitLabPage<GitLabMergeTrainsCar> page = api().list(
                        "group/sub/project",
                        MergeTrainsCatalogFixtures.projectMergeTrainsListFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(MergeTrainsCatalogFixtures.mergeTrainsCar());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/merge_trains");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("scope", "active");
        });
    }

    @Test
    void list_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectMergeTrainsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.list("group/sub/project", (GitLabProjectMergeTrainsListFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectMergeTrainsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list("group/sub/project", (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectMergeTrainsApi api = api();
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
        final GitLabProjectMergeTrainsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listByTargetBranch_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectMergeTrainsApi lowTier =
                new GitLabProjectMergeTrainsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.listByTargetBranch("group/sub/project", "target_branch"));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void listByTargetBranch_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectMergeTrainsApi lowTier =
                new GitLabProjectMergeTrainsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.listByTargetBranch("group/sub/project", "target_branch"));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listByTargetBranch_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabMergeTrainsCar.class, "merge-trains-car.json") + "]"));

        final GitLabPage<GitLabMergeTrainsCar> page = api().listByTargetBranch("group/sub/project", "target_branch");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(MergeTrainsCatalogFixtures.mergeTrainsCar());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/merge_trains/target_branch");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listByTargetBranch_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabMergeTrainsCar.class, "merge-trains-car.json") + "]"));

        final GitLabPage<GitLabMergeTrainsCar> page = api().listByTargetBranch(
                        "group/sub/project",
                        "target_branch",
                        MergeTrainsCatalogFixtures.projectMergeTrainsListByTargetBranchFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(MergeTrainsCatalogFixtures.mergeTrainsCar());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/merge_trains/target_branch");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("scope", "active");
        });
    }

    @Test
    void listByTargetBranch_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabMergeTrainsCar.class, "merge-trains-car.json") + "]"));

        final GitLabPage<GitLabMergeTrainsCar> page =
                api().listByTargetBranch("group/sub/project", "target_branch", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(MergeTrainsCatalogFixtures.mergeTrainsCar());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/merge_trains/target_branch");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listByTargetBranch_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabMergeTrainsCar.class, "merge-trains-car.json") + "]"));

        final GitLabPage<GitLabMergeTrainsCar> page = api().listByTargetBranch(
                        "group/sub/project",
                        "target_branch",
                        MergeTrainsCatalogFixtures.projectMergeTrainsListByTargetBranchFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(MergeTrainsCatalogFixtures.mergeTrainsCar());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/merge_trains/target_branch");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("scope", "active");
        });
    }

    @Test
    void listByTargetBranch_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectMergeTrainsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listByTargetBranch(
                "group/sub/project", "target_branch", (GitLabProjectMergeTrainsListByTargetBranchFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listByTargetBranch_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectMergeTrainsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listByTargetBranch("group/sub/project", "target_branch", (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listByTargetBranch_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectMergeTrainsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown =
                catchThrowable(() -> api.listByTargetBranch("group/sub/project", "target_branch", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listByTargetBranch_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectMergeTrainsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listByTargetBranch(value, "target_branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getMergeRequest_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectMergeTrainsApi lowTier =
                new GitLabProjectMergeTrainsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.getMergeRequest("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void getMergeRequest_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectMergeTrainsApi lowTier =
                new GitLabProjectMergeTrainsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.getMergeRequest("group/sub/project", 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getMergeRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabMergeTrainsCar.class, "merge-trains-car.json")));

        final Optional<GitLabMergeTrainsCar> result = api().getMergeRequest("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(MergeTrainsCatalogFixtures.mergeTrainsCar());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/merge_trains/merge_requests/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getMergeRequest_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabMergeTrainsCar> result = api().getMergeRequest("group/sub/project", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getMergeRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectMergeTrainsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getMergeRequest(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createMergeRequest_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectMergeTrainsApi lowTier =
                new GitLabProjectMergeTrainsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createMergeRequest(
                "group/sub/project",
                3_000_000_000L,
                MergeTrainsCatalogFixtures.projectMergeTrainsCreateMergeRequestPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createMergeRequest_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectMergeTrainsApi lowTier =
                new GitLabProjectMergeTrainsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createMergeRequest(
                "group/sub/project",
                3_000_000_000L,
                MergeTrainsCatalogFixtures.projectMergeTrainsCreateMergeRequestPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createMergeRequest_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabMergeTrainsCar.class, "merge-trains-car.json") + "]"));

        final List<GitLabMergeTrainsCar> result = api().createMergeRequest(
                        "group/sub/project",
                        3_000_000_000L,
                        MergeTrainsCatalogFixtures.projectMergeTrainsCreateMergeRequestPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(MergeTrainsCatalogFixtures.mergeTrainsCar());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/merge_trains/merge_requests/3000000000");
        });
    }

    @Test
    void createMergeRequest_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectMergeTrainsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createMergeRequest("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createMergeRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectMergeTrainsApi api = api();
        final GitLabProjectMergeTrainsCreateMergeRequestPayload payload =
                MergeTrainsCatalogFixtures.projectMergeTrainsCreateMergeRequestPayload();

        final Throwable thrown = catchThrowable(() -> api.createMergeRequest(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createMergeRequestWithoutBody_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectMergeTrainsApi lowTier =
                new GitLabProjectMergeTrainsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createMergeRequest("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createMergeRequestWithoutBody_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectMergeTrainsApi lowTier =
                new GitLabProjectMergeTrainsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createMergeRequest("group/sub/project", 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createMergeRequestWithoutBody_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabMergeTrainsCar.class, "merge-trains-car.json") + "]"));

        final List<GitLabMergeTrainsCar> result = api().createMergeRequest("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(MergeTrainsCatalogFixtures.mergeTrainsCar());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/merge_trains/merge_requests/3000000000");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createMergeRequestWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectMergeTrainsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createMergeRequest(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
