package io.github.piotr_janczukowicz.gitlab.api.sidekiqqueuesadministration;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSidekiqQueuesAdministrationDeleteFilter(
        @Nullable String organizationId,
        @Nullable String user,
        @Nullable String userId,
        @Nullable String glUserId,
        @Nullable String scopedUser,
        @Nullable String scopedUserId,
        @Nullable String project,
        @Nullable String rootNamespace,
        @Nullable String glRootNamespaceId,
        @Nullable String clientId,
        @Nullable String callerId,
        @Nullable String remoteIp,
        @Nullable String jobId,
        @Nullable String pipelineId,
        @Nullable String relatedClass,
        @Nullable String featureCategory,
        @Nullable String artifactSize,
        @Nullable String artifactUsedCdn,
        @Nullable String artifactsDependenciesSize,
        @Nullable String artifactsDependenciesCount,
        @Nullable String rootCallerId,
        @Nullable String mergeActionStatus,
        @Nullable String bulkImportEntityId,
        @Nullable String sidekiqDestinationShardRedis,
        @Nullable String kubernetesAgentId,
        @Nullable String mvccManifest,
        @Nullable String clientType,
        @Nullable String clientName,
        @Nullable String clientVersion,
        @Nullable String subscriptionPlan,
        @Nullable String aiResource,
        @Nullable String workerClass) {
    public static GitLabSidekiqQueuesAdministrationDeleteFilter empty() {
        return GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("organization_id", organizationId)
                .text("user", user)
                .text("user_id", userId)
                .text("gl_user_id", glUserId)
                .text("scoped_user", scopedUser)
                .text("scoped_user_id", scopedUserId)
                .text("project", project)
                .text("root_namespace", rootNamespace)
                .text("gl_root_namespace_id", glRootNamespaceId)
                .text("client_id", clientId)
                .text("caller_id", callerId)
                .text("remote_ip", remoteIp)
                .text("job_id", jobId)
                .text("pipeline_id", pipelineId)
                .text("related_class", relatedClass)
                .text("feature_category", featureCategory)
                .text("artifact_size", artifactSize)
                .text("artifact_used_cdn", artifactUsedCdn)
                .text("artifacts_dependencies_size", artifactsDependenciesSize)
                .text("artifacts_dependencies_count", artifactsDependenciesCount)
                .text("root_caller_id", rootCallerId)
                .text("merge_action_status", mergeActionStatus)
                .text("bulk_import_entity_id", bulkImportEntityId)
                .text("sidekiq_destination_shard_redis", sidekiqDestinationShardRedis)
                .text("kubernetes_agent_id", kubernetesAgentId)
                .text("mvcc_manifest", mvccManifest)
                .text("client_type", clientType)
                .text("client_name", clientName)
                .text("client_version", clientVersion)
                .text("subscription_plan", subscriptionPlan)
                .text("ai_resource", aiResource)
                .text("worker_class", workerClass)
                .build();
    }
}
