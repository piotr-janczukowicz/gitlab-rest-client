package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabJobStatus;
import java.util.List;
import java.util.Map;

public final class JobsCatalogFixtures {

    private JobsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabCiAllowedAgents ciAllowedAgents() {
        return GitLabCiAllowedAgentsBuilder.builder()
                .allowedAgents(List.of(clusterAgentsAuthorizationsCiAccess()))
                .job(ciAllowedAgentsJob())
                .pipeline(ciAllowedAgentsPipeline())
                .project(ciAllowedAgentsProject())
                .user(ciAllowedAgentsUser())
                .environment(ciAllowedAgentsEnvironment())
                .build();
    }

    public static GitLabCiAllowedAgentsEnvironment ciAllowedAgentsEnvironment() {
        return GitLabCiAllowedAgentsEnvironmentBuilder.builder()
                .tier("production")
                .slug("production")
                .build();
    }

    public static GitLabCiAllowedAgentsJob ciAllowedAgentsJob() {
        return GitLabCiAllowedAgentsJobBuilder.builder().id(3_000_000_000L).build();
    }

    public static GitLabCiAllowedAgentsPipeline ciAllowedAgentsPipeline() {
        return GitLabCiAllowedAgentsPipelineBuilder.builder().id(3_000_000_000L).build();
    }

    public static GitLabCiAllowedAgentsProject ciAllowedAgentsProject() {
        return GitLabCiAllowedAgentsProjectBuilder.builder()
                .id(3_000_000_000L)
                .groups(List.of(ciAllowedAgentsProjectGroup()))
                .build();
    }

    public static GitLabCiAllowedAgentsProjectGroup ciAllowedAgentsProjectGroup() {
        return GitLabCiAllowedAgentsProjectGroupBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitLabCiAllowedAgentsUser ciAllowedAgentsUser() {
        return GitLabCiAllowedAgentsUserBuilder.builder()
                .id(3_000_000_000L)
                .username("root")
                .rolesInProject(List.of("guest"))
                .build();
    }

    public static GitLabCiJobRequestArtifacts ciJobRequestArtifacts() {
        return GitLabCiJobRequestArtifactsBuilder.builder()
                .name("name")
                .untracked(true)
                .paths(List.of("path"))
                .exclude(List.of("exclude"))
                .when("when")
                .expireIn("expire_in")
                .artifactType("artifact_type")
                .artifactFormat("artifact_format")
                .build();
    }

    public static GitLabCiJobRequestCache ciJobRequestCache() {
        return GitLabCiJobRequestCacheBuilder.builder()
                .key("key")
                .untracked(true)
                .paths(List.of("path"))
                .policy("policy")
                .when("when")
                .fallbackKeys(List.of("fallback_key"))
                .build();
    }

    public static GitLabCiJobRequestCredentials ciJobRequestCredentials() {
        return GitLabCiJobRequestCredentialsBuilder.builder()
                .type("type")
                .url("url")
                .username("username")
                .password("password")
                .build();
    }

    public static GitLabCiJobRequestDependency ciJobRequestDependency() {
        return GitLabCiJobRequestDependencyBuilder.builder()
                .id(3_000_000_000L)
                .name("build")
                .token("glcbt-64_abc")
                .artifactsFile(CommonCatalogFixtures.ciJobArtifactFile())
                .build();
    }

    public static GitLabCiJobRequestGitInfo ciJobRequestGitInfo() {
        return GitLabCiJobRequestGitInfoBuilder.builder()
                .repoUrl("repo_url")
                .ref("ref")
                .sha("sha")
                .beforeSha("before_sha")
                .refType("ref_type")
                .refspecs(List.of("refspec"))
                .depth("depth")
                .repoObjectFormat("repo_object_format")
                .isProtected(true)
                .build();
    }

    public static GitLabCiJobRequestHook ciJobRequestHook() {
        return GitLabCiJobRequestHookBuilder.builder()
                .name("name")
                .script(List.of("script"))
                .build();
    }

    public static GitLabCiJobRequestImage ciJobRequestImage() {
        return GitLabCiJobRequestImageBuilder.builder()
                .name("name")
                .entrypoint(List.of("entrypoint"))
                .ports(List.of(ciJobRequestPort()))
                .executorOpts("executor_opts")
                .pullPolicy(List.of("pull_policy"))
                .build();
    }

    public static GitLabCiJobRequestJobInfo ciJobRequestJobInfo() {
        return GitLabCiJobRequestJobInfoBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .stage("stage")
                .tagList(List.of("docker"))
                .retry(ciJobRequestRetry())
                .interruptible(true)
                .allowFailure(true)
                .pipelineId(3_000_000_000L)
                .projectId(3_000_000_000L)
                .projectName("project_name")
                .projectFullPath("project_full_path")
                .namespaceId(3_000_000_000L)
                .rootNamespaceId(3_000_000_000L)
                .organizationId(3_000_000_000L)
                .instanceId("instance_id")
                .instanceUuid("instance_uuid")
                .userId(3_000_000_000L)
                .scopedUserId(3_000_000_000L)
                .timeInQueueSeconds(1)
                .projectJobsRunningOnInstanceRunnersCount("project_jobs_running_on_instance_runners_count")
                .queueSize(3_000_000_000L)
                .queueDepth(1)
                .build();
    }

    public static GitLabCiJobRequestPort ciJobRequestPort() {
        return GitLabCiJobRequestPortBuilder.builder()
                .number(1)
                .protocol("protocol")
                .name("name")
                .build();
    }

    public static GitLabCiJobRequestResponse ciJobRequestResponse() {
        return GitLabCiJobRequestResponseBuilder.builder()
                .id(3_000_000_000L)
                .token("token")
                .jobScopedRunnerToken("job_scoped_runner_token")
                .allowGitFetch(true)
                .jobInfo(ciJobRequestJobInfo())
                .gitInfo(ciJobRequestGitInfo())
                .runnerInfo(ciJobRequestRunnerInfo())
                .inputs(List.of(Map.of("key", "value")))
                .variables(List.of(Map.of("key", "value")))
                .steps(List.of(ciJobRequestStep()))
                .hooks(List.of(ciJobRequestHook()))
                .image(ciJobRequestImage())
                .services(List.of(ciJobRequestService()))
                .artifacts(List.of(ciJobRequestArtifacts()))
                .cache(List.of(ciJobRequestCache()))
                .credentials(List.of(ciJobRequestCredentials()))
                .features("features")
                .dependencies(List.of(ciJobRequestDependency()))
                .run("run")
                .suspendOptions("suspend_options")
                .secrets("secrets")
                .policyOptions("policy_options")
                .build();
    }

    public static GitLabCiJobRequestRetry ciJobRequestRetry() {
        return GitLabCiJobRequestRetryBuilder.builder()
                .count(1)
                .max(1)
                .when(List.of("runner_system_failure"))
                .exitCodes(List.of(1))
                .build();
    }

    public static GitLabCiJobRequestRunnerInfo ciJobRequestRunnerInfo() {
        return GitLabCiJobRequestRunnerInfoBuilder.builder()
                .uuid("uuid")
                .timeout("timeout")
                .runnerSessionUrl("runner_session_url")
                .build();
    }

    public static GitLabCiJobRequestService ciJobRequestService() {
        return GitLabCiJobRequestServiceBuilder.builder()
                .name("name")
                .entrypoint(List.of("entrypoint"))
                .ports(List.of(ciJobRequestPort()))
                .executorOpts("executor_opts")
                .pullPolicy(List.of("pull_policy"))
                .alias("alias")
                .command(List.of("command"))
                .variables(List.of(Map.of("key", "value")))
                .build();
    }

    public static GitLabCiJobRequestStep ciJobRequestStep() {
        return GitLabCiJobRequestStepBuilder.builder()
                .name("name")
                .script(List.of("script"))
                .timeout(1)
                .when("when")
                .allowFailure(true)
                .build();
    }

    public static GitLabCiRuntimeEnvironmentKey ciRuntimeEnvironmentKey() {
        return GitLabCiRuntimeEnvironmentKeyBuilder.builder()
                .runtimeEnvironmentKey("42/s_machineid/data")
                .build();
    }

    public static GitLabClusterAgentsAuthorizationsCiAccess clusterAgentsAuthorizationsCiAccess() {
        return GitLabClusterAgentsAuthorizationsCiAccessBuilder.builder()
                .id(3_000_000_000L)
                .configProject(CommonCatalogFixtures.projectIdentity())
                .configuration(Map.of("key", "value"))
                .build();
    }

    public static GitLabInstanceJobsAuthorizeArtifactPayload instanceJobsAuthorizeArtifactPayload() {
        return GitLabInstanceJobsAuthorizeArtifactPayloadBuilder.builder()
                .token("token")
                .filesize(1)
                .artifactType(GitLabInstanceJobsAuthorizeArtifactType.ARCHIVE)
                .build();
    }

    public static GitLabInstanceJobsGetArtifactsFilter instanceJobsGetArtifactsFilter() {
        return GitLabInstanceJobsGetArtifactsFilterBuilder.builder()
                .token("token")
                .directDownload(true)
                .downloadMode(GitLabInstanceJobsGetArtifactsDownloadMode.PROXY)
                .build();
    }

    public static GitLabInstanceJobsGetRuntimeEnvironmentKeyFilter instanceJobsGetRuntimeEnvironmentKeyFilter() {
        return GitLabInstanceJobsGetRuntimeEnvironmentKeyFilterBuilder.builder()
                .token("token")
                .build();
    }

    public static GitLabInstanceJobsRequestInfo instanceJobsRequestInfo() {
        return GitLabInstanceJobsRequestInfoBuilder.builder()
                .name("name")
                .version("version")
                .revision("revision")
                .platform("platform")
                .architecture("architecture")
                .executor("executor")
                .features(Map.of("key", "value"))
                .config(instanceJobsRequestInfoConfig())
                .labels(Map.of("key", "value"))
                .build();
    }

    public static GitLabInstanceJobsRequestInfoConfig instanceJobsRequestInfoConfig() {
        return GitLabInstanceJobsRequestInfoConfigBuilder.builder().gpus("gpus").build();
    }

    public static GitLabInstanceJobsRequestPayload instanceJobsRequestPayload() {
        return GitLabInstanceJobsRequestPayloadBuilder.builder()
                .token("token")
                .systemId("system_id")
                .lastUpdate("last_update")
                .info(instanceJobsRequestInfo())
                .session(instanceJobsRequestSession())
                .build();
    }

    public static GitLabInstanceJobsRequestSession instanceJobsRequestSession() {
        return GitLabInstanceJobsRequestSessionBuilder.builder()
                .url("url")
                .certificate("certificate")
                .authorization("authorization")
                .build();
    }

    public static GitLabInstanceJobsTracePayload instanceJobsTracePayload() {
        return GitLabInstanceJobsTracePayloadBuilder.builder()
                .token("token")
                .debugTrace(true)
                .build();
    }

    public static GitLabInstanceJobsUpdateOutput instanceJobsUpdateOutput() {
        return GitLabInstanceJobsUpdateOutputBuilder.builder()
                .checksum("checksum")
                .bytesize(1)
                .build();
    }

    public static GitLabInstanceJobsUpdatePayload instanceJobsUpdatePayload() {
        return GitLabInstanceJobsUpdatePayloadBuilder.builder()
                .token("token")
                .state("state")
                .checksum("checksum")
                .failureReason("failure_reason")
                .output(instanceJobsUpdateOutput())
                .exitCode(1)
                .runtimeEnvironmentKey("runtime_environment_key")
                .build();
    }

    public static GitLabProjectJobsCallArtifactsRawFilter projectJobsCallArtifactsRawFilter() {
        return GitLabProjectJobsCallArtifactsRawFilterBuilder.builder()
                .job("job")
                .jobToken("job_token")
                .searchRecentSuccessfulPipelines(true)
                .build();
    }

    public static GitLabProjectJobsCancelPayload projectJobsCancelPayload() {
        return GitLabProjectJobsCancelPayloadBuilder.builder().force(true).build();
    }

    public static GitLabProjectJobsGetArtifactsDownloadFilter projectJobsGetArtifactsDownloadFilter() {
        return GitLabProjectJobsGetArtifactsDownloadFilterBuilder.builder()
                .job("job")
                .jobToken("job_token")
                .searchRecentSuccessfulPipelines(true)
                .downloadMode(GitLabProjectJobsGetArtifactsDownloadMode.PROXY)
                .build();
    }

    public static GitLabProjectJobsGetTraceFilter projectJobsGetTraceFilter() {
        return GitLabProjectJobsGetTraceFilterBuilder.builder()
                .byteOffset(1)
                .byteLimit(1)
                .build();
    }

    public static GitLabProjectJobsListJobsFilter projectJobsListJobsFilter() {
        return GitLabProjectJobsListJobsFilterBuilder.builder()
                .scope(List.of(GitLabJobStatus.CREATED))
                .ref("ref")
                .build();
    }

    public static GitLabProjectJobsListPipelinesJobsFilter projectJobsListPipelinesJobsFilter() {
        return GitLabProjectJobsListPipelinesJobsFilterBuilder.builder()
                .includeRetried(true)
                .scope(List.of("created"))
                .build();
    }

    public static GitLabProjectJobsPlayJobVariablesAttribute projectJobsPlayJobVariablesAttribute() {
        return GitLabProjectJobsPlayJobVariablesAttributeBuilder.builder()
                .key("foo")
                .value("bar")
                .build();
    }

    public static GitLabProjectJobsPlayPayload projectJobsPlayPayload() {
        return GitLabProjectJobsPlayPayloadBuilder.builder()
                .jobVariablesAttributes(List.of(projectJobsPlayJobVariablesAttribute()))
                .jobInputs(Map.of("key", "value"))
                .build();
    }

    public static GitLabProjectJobsRetryPayload projectJobsRetryPayload() {
        return GitLabProjectJobsRetryPayloadBuilder.builder()
                .inputs(Map.of("key", "value"))
                .build();
    }
}
