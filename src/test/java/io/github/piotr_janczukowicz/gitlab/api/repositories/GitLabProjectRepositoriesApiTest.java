package io.github.piotr_janczukowicz.gitlab.api.repositories;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCommit;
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
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabProjectRepositoriesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabProjectRepositoriesApi api() {
        return new GitLabProjectRepositoriesApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectRepositoriesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listTree_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabTreeObject.class, "tree-object.json") + "]"));

        final GitLabPage<GitLabTreeObject> page = api().listTree("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.treeObject());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/tree");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listTree_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabTreeObject.class, "tree-object.json") + "]"));

        final GitLabPage<GitLabTreeObject> page =
                api().listTree("group/sub/project", RepositoriesCatalogFixtures.projectRepositoriesListTreeFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.treeObject());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/tree");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("ref", "ref");
        });
    }

    @Test
    void listTree_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabTreeObject.class, "tree-object.json") + "]"));

        final GitLabPage<GitLabTreeObject> page = api().listTree("group/sub/project", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.treeObject());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/tree");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listTree_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabTreeObject.class, "tree-object.json") + "]"));

        final GitLabPage<GitLabTreeObject> page = api().listTree(
                        "group/sub/project",
                        RepositoriesCatalogFixtures.projectRepositoriesListTreeFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.treeObject());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/tree");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("ref", "ref");
        });
    }

    @Test
    void listTree_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectRepositoriesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listTree("group/sub/project", (GitLabProjectRepositoriesListTreeFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listTree_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listTree("group/sub/project", (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listTree_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listTree(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void callBlobsRaw_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callBlobsRaw("group/sub/project", "sha");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/blobs/sha/raw");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callBlobsRaw_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().callBlobsRaw("group/sub/project", "sha"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void callBlobsRaw_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.callBlobsRaw(value, "sha"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void callBlob_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callBlob("group/sub/project", "sha");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/blobs/sha");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callBlob_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().callBlob("group/sub/project", "sha"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void callBlob_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.callBlob(value, "sha"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void callArchive_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callArchive("group/sub/project");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/archive");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callArchive_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().callArchive("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void callArchive_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callArchive("group/sub/project", RepositoriesCatalogFixtures.projectRepositoriesCallArchiveFilter());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertThat(request.uri()).hasParameter("sha", "sha");
    }

    @Test
    void callArchive_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.callArchive("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void callArchive_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.callArchive(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCompare_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabCompare.class, "compare.json")));

        final GitLabCompare result =
                api().getCompare("group/sub/project", GitLabProjectRepositoriesGetCompareFilter.of("from", "to"));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(RepositoriesCatalogFixtures.compare());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/compare");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("from", "from");
        });
    }

    @Test
    void getCompare_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().getCompare("group/sub/project", GitLabProjectRepositoriesGetCompareFilter.of("from", "to")));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getCompare_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabCompare.class, "compare.json")));

        api().getCompare("group/sub/project", RepositoriesCatalogFixtures.projectRepositoriesGetCompareFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("from_project_id", "3000000000");
    }

    @Test
    void getCompare_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCompare("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCompare_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectRepositoriesApi api = api();
        final GitLabProjectRepositoriesGetCompareFilter filter =
                GitLabProjectRepositoriesGetCompareFilter.of("from", "to");

        final Throwable thrown = catchThrowable(() -> api.getCompare(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getHealth_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabRepositoryHealth.class, "repository-health.json")));

        final GitLabRepositoryHealth result = api().getHealth("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(RepositoriesCatalogFixtures.repositoryHealth());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/health");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getHealth_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getHealth("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getHealth_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabRepositoryHealth.class, "repository-health.json")));

        api().getHealth("group/sub/project", RepositoriesCatalogFixtures.projectRepositoriesGetHealthFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("generate", "true");
    }

    @Test
    void getHealth_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getHealth("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getHealth_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getHealth(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listContributors_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabContributor.class, "contributor.json") + "]"));

        final GitLabPage<GitLabContributor> page = api().listContributors("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.contributor());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/contributors");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listContributors_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabContributor.class, "contributor.json") + "]"));

        final GitLabPage<GitLabContributor> page = api().listContributors(
                        "group/sub/project", RepositoriesCatalogFixtures.projectRepositoriesListContributorsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.contributor());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/contributors");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("ref", "ref");
        });
    }

    @Test
    void listContributors_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabContributor.class, "contributor.json") + "]"));

        final GitLabPage<GitLabContributor> page =
                api().listContributors("group/sub/project", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.contributor());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/contributors");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listContributors_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabContributor.class, "contributor.json") + "]"));

        final GitLabPage<GitLabContributor> page = api().listContributors(
                        "group/sub/project",
                        RepositoriesCatalogFixtures.projectRepositoriesListContributorsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.contributor());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/contributors");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("ref", "ref");
        });
    }

    @Test
    void listContributors_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listContributors("group/sub/project", (GitLabProjectRepositoriesListContributorsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listContributors_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectRepositoriesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listContributors("group/sub/project", (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listContributors_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectRepositoriesApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listContributors("group/sub/project", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listContributors_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listContributors(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getMergeBase_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabCommit.class, "commit.json")));

        final GitLabCommit result =
                api().getMergeBase("group/sub/project", GitLabProjectRepositoriesGetMergeBaseFilter.of(List.of("ref")));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.commit());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/merge_base");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("refs", "ref");
        });
    }

    @Test
    void getMergeBase_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getMergeBase(
                        "group/sub/project", GitLabProjectRepositoriesGetMergeBaseFilter.of(List.of("ref"))));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getMergeBase_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabCommit.class, "commit.json")));

        api().getMergeBase("group/sub/project", RepositoriesCatalogFixtures.projectRepositoriesGetMergeBaseFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("refs", "ref");
    }

    @Test
    void getMergeBase_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getMergeBase("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getMergeBase_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectRepositoriesApi api = api();
        final GitLabProjectRepositoriesGetMergeBaseFilter filter =
                GitLabProjectRepositoriesGetMergeBaseFilter.of(List.of("ref"));

        final Throwable thrown = catchThrowable(() -> api.getMergeBase(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void batchBlob_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabBatchBlob.class, "batch-blob.json") + "]"));

        final List<GitLabBatchBlob> result =
                api().batchBlob("group/sub/project", RepositoriesCatalogFixtures.projectRepositoriesBatchBlobPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(RepositoriesCatalogFixtures.batchBlob());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/repository/blobs/batch");
        });
    }

    @Test
    void batchBlob_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.batchBlob("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void batchBlob_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectRepositoriesApi api = api();
        final GitLabProjectRepositoriesBatchBlobPayload payload =
                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobPayload();

        final Throwable thrown = catchThrowable(() -> api.batchBlob(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listChangedPaths_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabChangedPath.class, "changed-path.json") + "]"));

        final GitLabPage<GitLabChangedPath> page = api().listChangedPaths(
                        "group/sub/project", GitLabProjectRepositoriesListChangedPathsFilter.of("from", "to"));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.changedPath());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/changed_paths");
            softly.assertThat(request.uri()).hasParameter("from", "from");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listChangedPaths_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabChangedPath.class, "changed-path.json") + "]"));

        final GitLabPage<GitLabChangedPath> page = api().listChangedPaths(
                        "group/sub/project", RepositoriesCatalogFixtures.projectRepositoriesListChangedPathsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.changedPath());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/changed_paths");
            softly.assertThat(request.uri()).hasParameter("from", "from");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("find_renames", "true");
        });
    }

    @Test
    void listChangedPaths_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabChangedPath.class, "changed-path.json") + "]"));

        final GitLabPage<GitLabChangedPath> page = api().listChangedPaths(
                        "group/sub/project",
                        GitLabProjectRepositoriesListChangedPathsFilter.of("from", "to"),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.changedPath());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/changed_paths");
            softly.assertThat(request.uri()).hasParameter("from", "from");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listChangedPaths_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabChangedPath.class, "changed-path.json") + "]"));

        final GitLabPage<GitLabChangedPath> page = api().listChangedPaths(
                        "group/sub/project",
                        RepositoriesCatalogFixtures.projectRepositoriesListChangedPathsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.changedPath());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/changed_paths");
            softly.assertThat(request.uri()).hasParameter("from", "from");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("find_renames", "true");
        });
    }

    @Test
    void listChangedPaths_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listChangedPaths("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listChangedPaths_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectRepositoriesApi api = api();
        final GitLabProjectRepositoriesListChangedPathsFilter filter =
                GitLabProjectRepositoriesListChangedPathsFilter.of("from", "to");

        final Throwable thrown = catchThrowable(() -> api.listChangedPaths("group/sub/project", filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listChangedPaths_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectRepositoriesApi api = api();
        final GitLabProjectRepositoriesListChangedPathsFilter filter =
                GitLabProjectRepositoriesListChangedPathsFilter.of("from", "to");
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listChangedPaths("group/sub/project", filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listChangedPaths_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectRepositoriesApi api = api();
        final GitLabProjectRepositoriesListChangedPathsFilter filter =
                GitLabProjectRepositoriesListChangedPathsFilter.of("from", "to");

        final Throwable thrown = catchThrowable(() -> api.listChangedPaths(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getDivergingCommits_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabDivergingCommitCount.class, "diverging-commit-count.json")));

        final GitLabDivergingCommitCount result = api().getDivergingCommits(
                        "group/sub/project", GitLabProjectRepositoriesGetDivergingCommitsFilter.of("from", "to"));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(RepositoriesCatalogFixtures.divergingCommitCount());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/diverging_commits");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("from", "from");
        });
    }

    @Test
    void getDivergingCommits_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getDivergingCommits(
                        "group/sub/project", GitLabProjectRepositoriesGetDivergingCommitsFilter.of("from", "to")));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getDivergingCommits_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabDivergingCommitCount.class, "diverging-commit-count.json")));

        api().getDivergingCommits(
                        "group/sub/project",
                        RepositoriesCatalogFixtures.projectRepositoriesGetDivergingCommitsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("max_count", "1");
    }

    @Test
    void getDivergingCommits_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getDivergingCommits("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getDivergingCommits_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectRepositoriesApi api = api();
        final GitLabProjectRepositoriesGetDivergingCommitsFilter filter =
                GitLabProjectRepositoriesGetDivergingCommitsFilter.of("from", "to");

        final Throwable thrown = catchThrowable(() -> api.getDivergingCommits(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDiffStats_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabDiffStat.class, "diff-stat.json") + "]"));

        final GitLabPage<GitLabDiffStat> page =
                api().listDiffStats("group/sub/project", GitLabProjectRepositoriesListDiffStatsFilter.of("from", "to"));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.diffStat());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/diff_stats");
            softly.assertThat(request.uri()).hasParameter("from", "from");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listDiffStats_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabDiffStat.class, "diff-stat.json") + "]"));

        final GitLabPage<GitLabDiffStat> page = api().listDiffStats(
                        "group/sub/project", RepositoriesCatalogFixtures.projectRepositoriesListDiffStatsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.diffStat());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/diff_stats");
            softly.assertThat(request.uri()).hasParameter("from", "from");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("from", "from");
        });
    }

    @Test
    void listDiffStats_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabDiffStat.class, "diff-stat.json") + "]"));

        final GitLabPage<GitLabDiffStat> page = api().listDiffStats(
                        "group/sub/project",
                        GitLabProjectRepositoriesListDiffStatsFilter.of("from", "to"),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.diffStat());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/diff_stats");
            softly.assertThat(request.uri()).hasParameter("from", "from");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listDiffStats_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabDiffStat.class, "diff-stat.json") + "]"));

        final GitLabPage<GitLabDiffStat> page = api().listDiffStats(
                        "group/sub/project",
                        RepositoriesCatalogFixtures.projectRepositoriesListDiffStatsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.diffStat());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/diff_stats");
            softly.assertThat(request.uri()).hasParameter("from", "from");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("from", "from");
        });
    }

    @Test
    void listDiffStats_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listDiffStats("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDiffStats_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectRepositoriesApi api = api();
        final GitLabProjectRepositoriesListDiffStatsFilter filter =
                GitLabProjectRepositoriesListDiffStatsFilter.of("from", "to");

        final Throwable thrown = catchThrowable(() -> api.listDiffStats("group/sub/project", filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDiffStats_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectRepositoriesApi api = api();
        final GitLabProjectRepositoriesListDiffStatsFilter filter =
                GitLabProjectRepositoriesListDiffStatsFilter.of("from", "to");
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listDiffStats("group/sub/project", filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listDiffStats_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectRepositoriesApi api = api();
        final GitLabProjectRepositoriesListDiffStatsFilter filter =
                GitLabProjectRepositoriesListDiffStatsFilter.of("from", "to");

        final Throwable thrown = catchThrowable(() -> api.listDiffStats(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getChangelog_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabChangelog.class, "changelog.json")));

        final GitLabChangelog result =
                api().getChangelog("group/sub/project", GitLabProjectRepositoriesGetChangelogFilter.of("1.2.3"));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(RepositoriesCatalogFixtures.changelog());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository/changelog");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("version", "1.2.3");
        });
    }

    @Test
    void getChangelog_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().getChangelog("group/sub/project", GitLabProjectRepositoriesGetChangelogFilter.of("1.2.3")));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getChangelog_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabChangelog.class, "changelog.json")));

        api().getChangelog("group/sub/project", RepositoriesCatalogFixtures.projectRepositoriesGetChangelogFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("from", "from");
    }

    @Test
    void getChangelog_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getChangelog("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getChangelog_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectRepositoriesApi api = api();
        final GitLabProjectRepositoriesGetChangelogFilter filter =
                GitLabProjectRepositoriesGetChangelogFilter.of("1.2.3");

        final Throwable thrown = catchThrowable(() -> api.getChangelog(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createChangelog_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createChangelog(
                        "group/sub/project", RepositoriesCatalogFixtures.projectRepositoriesCreateChangelogPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/repository/changelog");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"from\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createChangelog_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createChangelog(
                        "group/sub/project", RepositoriesCatalogFixtures.projectRepositoriesCreateChangelogPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createChangelog_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createChangelog("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createChangelog_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectRepositoriesApi api = api();
        final GitLabProjectRepositoriesCreateChangelogPayload payload =
                RepositoriesCatalogFixtures.projectRepositoriesCreateChangelogPayload();

        final Throwable thrown = catchThrowable(() -> api.createChangelog(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createChangelogWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createChangelog("group/sub/project");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/repository/changelog");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createChangelogWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createChangelog("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createChangelogWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createChangelog(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
