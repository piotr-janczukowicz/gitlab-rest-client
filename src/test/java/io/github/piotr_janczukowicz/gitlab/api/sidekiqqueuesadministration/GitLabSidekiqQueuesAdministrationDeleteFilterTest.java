package io.github.piotr_janczukowicz.gitlab.api.sidekiqqueuesadministration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSidekiqQueuesAdministrationDeleteFilterTest {

    @Test
    void constructor_shouldRefuse_whenOrganizationIdIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .organizationId("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenOrganizationIdHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .organizationId("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenUserIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .user("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenUserHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .user("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenUserIdIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .userId("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenUserIdHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .userId("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenGlUserIdIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .glUserId("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenGlUserIdHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .glUserId("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenScopedUserIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .scopedUser("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenScopedUserHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .scopedUser("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenScopedUserIdIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .scopedUserId("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenScopedUserIdHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .scopedUserId("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenProjectIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .project("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenProjectHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .project("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenRootNamespaceIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .rootNamespace("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRootNamespaceHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .rootNamespace("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenGlRootNamespaceIdIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .glRootNamespaceId("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenGlRootNamespaceIdHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .glRootNamespaceId("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenClientIdIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .clientId("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenClientIdHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .clientId("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenCallerIdIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .callerId("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenCallerIdHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .callerId("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenRemoteIpIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .remoteIp("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRemoteIpHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .remoteIp("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenJobIdIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .jobId("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenJobIdHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .jobId("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPipelineIdIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .pipelineId("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPipelineIdHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .pipelineId("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenRelatedClassIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .relatedClass("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRelatedClassHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .relatedClass("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenFeatureCategoryIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .featureCategory("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenFeatureCategoryHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .featureCategory("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenArtifactSizeIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .artifactSize("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenArtifactSizeHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .artifactSize("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenArtifactUsedCdnIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .artifactUsedCdn("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenArtifactUsedCdnHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .artifactUsedCdn("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenArtifactsDependenciesSizeIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .artifactsDependenciesSize("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenArtifactsDependenciesSizeHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .artifactsDependenciesSize("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenArtifactsDependenciesCountIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .artifactsDependenciesCount("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenArtifactsDependenciesCountHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .artifactsDependenciesCount("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenRootCallerIdIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .rootCallerId("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRootCallerIdHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .rootCallerId("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenMergeActionStatusIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .mergeActionStatus("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMergeActionStatusHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .mergeActionStatus("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenBulkImportEntityIdIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .bulkImportEntityId("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenBulkImportEntityIdHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .bulkImportEntityId("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenSidekiqDestinationShardRedisIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .sidekiqDestinationShardRedis("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSidekiqDestinationShardRedisHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .sidekiqDestinationShardRedis("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenKubernetesAgentIdIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .kubernetesAgentId("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenKubernetesAgentIdHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .kubernetesAgentId("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenMvccManifestIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .mvccManifest("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMvccManifestHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .mvccManifest("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenClientTypeIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .clientType("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenClientTypeHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .clientType("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenClientNameIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .clientName("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenClientNameHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .clientName("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenClientVersionIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .clientVersion("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenClientVersionHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .clientVersion("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenSubscriptionPlanIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .subscriptionPlan("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSubscriptionPlanHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .subscriptionPlan("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenAiResourceIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .aiResource("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenAiResourceHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .aiResource("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenWorkerClassIsTooShort() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .workerClass("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenWorkerClassHasTheMinimumLength() {
        final GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder =
                GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(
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
                                        .build())
                        .workerClass("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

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
