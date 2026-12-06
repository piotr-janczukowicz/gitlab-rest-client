package io.github.piotr_janczukowicz.gitlab.api.sidekiqqueuesadministration;

public final class SidekiqQueuesAdministrationCatalogFixtures {

    private SidekiqQueuesAdministrationCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabSidekiqQueuesAdministrationDeleteFilter sidekiqQueuesAdministrationDeleteFilter() {
        return GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder()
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
    }
}
