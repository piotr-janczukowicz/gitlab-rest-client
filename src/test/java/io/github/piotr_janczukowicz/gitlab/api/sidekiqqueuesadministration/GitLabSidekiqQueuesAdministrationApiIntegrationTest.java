package io.github.piotr_janczukowicz.gitlab.api.sidekiqqueuesadministration;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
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
class GitLabSidekiqQueuesAdministrationApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static void run(final IoConsumer<GitLabSidekiqQueuesAdministrationApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabSidekiqQueuesAdministrationApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", GitLabApiStubSupport.noContent());

        run(api -> api.delete("queue_name"));

        HTTP.verifyRequested(DELETE, "/api/v4/admin/sidekiq/queues/queue_name");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "organization_id");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "user");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "user_id");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "gl_user_id");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "scoped_user");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "scoped_user_id");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "project");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "root_namespace");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "gl_root_namespace_id");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "client_id");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "caller_id");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "remote_ip");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "job_id");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "pipeline_id");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "related_class");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "feature_category");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "artifact_size");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "artifact_used_cdn");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "artifacts_dependencies_size");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "artifacts_dependencies_count");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "root_caller_id");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "merge_action_status");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "bulk_import_entity_id");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "sidekiq_destination_shard_redis");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "kubernetes_agent_id");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "mvcc_manifest");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "client_type");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "client_name");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "client_version");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "subscription_plan");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "ai_resource");
        HTTP.verifyNoQueryParam(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", "worker_class");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/admin/sidekiq/queues/queue_name");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/admin/sidekiq/queues/queue_name", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabSidekiqQueuesAdministrationApi> request = api -> api.delete("queue_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/admin/sidekiq/queues/queue_name");
    }
}
