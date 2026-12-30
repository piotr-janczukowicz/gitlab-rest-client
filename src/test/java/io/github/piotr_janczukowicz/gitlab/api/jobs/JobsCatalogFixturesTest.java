package io.github.piotr_janczukowicz.gitlab.api.jobs;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class JobsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCiAllowedAgentsIsCopied() {
        final GitLabCiAllowedAgents fixture = JobsCatalogFixtures.ciAllowedAgents();

        assertThat(GitLabCiAllowedAgentsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiAllowedAgentsEnvironmentIsCopied() {
        final GitLabCiAllowedAgentsEnvironment fixture = JobsCatalogFixtures.ciAllowedAgentsEnvironment();

        assertThat(GitLabCiAllowedAgentsEnvironmentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiAllowedAgentsJobIsCopied() {
        final GitLabCiAllowedAgentsJob fixture = JobsCatalogFixtures.ciAllowedAgentsJob();

        assertThat(GitLabCiAllowedAgentsJobBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiAllowedAgentsPipelineIsCopied() {
        final GitLabCiAllowedAgentsPipeline fixture = JobsCatalogFixtures.ciAllowedAgentsPipeline();

        assertThat(GitLabCiAllowedAgentsPipelineBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiAllowedAgentsProjectIsCopied() {
        final GitLabCiAllowedAgentsProject fixture = JobsCatalogFixtures.ciAllowedAgentsProject();

        assertThat(GitLabCiAllowedAgentsProjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiAllowedAgentsProjectGroupIsCopied() {
        final GitLabCiAllowedAgentsProjectGroup fixture = JobsCatalogFixtures.ciAllowedAgentsProjectGroup();

        assertThat(GitLabCiAllowedAgentsProjectGroupBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiAllowedAgentsUserIsCopied() {
        final GitLabCiAllowedAgentsUser fixture = JobsCatalogFixtures.ciAllowedAgentsUser();

        assertThat(GitLabCiAllowedAgentsUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobRequestArtifactsIsCopied() {
        final GitLabCiJobRequestArtifacts fixture = JobsCatalogFixtures.ciJobRequestArtifacts();

        assertThat(GitLabCiJobRequestArtifactsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobRequestCacheIsCopied() {
        final GitLabCiJobRequestCache fixture = JobsCatalogFixtures.ciJobRequestCache();

        assertThat(GitLabCiJobRequestCacheBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobRequestCredentialsIsCopied() {
        final GitLabCiJobRequestCredentials fixture = JobsCatalogFixtures.ciJobRequestCredentials();

        assertThat(GitLabCiJobRequestCredentialsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobRequestDependencyIsCopied() {
        final GitLabCiJobRequestDependency fixture = JobsCatalogFixtures.ciJobRequestDependency();

        assertThat(GitLabCiJobRequestDependencyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobRequestGitInfoIsCopied() {
        final GitLabCiJobRequestGitInfo fixture = JobsCatalogFixtures.ciJobRequestGitInfo();

        assertThat(GitLabCiJobRequestGitInfoBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobRequestHookIsCopied() {
        final GitLabCiJobRequestHook fixture = JobsCatalogFixtures.ciJobRequestHook();

        assertThat(GitLabCiJobRequestHookBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobRequestImageIsCopied() {
        final GitLabCiJobRequestImage fixture = JobsCatalogFixtures.ciJobRequestImage();

        assertThat(GitLabCiJobRequestImageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobRequestJobInfoIsCopied() {
        final GitLabCiJobRequestJobInfo fixture = JobsCatalogFixtures.ciJobRequestJobInfo();

        assertThat(GitLabCiJobRequestJobInfoBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobRequestPortIsCopied() {
        final GitLabCiJobRequestPort fixture = JobsCatalogFixtures.ciJobRequestPort();

        assertThat(GitLabCiJobRequestPortBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobRequestResponseIsCopied() {
        final GitLabCiJobRequestResponse fixture = JobsCatalogFixtures.ciJobRequestResponse();

        assertThat(GitLabCiJobRequestResponseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobRequestRetryIsCopied() {
        final GitLabCiJobRequestRetry fixture = JobsCatalogFixtures.ciJobRequestRetry();

        assertThat(GitLabCiJobRequestRetryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobRequestRunnerInfoIsCopied() {
        final GitLabCiJobRequestRunnerInfo fixture = JobsCatalogFixtures.ciJobRequestRunnerInfo();

        assertThat(GitLabCiJobRequestRunnerInfoBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobRequestServiceIsCopied() {
        final GitLabCiJobRequestService fixture = JobsCatalogFixtures.ciJobRequestService();

        assertThat(GitLabCiJobRequestServiceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobRequestStepIsCopied() {
        final GitLabCiJobRequestStep fixture = JobsCatalogFixtures.ciJobRequestStep();

        assertThat(GitLabCiJobRequestStepBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiRuntimeEnvironmentKeyIsCopied() {
        final GitLabCiRuntimeEnvironmentKey fixture = JobsCatalogFixtures.ciRuntimeEnvironmentKey();

        assertThat(GitLabCiRuntimeEnvironmentKeyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenClusterAgentsAuthorizationsCiAccessIsCopied() {
        final GitLabClusterAgentsAuthorizationsCiAccess fixture =
                JobsCatalogFixtures.clusterAgentsAuthorizationsCiAccess();

        assertThat(GitLabClusterAgentsAuthorizationsCiAccessBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceJobsAuthorizeArtifactPayloadIsCopied() {
        final GitLabInstanceJobsAuthorizeArtifactPayload fixture =
                JobsCatalogFixtures.instanceJobsAuthorizeArtifactPayload();

        assertThat(GitLabInstanceJobsAuthorizeArtifactPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceJobsGetArtifactsFilterIsCopied() {
        final GitLabInstanceJobsGetArtifactsFilter fixture = JobsCatalogFixtures.instanceJobsGetArtifactsFilter();

        assertThat(GitLabInstanceJobsGetArtifactsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceJobsGetRuntimeEnvironmentKeyFilterIsCopied() {
        final GitLabInstanceJobsGetRuntimeEnvironmentKeyFilter fixture =
                JobsCatalogFixtures.instanceJobsGetRuntimeEnvironmentKeyFilter();

        assertThat(GitLabInstanceJobsGetRuntimeEnvironmentKeyFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceJobsRequestInfoIsCopied() {
        final GitLabInstanceJobsRequestInfo fixture = JobsCatalogFixtures.instanceJobsRequestInfo();

        assertThat(GitLabInstanceJobsRequestInfoBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceJobsRequestInfoConfigIsCopied() {
        final GitLabInstanceJobsRequestInfoConfig fixture = JobsCatalogFixtures.instanceJobsRequestInfoConfig();

        assertThat(GitLabInstanceJobsRequestInfoConfigBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceJobsRequestPayloadIsCopied() {
        final GitLabInstanceJobsRequestPayload fixture = JobsCatalogFixtures.instanceJobsRequestPayload();

        assertThat(GitLabInstanceJobsRequestPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceJobsRequestSessionIsCopied() {
        final GitLabInstanceJobsRequestSession fixture = JobsCatalogFixtures.instanceJobsRequestSession();

        assertThat(GitLabInstanceJobsRequestSessionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceJobsTracePayloadIsCopied() {
        final GitLabInstanceJobsTracePayload fixture = JobsCatalogFixtures.instanceJobsTracePayload();

        assertThat(GitLabInstanceJobsTracePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceJobsUpdateOutputIsCopied() {
        final GitLabInstanceJobsUpdateOutput fixture = JobsCatalogFixtures.instanceJobsUpdateOutput();

        assertThat(GitLabInstanceJobsUpdateOutputBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceJobsUpdatePayloadIsCopied() {
        final GitLabInstanceJobsUpdatePayload fixture = JobsCatalogFixtures.instanceJobsUpdatePayload();

        assertThat(GitLabInstanceJobsUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectJobsCallArtifactsRawFilterIsCopied() {
        final GitLabProjectJobsCallArtifactsRawFilter fixture = JobsCatalogFixtures.projectJobsCallArtifactsRawFilter();

        assertThat(GitLabProjectJobsCallArtifactsRawFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectJobsCancelPayloadIsCopied() {
        final GitLabProjectJobsCancelPayload fixture = JobsCatalogFixtures.projectJobsCancelPayload();

        assertThat(GitLabProjectJobsCancelPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectJobsGetArtifactsDownloadFilterIsCopied() {
        final GitLabProjectJobsGetArtifactsDownloadFilter fixture =
                JobsCatalogFixtures.projectJobsGetArtifactsDownloadFilter();

        assertThat(GitLabProjectJobsGetArtifactsDownloadFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectJobsGetTraceFilterIsCopied() {
        final GitLabProjectJobsGetTraceFilter fixture = JobsCatalogFixtures.projectJobsGetTraceFilter();

        assertThat(GitLabProjectJobsGetTraceFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectJobsListJobsFilterIsCopied() {
        final GitLabProjectJobsListJobsFilter fixture = JobsCatalogFixtures.projectJobsListJobsFilter();

        assertThat(GitLabProjectJobsListJobsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectJobsListPipelinesJobsFilterIsCopied() {
        final GitLabProjectJobsListPipelinesJobsFilter fixture =
                JobsCatalogFixtures.projectJobsListPipelinesJobsFilter();

        assertThat(GitLabProjectJobsListPipelinesJobsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectJobsPlayJobVariablesAttributeIsCopied() {
        final GitLabProjectJobsPlayJobVariablesAttribute fixture =
                JobsCatalogFixtures.projectJobsPlayJobVariablesAttribute();

        assertThat(GitLabProjectJobsPlayJobVariablesAttributeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectJobsPlayPayloadIsCopied() {
        final GitLabProjectJobsPlayPayload fixture = JobsCatalogFixtures.projectJobsPlayPayload();

        assertThat(GitLabProjectJobsPlayPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectJobsRetryPayloadIsCopied() {
        final GitLabProjectJobsRetryPayload fixture = JobsCatalogFixtures.projectJobsRetryPayload();

        assertThat(GitLabProjectJobsRetryPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
