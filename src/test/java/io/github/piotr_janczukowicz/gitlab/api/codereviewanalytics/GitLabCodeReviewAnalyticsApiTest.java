package io.github.piotr_janczukowicz.gitlab.api.codereviewanalytics;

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
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCodeReviewAnalyticsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabCodeReviewAnalyticsApi api() {
        return new GitLabCodeReviewAnalyticsApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabCodeReviewAnalyticsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void list_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabCodeReviewAnalyticsApi lowTier =
                new GitLabCodeReviewAnalyticsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.list(GitLabCodeReviewAnalyticsListFilter.of(3_000_000_000L)));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void list_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabCodeReviewAnalyticsApi lowTier =
                new GitLabCodeReviewAnalyticsApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.list(GitLabCodeReviewAnalyticsListFilter.of(3_000_000_000L)));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void list_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabAnalyticsCodeReviewMergeRequest.class,
                                        "analytics-code-review-merge-request.json")
                                + "]"));

        final GitLabPage<GitLabAnalyticsCodeReviewMergeRequest> page =
                api().list(GitLabCodeReviewAnalyticsListFilter.of(3_000_000_000L));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeReviewAnalyticsCatalogFixtures.analyticsCodeReviewMergeRequest());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/analytics/code_review");
            softly.assertThat(request.uri()).hasParameter("project_id", "3000000000");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabAnalyticsCodeReviewMergeRequest.class,
                                        "analytics-code-review-merge-request.json")
                                + "]"));

        final GitLabPage<GitLabAnalyticsCodeReviewMergeRequest> page =
                api().list(CodeReviewAnalyticsCatalogFixtures.codeReviewAnalyticsListFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeReviewAnalyticsCatalogFixtures.analyticsCodeReviewMergeRequest());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/analytics/code_review");
            softly.assertThat(request.uri()).hasParameter("project_id", "3000000000");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("label_name", "label_name");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabAnalyticsCodeReviewMergeRequest.class,
                                        "analytics-code-review-merge-request.json")
                                + "]"));

        final GitLabPage<GitLabAnalyticsCodeReviewMergeRequest> page =
                api().list(GitLabCodeReviewAnalyticsListFilter.of(3_000_000_000L), GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeReviewAnalyticsCatalogFixtures.analyticsCodeReviewMergeRequest());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/analytics/code_review");
            softly.assertThat(request.uri()).hasParameter("project_id", "3000000000");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabAnalyticsCodeReviewMergeRequest.class,
                                        "analytics-code-review-merge-request.json")
                                + "]"));

        final GitLabPage<GitLabAnalyticsCodeReviewMergeRequest> page = api().list(
                        CodeReviewAnalyticsCatalogFixtures.codeReviewAnalyticsListFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeReviewAnalyticsCatalogFixtures.analyticsCodeReviewMergeRequest());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/analytics/code_review");
            softly.assertThat(request.uri()).hasParameter("project_id", "3000000000");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("label_name", "label_name");
        });
    }

    @Test
    void list_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabCodeReviewAnalyticsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabCodeReviewAnalyticsApi api = api();
        final GitLabCodeReviewAnalyticsListFilter filter = GitLabCodeReviewAnalyticsListFilter.of(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> api.list(filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabCodeReviewAnalyticsApi api = api();
        final GitLabCodeReviewAnalyticsListFilter filter = GitLabCodeReviewAnalyticsListFilter.of(3_000_000_000L);
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.list(filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
