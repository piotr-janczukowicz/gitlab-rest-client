package io.github.piotr_janczukowicz.gitlab.api.codereviewanalytics;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabCodeReviewAnalyticsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabCodeReviewAnalyticsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabCodeReviewAnalyticsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/analytics/code_review",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabAnalyticsCodeReviewMergeRequest.class,
                                        "analytics-code-review-merge-request.json")
                                + "]")
                        .header("Link", "<" + base + "/api/v4/analytics/code_review?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabAnalyticsCodeReviewMergeRequest.class, "analytics-code-review-merge-request.json")
                        + "]"));

        final List<GitLabAnalyticsCodeReviewMergeRequest> items = call(api ->
                api.list(GitLabCodeReviewAnalyticsListFilter.of(3_000_000_000L)).all());

        assertThat(items)
                .containsExactly(
                        CodeReviewAnalyticsCatalogFixtures.analyticsCodeReviewMergeRequest(),
                        CodeReviewAnalyticsCatalogFixtures.analyticsCodeReviewMergeRequest());
        HTTP.verifyRequested(GET, "/api/v4/analytics/code_review", 2);
    }
}
