package io.github.piotr_janczukowicz.gitlab.api.advancedsearchrollout;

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
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabAdvancedSearchRolloutApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static void run(final IoConsumer<GitLabAdvancedSearchRolloutApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabAdvancedSearchRolloutApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void updateRollout_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/api/v4/elasticsearch_indexed_namespaces/rollout", GitLabApiStubSupport.noContent());

        run(api -> api.updateRollout(AdvancedSearchRolloutCatalogFixtures.advancedSearchRolloutUpdateRolloutPayload()));

        HTTP.verifyRequested(PUT, "/api/v4/elasticsearch_indexed_namespaces/rollout");
        HTTP.verifyBody(
                PUT,
                "/api/v4/elasticsearch_indexed_namespaces/rollout",
                GitLabApiStubSupport.json(
                        AdvancedSearchRolloutCatalogFixtures.advancedSearchRolloutUpdateRolloutPayload()));
        HTTP.verifyHeader(PUT, "/api/v4/elasticsearch_indexed_namespaces/rollout", "Content-Type", "application/json");
    }

    @Test
    void updateRollout_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/elasticsearch_indexed_namespaces/rollout", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabAdvancedSearchRolloutApi> request = api ->
                api.updateRollout(AdvancedSearchRolloutCatalogFixtures.advancedSearchRolloutUpdateRolloutPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/elasticsearch_indexed_namespaces/rollout");
    }

    @Test
    void updateRollback_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/api/v4/elasticsearch_indexed_namespaces/rollback", GitLabApiStubSupport.noContent());

        run(api ->
                api.updateRollback(AdvancedSearchRolloutCatalogFixtures.advancedSearchRolloutUpdateRollbackPayload()));

        HTTP.verifyRequested(PUT, "/api/v4/elasticsearch_indexed_namespaces/rollback");
        HTTP.verifyBody(
                PUT,
                "/api/v4/elasticsearch_indexed_namespaces/rollback",
                GitLabApiStubSupport.json(
                        AdvancedSearchRolloutCatalogFixtures.advancedSearchRolloutUpdateRollbackPayload()));
        HTTP.verifyHeader(PUT, "/api/v4/elasticsearch_indexed_namespaces/rollback", "Content-Type", "application/json");
    }

    @Test
    void updateRollback_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/elasticsearch_indexed_namespaces/rollback", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabAdvancedSearchRolloutApi> request = api ->
                api.updateRollback(AdvancedSearchRolloutCatalogFixtures.advancedSearchRolloutUpdateRollbackPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/elasticsearch_indexed_namespaces/rollback");
    }
}
