package io.github.piotr_janczukowicz.gitlab.api.search;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabInstanceSearchListItem;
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

@UnitTest
class GitLabInstanceSearchApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabInstanceSearchApi api() {
        return new GitLabInstanceSearchApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabInstanceSearchApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void list_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabInstanceSearchListItem.class, "instance-search-list-item.json")
                                + "]"));

        final GitLabPage<GitLabInstanceSearchListItem> page =
                api().list(GitLabInstanceSearchListFilter.of("search", GitLabInstanceSearchListScope.WIKI_BLOBS));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.instanceSearchListItem());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/search");
            softly.assertThat(request.uri()).hasParameter("search", "search");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabInstanceSearchListItem.class, "instance-search-list-item.json")
                                + "]"));

        final GitLabPage<GitLabInstanceSearchListItem> page =
                api().list(SearchCatalogFixtures.instanceSearchListFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.instanceSearchListItem());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/search");
            softly.assertThat(request.uri()).hasParameter("search", "search");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("state", "all");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabInstanceSearchListItem.class, "instance-search-list-item.json")
                                + "]"));

        final GitLabPage<GitLabInstanceSearchListItem> page = api().list(
                        GitLabInstanceSearchListFilter.of("search", GitLabInstanceSearchListScope.WIKI_BLOBS),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.instanceSearchListItem());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/search");
            softly.assertThat(request.uri()).hasParameter("search", "search");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabInstanceSearchListItem.class, "instance-search-list-item.json")
                                + "]"));

        final GitLabPage<GitLabInstanceSearchListItem> page =
                api().list(SearchCatalogFixtures.instanceSearchListFilter(), GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.instanceSearchListItem());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/search");
            softly.assertThat(request.uri()).hasParameter("search", "search");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("state", "all");
        });
    }

    @Test
    void list_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabInstanceSearchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabInstanceSearchApi api = api();
        final GitLabInstanceSearchListFilter filter =
                GitLabInstanceSearchListFilter.of("search", GitLabInstanceSearchListScope.WIKI_BLOBS);

        final Throwable thrown = catchThrowable(() -> api.list(filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabInstanceSearchApi api = api();
        final GitLabInstanceSearchListFilter filter =
                GitLabInstanceSearchListFilter.of("search", GitLabInstanceSearchListScope.WIKI_BLOBS);
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.list(filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
