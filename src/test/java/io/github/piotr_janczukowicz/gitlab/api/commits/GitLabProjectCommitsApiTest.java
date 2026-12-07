package io.github.piotr_janczukowicz.gitlab.api.commits;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCommit;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCommitDetail;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDiff;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestBasic;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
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
class GitLabProjectCommitsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabProjectCommitsApi api() {
        return new GitLabProjectCommitsApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectCommitsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listStatuses_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabCommitStatus.class, "commit-status.json") + "]"));

        final GitLabPage<GitLabCommitStatus> page = api().listStatuses("group/sub/project", "sha");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommitsCatalogFixtures.commitStatus());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/statuses");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listStatuses_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabCommitStatus.class, "commit-status.json") + "]"));

        final GitLabPage<GitLabCommitStatus> page = api().listStatuses(
                        "group/sub/project", "sha", CommitsCatalogFixtures.projectCommitsListStatusesFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommitsCatalogFixtures.commitStatus());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/statuses");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("ref", "ref");
        });
    }

    @Test
    void listStatuses_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabCommitStatus.class, "commit-status.json") + "]"));

        final GitLabPage<GitLabCommitStatus> page =
                api().listStatuses("group/sub/project", "sha", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommitsCatalogFixtures.commitStatus());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/statuses");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listStatuses_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabCommitStatus.class, "commit-status.json") + "]"));

        final GitLabPage<GitLabCommitStatus> page = api().listStatuses(
                        "group/sub/project",
                        "sha",
                        CommitsCatalogFixtures.projectCommitsListStatusesFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommitsCatalogFixtures.commitStatus());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/statuses");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("ref", "ref");
        });
    }

    @Test
    void listStatuses_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listStatuses("group/sub/project", "sha", (GitLabProjectCommitsListStatusesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listStatuses_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listStatuses("group/sub/project", "sha", (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listStatuses_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectCommitsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listStatuses("group/sub/project", "sha", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listStatuses_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listStatuses(value, "sha"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabCommitStatus.class, "commit-status.json")));

        final GitLabCommitStatus result =
                api().create("group/sub/project", "sha", CommitsCatalogFixtures.projectCommitsCreatePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommitsCatalogFixtures.commitStatus());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/statuses/sha");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"state\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void create_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().create("group/sub/project", "sha", CommitsCatalogFixtures.projectCommitsCreatePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void create_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.create("group/sub/project", "sha", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void create_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectCommitsApi api = api();
        final GitLabProjectCommitsCreatePayload payload = CommitsCatalogFixtures.projectCommitsCreatePayload();

        final Throwable thrown = catchThrowable(() -> api.create(value, "sha", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabCommit.class, "commit.json") + "]"));

        final GitLabPage<GitLabCommit> page = api().list("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.commit());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabCommit.class, "commit.json") + "]"));

        final GitLabPage<GitLabCommit> page =
                api().list("group/sub/project", CommitsCatalogFixtures.projectCommitsListFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.commit());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("ref_name", "ref_name");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabCommit.class, "commit.json") + "]"));

        final GitLabPage<GitLabCommit> page = api().list("group/sub/project", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.commit());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabCommit.class, "commit.json") + "]"));

        final GitLabPage<GitLabCommit> page = api().list(
                        "group/sub/project",
                        CommitsCatalogFixtures.projectCommitsListFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.commit());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("ref_name", "ref_name");
        });
    }

    @Test
    void list_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.list("group/sub/project", (GitLabProjectCommitsListFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list("group/sub/project", (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectCommitsApi api = api();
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
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createCommits_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabCommitDetail.class, "commit-detail.json")));

        final GitLabCommitDetail result =
                api().createCommits("group/sub/project", CommitsCatalogFixtures.projectCommitsCreateCommitsPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.commitDetail());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/repository/commits");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"branch\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createCommits_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().createCommits("group/sub/project", CommitsCatalogFixtures.projectCommitsCreateCommitsPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createCommits_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createCommits("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createCommits_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectCommitsApi api = api();
        final GitLabProjectCommitsCreateCommitsPayload payload =
                CommitsCatalogFixtures.projectCommitsCreateCommitsPayload();

        final Throwable thrown = catchThrowable(() -> api.createCommits(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabCommitDetail.class, "commit-detail.json")));

        final Optional<GitLabCommitDetail> result = api().get("group/sub/project", "sha");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.commitDetail());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void get_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabCommitDetail> result = api().get("group/sub/project", "sha");

        assertThat(result).isEmpty();
    }

    @Test
    void get_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabCommitDetail.class, "commit-detail.json")));

        api().get("group/sub/project", "sha", CommitsCatalogFixtures.projectCommitsGetFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("stats", "true");
    }

    @Test
    void get_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.get("group/sub/project", "sha", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void get_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.get(value, "sha"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDiff_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabDiff.class, "diff.json") + "]"));

        final GitLabPage<GitLabDiff> page = api().listDiff("group/sub/project", "sha");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.diff());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/diff");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listDiff_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabDiff.class, "diff.json") + "]"));

        final GitLabPage<GitLabDiff> page =
                api().listDiff("group/sub/project", "sha", CommitsCatalogFixtures.projectCommitsListDiffFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.diff());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/diff");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("unidiff", "true");
        });
    }

    @Test
    void listDiff_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabDiff.class, "diff.json") + "]"));

        final GitLabPage<GitLabDiff> page = api().listDiff("group/sub/project", "sha", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.diff());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/diff");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listDiff_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabDiff.class, "diff.json") + "]"));

        final GitLabPage<GitLabDiff> page = api().listDiff(
                        "group/sub/project",
                        "sha",
                        CommitsCatalogFixtures.projectCommitsListDiffFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.diff());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/diff");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("unidiff", "true");
        });
    }

    @Test
    void listDiff_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listDiff("group/sub/project", "sha", (GitLabProjectCommitsListDiffFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDiff_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listDiff("group/sub/project", "sha", (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDiff_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectCommitsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listDiff("group/sub/project", "sha", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listDiff_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listDiff(value, "sha"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listComments_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabCommitNote.class, "commit-note.json") + "]"));

        final GitLabPage<GitLabCommitNote> page = api().listComments("group/sub/project", "sha");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommitsCatalogFixtures.commitNote());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/comments");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listComments_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabCommitNote.class, "commit-note.json") + "]"));

        final GitLabPage<GitLabCommitNote> page =
                api().listComments("group/sub/project", "sha", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommitsCatalogFixtures.commitNote());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/comments");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listComments_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listComments("group/sub/project", "sha", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listComments_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectCommitsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listComments("group/sub/project", "sha", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listComments_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listComments(value, "sha"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabCommitNote.class, "commit-note.json")));

        final GitLabCommitNote result = api().createComment(
                        "group/sub/project", "sha", CommitsCatalogFixtures.projectCommitsCreateCommentPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommitsCatalogFixtures.commitNote());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/comments");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"note\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createComment(
                        "group/sub/project", "sha", CommitsCatalogFixtures.projectCommitsCreateCommentPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createComment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createComment("group/sub/project", "sha", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectCommitsApi api = api();
        final GitLabProjectCommitsCreateCommentPayload payload =
                CommitsCatalogFixtures.projectCommitsCreateCommentPayload();

        final Throwable thrown = catchThrowable(() -> api.createComment(value, "sha", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSequence_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabCommitSequence.class, "commit-sequence.json")));

        final Optional<GitLabCommitSequence> result = api().getSequence("group/sub/project", "sha");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommitsCatalogFixtures.commitSequence());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/sequence");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSequence_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabCommitSequence> result = api().getSequence("group/sub/project", "sha");

        assertThat(result).isEmpty();
    }

    @Test
    void getSequence_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabCommitSequence.class, "commit-sequence.json")));

        api().getSequence("group/sub/project", "sha", CommitsCatalogFixtures.projectCommitsGetSequenceFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("first_parent", "true");
    }

    @Test
    void getSequence_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSequence("group/sub/project", "sha", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSequence_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSequence(value, "sha"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void cherryPick_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabCommit.class, "commit.json")));

        final GitLabCommit result =
                api().cherryPick("group/sub/project", "sha", CommitsCatalogFixtures.projectCommitsCherryPickPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.commit());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/cherry_pick");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"branch\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void cherryPick_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().cherryPick("group/sub/project", "sha", CommitsCatalogFixtures.projectCommitsCherryPickPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void cherryPick_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.cherryPick("group/sub/project", "sha", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void cherryPick_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectCommitsApi api = api();
        final GitLabProjectCommitsCherryPickPayload payload = CommitsCatalogFixtures.projectCommitsCherryPickPayload();

        final Throwable thrown = catchThrowable(() -> api.cherryPick(value, "sha", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void revert_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabCommit.class, "commit.json")));

        final GitLabCommit result =
                api().revert("group/sub/project", "sha", CommitsCatalogFixtures.projectCommitsRevertPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.commit());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/revert");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"branch\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void revert_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().revert("group/sub/project", "sha", CommitsCatalogFixtures.projectCommitsRevertPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void revert_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.revert("group/sub/project", "sha", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void revert_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectCommitsApi api = api();
        final GitLabProjectCommitsRevertPayload payload = CommitsCatalogFixtures.projectCommitsRevertPayload();

        final Throwable thrown = catchThrowable(() -> api.revert(value, "sha", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRefs_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabBasicRef.class, "basic-ref.json") + "]"));

        final GitLabPage<GitLabBasicRef> page = api().listRefs("group/sub/project", "sha");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommitsCatalogFixtures.basicRef());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/refs");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listRefs_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabBasicRef.class, "basic-ref.json") + "]"));

        final GitLabPage<GitLabBasicRef> page =
                api().listRefs("group/sub/project", "sha", CommitsCatalogFixtures.projectCommitsListRefsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommitsCatalogFixtures.basicRef());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/refs");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("type", "branch");
        });
    }

    @Test
    void listRefs_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabBasicRef.class, "basic-ref.json") + "]"));

        final GitLabPage<GitLabBasicRef> page =
                api().listRefs("group/sub/project", "sha", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommitsCatalogFixtures.basicRef());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/refs");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listRefs_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabBasicRef.class, "basic-ref.json") + "]"));

        final GitLabPage<GitLabBasicRef> page = api().listRefs(
                        "group/sub/project",
                        "sha",
                        CommitsCatalogFixtures.projectCommitsListRefsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommitsCatalogFixtures.basicRef());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/refs");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("type", "branch");
        });
    }

    @Test
    void listRefs_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listRefs("group/sub/project", "sha", (GitLabProjectCommitsListRefsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRefs_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRefs("group/sub/project", "sha", (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRefs_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectCommitsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listRefs("group/sub/project", "sha", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRefs_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRefs(value, "sha"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listMergeRequests_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]"));

        final GitLabPage<GitLabMergeRequestBasic> page = api().listMergeRequests("group/sub/project", "sha");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.mergeRequestBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/merge_requests");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listMergeRequests_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]"));

        final GitLabPage<GitLabMergeRequestBasic> page = api().listMergeRequests(
                        "group/sub/project", "sha", CommitsCatalogFixtures.projectCommitsListMergeRequestsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.mergeRequestBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/merge_requests");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("state", "state");
        });
    }

    @Test
    void listMergeRequests_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]"));

        final GitLabPage<GitLabMergeRequestBasic> page =
                api().listMergeRequests("group/sub/project", "sha", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.mergeRequestBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/merge_requests");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listMergeRequests_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabMergeRequestBasic.class, "merge-request-basic.json") + "]"));

        final GitLabPage<GitLabMergeRequestBasic> page = api().listMergeRequests(
                        "group/sub/project",
                        "sha",
                        CommitsCatalogFixtures.projectCommitsListMergeRequestsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.mergeRequestBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/merge_requests");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("state", "state");
        });
    }

    @Test
    void listMergeRequests_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listMergeRequests("group/sub/project", "sha", (GitLabProjectCommitsListMergeRequestsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listMergeRequests_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listMergeRequests("group/sub/project", "sha", (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listMergeRequests_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectCommitsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listMergeRequests("group/sub/project", "sha", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listMergeRequests_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listMergeRequests(value, "sha"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSignature_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabCommitSignature.class, "commit-signature.json")));

        final Optional<GitLabCommitSignature> result = api().getSignature("group/sub/project", "sha");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommitsCatalogFixtures.commitSignature());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/commits/sha/signature");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSignature_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabCommitSignature> result = api().getSignature("group/sub/project", "sha");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSignature_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSignature(value, "sha"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
