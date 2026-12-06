package io.github.piotr_janczukowicz.gitlab.api.search;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectSearchListItem;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.http.client.HttpAcceptedPolling;
import io.github.piotr_janczukowicz.http.client.HttpComputed;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectSearchApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectSearchApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectSearchApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void getSemantic_shouldReturnTheResult_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/search/semantic",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabAiSemanticCodeResponse.class, "ai-semantic-code-response.json")));

        final Optional<GitLabAiSemanticCodeResponse> result =
                call(api -> api.getSemantic("group/sub/project", GitLabProjectSearchGetSemanticFilter.of("q")));

        assertThat(result).contains(SearchCatalogFixtures.aiSemanticCodeResponse());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic");
        HTTP.verifyQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic", "q", "q");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic", "directory_path");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic", "knn");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic", "limit");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic");
    }

    @Test
    void getSemantic_shouldReturnNothing_whenResponseIsAccepted() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic", StubHttpServer.status(202));

        final Optional<GitLabAiSemanticCodeResponse> result =
                call(api -> api.getSemantic("group/sub/project", GitLabProjectSearchGetSemanticFilter.of("q")));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic");
        HTTP.verifyQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic", "q", "q");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic", "directory_path");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic", "knn");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic", "limit");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic");
    }

    @Test
    void getSemantic_shouldReturnReady_whenResponseIsOkAndPollingIsGiven() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/search/semantic",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabAiSemanticCodeResponse.class, "ai-semantic-code-response.json")));

        final HttpComputed<GitLabAiSemanticCodeResponse> result = call(api -> api.getSemantic(
                "group/sub/project",
                GitLabProjectSearchGetSemanticFilter.of("q"),
                new HttpAcceptedPolling(1, Duration.ZERO)));

        assertThat(result).isEqualTo(new HttpComputed.Ready<>(SearchCatalogFixtures.aiSemanticCodeResponse()));
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic");
        HTTP.verifyQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic", "q", "q");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic", "directory_path");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic", "knn");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic", "limit");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic");
    }

    @Test
    void getSemantic_shouldReturnNotReady_whenResponseStaysAccepted() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic", StubHttpServer.status(202));

        final HttpComputed<GitLabAiSemanticCodeResponse> result = call(api -> api.getSemantic(
                "group/sub/project",
                GitLabProjectSearchGetSemanticFilter.of("q"),
                new HttpAcceptedPolling(1, Duration.ZERO)));

        assertThat(result).isInstanceOf(HttpComputed.NotReady.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic");
        HTTP.verifyQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic", "q", "q");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic", "directory_path");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic", "knn");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic", "limit");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/search/semantic");
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/search",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabProjectSearchListItem.class, "issue-basic.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/projects/group%2Fsub%2Fproject/search?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabProjectSearchListItem.class, "issue-basic.json") + "]"));

        final List<GitLabProjectSearchListItem> items = call(api -> api.list(
                        "group/sub/project",
                        GitLabProjectSearchListFilter.of("search", GitLabProjectSearchListScope.ISSUES))
                .all());

        assertThat(items).containsExactly(CommonCatalogFixtures.issueBasic(), CommonCatalogFixtures.issueBasic());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/search", 2);
    }
}
