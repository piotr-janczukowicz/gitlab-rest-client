package io.github.piotr_janczukowicz.gitlab.api.sidekiqqueuesadministration;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSidekiqQueuesAdministrationDeleteFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabSidekiqQueuesAdministrationDeleteFilter filter =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder()
                        .organizationId("organization_id")
                        .user("user")
                        .userId("user_id")
                        .glUserId("gl_user_id")
                        .scopedUser("scoped_user")
                        .scopedUserId("scoped_user_id")
                        .project("project")
                        .rootNamespace("root_namespace")
                        .glRootNamespaceId("gl_root_namespace_id")
                        .clientId("client_id")
                        .callerId("caller_id")
                        .remoteIp("remote_ip")
                        .jobId("job_id")
                        .pipelineId("pipeline_id")
                        .relatedClass("related_class")
                        .featureCategory("feature_category")
                        .artifactSize("artifact_size")
                        .artifactUsedCdn("artifact_used_cdn")
                        .artifactsDependenciesSize("artifacts_dependencies_size")
                        .artifactsDependenciesCount("artifacts_dependencies_count")
                        .rootCallerId("root_caller_id")
                        .mergeActionStatus("merge_action_status")
                        .bulkImportEntityId("bulk_import_entity_id")
                        .sidekiqDestinationShardRedis("sidekiq_destination_shard_redis")
                        .kubernetesAgentId("kubernetes_agent_id")
                        .mvccManifest("mvcc_manifest")
                        .clientType("client_type")
                        .clientName("client_name")
                        .clientVersion("client_version")
                        .subscriptionPlan("subscription_plan")
                        .aiResource("ai_resource")
                        .workerClass("worker_class")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("organization_id", "organization_id"),
                        Map.entry("user", "user"),
                        Map.entry("user_id", "user_id"),
                        Map.entry("gl_user_id", "gl_user_id"),
                        Map.entry("scoped_user", "scoped_user"),
                        Map.entry("scoped_user_id", "scoped_user_id"),
                        Map.entry("project", "project"),
                        Map.entry("root_namespace", "root_namespace"),
                        Map.entry("gl_root_namespace_id", "gl_root_namespace_id"),
                        Map.entry("client_id", "client_id"),
                        Map.entry("caller_id", "caller_id"),
                        Map.entry("remote_ip", "remote_ip"),
                        Map.entry("job_id", "job_id"),
                        Map.entry("pipeline_id", "pipeline_id"),
                        Map.entry("related_class", "related_class"),
                        Map.entry("feature_category", "feature_category"),
                        Map.entry("artifact_size", "artifact_size"),
                        Map.entry("artifact_used_cdn", "artifact_used_cdn"),
                        Map.entry("artifacts_dependencies_size", "artifacts_dependencies_size"),
                        Map.entry("artifacts_dependencies_count", "artifacts_dependencies_count"),
                        Map.entry("root_caller_id", "root_caller_id"),
                        Map.entry("merge_action_status", "merge_action_status"),
                        Map.entry("bulk_import_entity_id", "bulk_import_entity_id"),
                        Map.entry("sidekiq_destination_shard_redis", "sidekiq_destination_shard_redis"),
                        Map.entry("kubernetes_agent_id", "kubernetes_agent_id"),
                        Map.entry("mvcc_manifest", "mvcc_manifest"),
                        Map.entry("client_type", "client_type"),
                        Map.entry("client_name", "client_name"),
                        Map.entry("client_version", "client_version"),
                        Map.entry("subscription_plan", "subscription_plan"),
                        Map.entry("ai_resource", "ai_resource"),
                        Map.entry("worker_class", "worker_class"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabSidekiqQueuesAdministrationDeleteFilter filter =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder()
                        .organizationId("organization_id")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("organization_id", "organization_id"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabSidekiqQueuesAdministrationDeleteFilter filter =
                GitLabSidekiqQueuesAdministrationDeleteFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
