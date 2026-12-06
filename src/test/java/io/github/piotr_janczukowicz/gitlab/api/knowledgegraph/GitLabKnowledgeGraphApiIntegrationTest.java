package io.github.piotr_janczukowicz.gitlab.api.knowledgegraph;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabKnowledgeGraphApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabKnowledgeGraphApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabKnowledgeGraphApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabKnowledgeGraphApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabKnowledgeGraphApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listNamespaces_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/admin/knowledge_graph/namespaces",
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabAnalyticsKnowledgeGraphEnabledNamespace.class,
                                "analytics-knowledge-graph-enabled-namespace.json")
                        + "]"));

        final List<GitLabAnalyticsKnowledgeGraphEnabledNamespace> result =
                call(GitLabKnowledgeGraphApi::listNamespaces);

        assertThat(result).containsExactly(KnowledgeGraphCatalogFixtures.analyticsKnowledgeGraphEnabledNamespace());
        HTTP.verifyRequested(GET, "/api/v4/admin/knowledge_graph/namespaces");
        HTTP.verifyAbsentBody(GET, "/api/v4/admin/knowledge_graph/namespaces");
    }

    @Test
    void updateNamespace_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/admin/knowledge_graph/namespaces/group%2Fsub%2Fproject",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabAnalyticsKnowledgeGraphEnabledNamespace.class,
                        "analytics-knowledge-graph-enabled-namespace.json")));

        final GitLabAnalyticsKnowledgeGraphEnabledNamespace result =
                call(api -> api.updateNamespace("group/sub/project"));

        assertThat(result).isEqualTo(KnowledgeGraphCatalogFixtures.analyticsKnowledgeGraphEnabledNamespace());
        HTTP.verifyRequested(PUT, "/api/v4/admin/knowledge_graph/namespaces/group%2Fsub%2Fproject");
        HTTP.verifyAbsentBody(PUT, "/api/v4/admin/knowledge_graph/namespaces/group%2Fsub%2Fproject");
    }

    @Test
    void updateNamespace_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/admin/knowledge_graph/namespaces/group%2Fsub%2Fproject", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabKnowledgeGraphApi, Object> request = api -> api.updateNamespace("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/admin/knowledge_graph/namespaces/group%2Fsub%2Fproject");
    }

    @Test
    void deleteNamespace_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/admin/knowledge_graph/namespaces/group%2Fsub%2Fproject",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteNamespace("group/sub/project"));

        HTTP.verifyRequested(DELETE, "/api/v4/admin/knowledge_graph/namespaces/group%2Fsub%2Fproject");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/admin/knowledge_graph/namespaces/group%2Fsub%2Fproject");
    }

    @Test
    void deleteNamespace_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/admin/knowledge_graph/namespaces/group%2Fsub%2Fproject",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabKnowledgeGraphApi> request = api -> api.deleteNamespace("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/admin/knowledge_graph/namespaces/group%2Fsub%2Fproject");
    }
}
