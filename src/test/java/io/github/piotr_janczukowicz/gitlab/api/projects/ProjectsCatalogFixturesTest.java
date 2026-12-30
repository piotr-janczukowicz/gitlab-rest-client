package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAiExternalAgentsIdentityIsCopied() {
        final GitLabAiExternalAgentsIdentity fixture = ProjectsCatalogFixtures.aiExternalAgentsIdentity();

        assertThat(GitLabAiExternalAgentsIdentityBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiExternalAgentsSessionIsCopied() {
        final GitLabAiExternalAgentsSession fixture = ProjectsCatalogFixtures.aiExternalAgentsSession();

        assertThat(GitLabAiExternalAgentsSessionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAnalyticsDeploymentFrequencyIsCopied() {
        final GitLabAnalyticsDeploymentFrequency fixture = ProjectsCatalogFixtures.analyticsDeploymentFrequency();

        assertThat(GitLabAnalyticsDeploymentFrequencyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiCatalogResourcesVersionIsCopied() {
        final GitLabCiCatalogResourcesVersion fixture = ProjectsCatalogFixtures.ciCatalogResourcesVersion();

        assertThat(GitLabCiCatalogResourcesVersionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAccessIsCopied() {
        final GitLabGroupAccess fixture = ProjectsCatalogFixtures.groupAccess();

        assertThat(GitLabGroupAccessBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManagedLicenseIsCopied() {
        final GitLabManagedLicense fixture = ProjectsCatalogFixtures.managedLicense();

        assertThat(GitLabManagedLicenseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlMlflowArtifactsArtifactIsCopied() {
        final GitLabMlMlflowArtifactsArtifact fixture = ProjectsCatalogFixtures.mlMlflowArtifactsArtifact();

        assertThat(GitLabMlMlflowArtifactsArtifactBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlMlflowArtifactsArtifactsListIsCopied() {
        final GitLabMlMlflowArtifactsArtifactsList fixture = ProjectsCatalogFixtures.mlMlflowArtifactsArtifactsList();

        assertThat(GitLabMlMlflowArtifactsArtifactsListBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlMlflowExperimentIsCopied() {
        final GitLabMlMlflowExperiment fixture = ProjectsCatalogFixtures.mlMlflowExperiment();

        assertThat(GitLabMlMlflowExperimentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlMlflowGetDownloadIsCopied() {
        final GitLabMlMlflowGetDownload fixture = ProjectsCatalogFixtures.mlMlflowGetDownload();

        assertThat(GitLabMlMlflowGetDownloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlMlflowGetExperimentIsCopied() {
        final GitLabMlMlflowGetExperiment fixture = ProjectsCatalogFixtures.mlMlflowGetExperiment();

        assertThat(GitLabMlMlflowGetExperimentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlMlflowGetLatestVersionsIsCopied() {
        final GitLabMlMlflowGetLatestVersions fixture = ProjectsCatalogFixtures.mlMlflowGetLatestVersions();

        assertThat(GitLabMlMlflowGetLatestVersionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlMlflowGetMetricHistoryIsCopied() {
        final GitLabMlMlflowGetMetricHistory fixture = ProjectsCatalogFixtures.mlMlflowGetMetricHistory();

        assertThat(GitLabMlMlflowGetMetricHistoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlMlflowGetModelVersionIsCopied() {
        final GitLabMlMlflowGetModelVersion fixture = ProjectsCatalogFixtures.mlMlflowGetModelVersion();

        assertThat(GitLabMlMlflowGetModelVersionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlMlflowGetRegisteredModelIsCopied() {
        final GitLabMlMlflowGetRegisteredModel fixture = ProjectsCatalogFixtures.mlMlflowGetRegisteredModel();

        assertThat(GitLabMlMlflowGetRegisteredModelBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlMlflowGetRunIsCopied() {
        final GitLabMlMlflowGetRun fixture = ProjectsCatalogFixtures.mlMlflowGetRun();

        assertThat(GitLabMlMlflowGetRunBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlMlflowKeyValueIsCopied() {
        final GitLabMlMlflowKeyValue fixture = ProjectsCatalogFixtures.mlMlflowKeyValue();

        assertThat(GitLabMlMlflowKeyValueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlMlflowListExperimentIsCopied() {
        final GitLabMlMlflowListExperiment fixture = ProjectsCatalogFixtures.mlMlflowListExperiment();

        assertThat(GitLabMlMlflowListExperimentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlMlflowListRegisteredModelsIsCopied() {
        final GitLabMlMlflowListRegisteredModels fixture = ProjectsCatalogFixtures.mlMlflowListRegisteredModels();

        assertThat(GitLabMlMlflowListRegisteredModelsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlMlflowMetricIsCopied() {
        final GitLabMlMlflowMetric fixture = ProjectsCatalogFixtures.mlMlflowMetric();

        assertThat(GitLabMlMlflowMetricBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlMlflowModelVersionIsCopied() {
        final GitLabMlMlflowModelVersion fixture = ProjectsCatalogFixtures.mlMlflowModelVersion();

        assertThat(GitLabMlMlflowModelVersionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlMlflowNewExperimentIsCopied() {
        final GitLabMlMlflowNewExperiment fixture = ProjectsCatalogFixtures.mlMlflowNewExperiment();

        assertThat(GitLabMlMlflowNewExperimentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlMlflowRegisteredModelIsCopied() {
        final GitLabMlMlflowRegisteredModel fixture = ProjectsCatalogFixtures.mlMlflowRegisteredModel();

        assertThat(GitLabMlMlflowRegisteredModelBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlMlflowRunIsCopied() {
        final GitLabMlMlflowRun fixture = ProjectsCatalogFixtures.mlMlflowRun();

        assertThat(GitLabMlMlflowRunBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlMlflowRunDataIsCopied() {
        final GitLabMlMlflowRunData fixture = ProjectsCatalogFixtures.mlMlflowRunData();

        assertThat(GitLabMlMlflowRunDataBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlMlflowRunInfoIsCopied() {
        final GitLabMlMlflowRunInfo fixture = ProjectsCatalogFixtures.mlMlflowRunInfo();

        assertThat(GitLabMlMlflowRunInfoBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlMlflowSearchExperimentsIsCopied() {
        final GitLabMlMlflowSearchExperiments fixture = ProjectsCatalogFixtures.mlMlflowSearchExperiments();

        assertThat(GitLabMlMlflowSearchExperimentsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlMlflowSearchRunsIsCopied() {
        final GitLabMlMlflowSearchRuns fixture = ProjectsCatalogFixtures.mlMlflowSearchRuns();

        assertThat(GitLabMlMlflowSearchRunsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMlMlflowUpdateRunIsCopied() {
        final GitLabMlMlflowUpdateRun fixture = ProjectsCatalogFixtures.mlMlflowUpdateRun();

        assertThat(GitLabMlMlflowUpdateRunBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAccessIsCopied() {
        final GitLabProjectAccess fixture = ProjectsCatalogFixtures.projectAccess();

        assertThat(GitLabProjectAccessBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectApprovalRuleIsCopied() {
        final GitLabProjectApprovalRule fixture = ProjectsCatalogFixtures.projectApprovalRule();

        assertThat(GitLabProjectApprovalRuleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectApprovalSettingRuleIsCopied() {
        final GitLabProjectApprovalSettingRule fixture = ProjectsCatalogFixtures.projectApprovalSettingRule();

        assertThat(GitLabProjectApprovalSettingRuleBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectApprovalSettingsIsCopied() {
        final GitLabProjectApprovalSettings fixture = ProjectsCatalogFixtures.projectApprovalSettings();

        assertThat(GitLabProjectApprovalSettingsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCreateAiAgentAuditEventIsCopied() {
        final GitLabProjectCreateAiAgentAuditEvent fixture = ProjectsCatalogFixtures.projectCreateAiAgentAuditEvent();

        assertThat(GitLabProjectCreateAiAgentAuditEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCreateAiAgentAuditEventPayloadIsCopied() {
        final GitLabProjectCreateAiAgentAuditEventPayload fixture =
                ProjectsCatalogFixtures.projectCreateAiAgentAuditEventPayload();

        assertThat(GitLabProjectCreateAiAgentAuditEventPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCreateAiAgentIdentityPayloadIsCopied() {
        final GitLabProjectCreateAiAgentIdentityPayload fixture =
                ProjectsCatalogFixtures.projectCreateAiAgentIdentityPayload();

        assertThat(GitLabProjectCreateAiAgentIdentityPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCreateAiAgentSessionPayloadIsCopied() {
        final GitLabProjectCreateAiAgentSessionPayload fixture =
                ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload();

        assertThat(GitLabProjectCreateAiAgentSessionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCreateApprovalRulePayloadIsCopied() {
        final GitLabProjectCreateApprovalRulePayload fixture =
                ProjectsCatalogFixtures.projectCreateApprovalRulePayload();

        assertThat(GitLabProjectCreateApprovalRulePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCreateApprovalSettingsRulePayloadIsCopied() {
        final GitLabProjectCreateApprovalSettingsRulePayload fixture =
                ProjectsCatalogFixtures.projectCreateApprovalSettingsRulePayload();

        assertThat(GitLabProjectCreateApprovalSettingsRulePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCreateContainerExpirationPolicyAttributesIsCopied() {
        final GitLabProjectCreateContainerExpirationPolicyAttributes fixture =
                ProjectsCatalogFixtures.projectCreateContainerExpirationPolicyAttributes();

        assertThat(GitLabProjectCreateContainerExpirationPolicyAttributesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCreateDependencyListExportPayloadIsCopied() {
        final GitLabProjectCreateDependencyListExportPayload fixture =
                ProjectsCatalogFixtures.projectCreateDependencyListExportPayload();

        assertThat(GitLabProjectCreateDependencyListExportPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCreateManagedLicensePayloadIsCopied() {
        final GitLabProjectCreateManagedLicensePayload fixture =
                ProjectsCatalogFixtures.projectCreateManagedLicensePayload();

        assertThat(GitLabProjectCreateManagedLicensePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCreateMlMlflowApiMlflowExperimentPayloadIsCopied() {
        final GitLabProjectCreateMlMlflowApiMlflowExperimentPayload fixture =
                ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowExperimentPayload();

        assertThat(GitLabProjectCreateMlMlflowApiMlflowExperimentPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCreateMlMlflowApiMlflowExperimentTagIsCopied() {
        final GitLabProjectCreateMlMlflowApiMlflowExperimentTag fixture =
                ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowExperimentTag();

        assertThat(GitLabProjectCreateMlMlflowApiMlflowExperimentTagBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCreateMlMlflowApiMlflowModelVersionPayloadIsCopied() {
        final GitLabProjectCreateMlMlflowApiMlflowModelVersionPayload fixture =
                ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowModelVersionPayload();

        assertThat(GitLabProjectCreateMlMlflowApiMlflowModelVersionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCreateMlMlflowApiMlflowModelVersionTagIsCopied() {
        final GitLabProjectCreateMlMlflowApiMlflowModelVersionTag fixture =
                ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowModelVersionTag();

        assertThat(GitLabProjectCreateMlMlflowApiMlflowModelVersionTagBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCreateMlMlflowApiMlflowRegisteredModelPayloadIsCopied() {
        final GitLabProjectCreateMlMlflowApiMlflowRegisteredModelPayload fixture =
                ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRegisteredModelPayload();

        assertThat(GitLabProjectCreateMlMlflowApiMlflowRegisteredModelPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCreateMlMlflowApiMlflowRegisteredModelTagIsCopied() {
        final GitLabProjectCreateMlMlflowApiMlflowRegisteredModelTag fixture =
                ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRegisteredModelTag();

        assertThat(GitLabProjectCreateMlMlflowApiMlflowRegisteredModelTagBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCreateMlMlflowApiMlflowRunPayloadIsCopied() {
        final GitLabProjectCreateMlMlflowApiMlflowRunPayload fixture =
                ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRunPayload();

        assertThat(GitLabProjectCreateMlMlflowApiMlflowRunPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCreateMlMlflowApiMlflowRunTagIsCopied() {
        final GitLabProjectCreateMlMlflowApiMlflowRunTag fixture =
                ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRunTag();

        assertThat(GitLabProjectCreateMlMlflowApiMlflowRunTagBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCreatePayloadIsCopied() {
        final GitLabProjectCreatePayload fixture = ProjectsCatalogFixtures.projectCreatePayload();

        assertThat(GitLabProjectCreatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCreateRepositoryStorageMovePayloadIsCopied() {
        final GitLabProjectCreateRepositoryStorageMovePayload fixture =
                ProjectsCatalogFixtures.projectCreateRepositoryStorageMovePayload();

        assertThat(GitLabProjectCreateRepositoryStorageMovePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCreateSecurityScansSastPayloadIsCopied() {
        final GitLabProjectCreateSecurityScansSastPayload fixture =
                ProjectsCatalogFixtures.projectCreateSecurityScansSastPayload();

        assertThat(GitLabProjectCreateSecurityScansSastPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCreateUserContainerExpirationPolicyAttributesIsCopied() {
        final GitLabProjectCreateUserContainerExpirationPolicyAttributes fixture =
                ProjectsCatalogFixtures.projectCreateUserContainerExpirationPolicyAttributes();

        assertThat(GitLabProjectCreateUserContainerExpirationPolicyAttributesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCreateUserPayloadIsCopied() {
        final GitLabProjectCreateUserPayload fixture = ProjectsCatalogFixtures.projectCreateUserPayload();

        assertThat(GitLabProjectCreateUserPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDeleteMlMlflowApiMlflowExperimentPayloadIsCopied() {
        final GitLabProjectDeleteMlMlflowApiMlflowExperimentPayload fixture =
                ProjectsCatalogFixtures.projectDeleteMlMlflowApiMlflowExperimentPayload();

        assertThat(GitLabProjectDeleteMlMlflowApiMlflowExperimentPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDeleteMlMlflowApiMlflowRegisteredModelsDeleteFilterIsCopied() {
        final GitLabProjectDeleteMlMlflowApiMlflowRegisteredModelsDeleteFilter fixture =
                ProjectsCatalogFixtures.projectDeleteMlMlflowApiMlflowRegisteredModelsDeleteFilter();

        assertThat(GitLabProjectDeleteMlMlflowApiMlflowRegisteredModelsDeleteFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDeleteMlMlflowApiMlflowRunPayloadIsCopied() {
        final GitLabProjectDeleteMlMlflowApiMlflowRunPayload fixture =
                ProjectsCatalogFixtures.projectDeleteMlMlflowApiMlflowRunPayload();

        assertThat(GitLabProjectDeleteMlMlflowApiMlflowRunPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectGetApprovalSettingsFilterIsCopied() {
        final GitLabProjectGetApprovalSettingsFilter fixture =
                ProjectsCatalogFixtures.projectGetApprovalSettingsFilter();

        assertThat(GitLabProjectGetApprovalSettingsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectGetFilterIsCopied() {
        final GitLabProjectGetFilter fixture = ProjectsCatalogFixtures.projectGetFilter();

        assertThat(GitLabProjectGetFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectGetMlMlflowApiMlflowArtifactsArtifactsFilterIsCopied() {
        final GitLabProjectGetMlMlflowApiMlflowArtifactsArtifactsFilter fixture =
                ProjectsCatalogFixtures.projectGetMlMlflowApiMlflowArtifactsArtifactsFilter();

        assertThat(GitLabProjectGetMlMlflowApiMlflowArtifactsArtifactsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectGetMlMlflowApiMlflowExperimentsGetByNameFilterIsCopied() {
        final GitLabProjectGetMlMlflowApiMlflowExperimentsGetByNameFilter fixture =
                ProjectsCatalogFixtures.projectGetMlMlflowApiMlflowExperimentsGetByNameFilter();

        assertThat(GitLabProjectGetMlMlflowApiMlflowExperimentsGetByNameFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectGetMlMlflowApiMlflowExperimentsGetFilterIsCopied() {
        final GitLabProjectGetMlMlflowApiMlflowExperimentsGetFilter fixture =
                ProjectsCatalogFixtures.projectGetMlMlflowApiMlflowExperimentsGetFilter();

        assertThat(GitLabProjectGetMlMlflowApiMlflowExperimentsGetFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectGetMlMlflowApiMlflowExperimentsListFilterIsCopied() {
        final GitLabProjectGetMlMlflowApiMlflowExperimentsListFilter fixture =
                ProjectsCatalogFixtures.projectGetMlMlflowApiMlflowExperimentsListFilter();

        assertThat(GitLabProjectGetMlMlflowApiMlflowExperimentsListFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterIsCopied() {
        final GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilter fixture =
                ProjectsCatalogFixtures.projectGetMlMlflowApiMlflowMetricsGetHistoryFilter();

        assertThat(GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilterIsCopied() {
        final GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilter fixture =
                ProjectsCatalogFixtures.projectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilter();

        assertThat(GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectGetMlMlflowApiMlflowModelVersionsGetFilterIsCopied() {
        final GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilter fixture =
                ProjectsCatalogFixtures.projectGetMlMlflowApiMlflowModelVersionsGetFilter();

        assertThat(GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilterIsCopied() {
        final GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilter fixture =
                ProjectsCatalogFixtures.projectGetMlMlflowApiMlflowRegisteredModelsAliasFilter();

        assertThat(GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectGetMlMlflowApiMlflowRegisteredModelsGetFilterIsCopied() {
        final GitLabProjectGetMlMlflowApiMlflowRegisteredModelsGetFilter fixture =
                ProjectsCatalogFixtures.projectGetMlMlflowApiMlflowRegisteredModelsGetFilter();

        assertThat(GitLabProjectGetMlMlflowApiMlflowRegisteredModelsGetFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilterIsCopied() {
        final GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilter fixture =
                ProjectsCatalogFixtures.projectGetMlMlflowApiMlflowRegisteredModelsSearchFilter();

        assertThat(GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectGetMlMlflowApiMlflowRunsGetFilterIsCopied() {
        final GitLabProjectGetMlMlflowApiMlflowRunsGetFilter fixture =
                ProjectsCatalogFixtures.projectGetMlMlflowApiMlflowRunsGetFilter();

        assertThat(GitLabProjectGetMlMlflowApiMlflowRunsGetFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectGetSnapshotFilterIsCopied() {
        final GitLabProjectGetSnapshotFilter fixture = ProjectsCatalogFixtures.projectGetSnapshotFilter();

        assertThat(GitLabProjectGetSnapshotFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectGroupLinkIsCopied() {
        final GitLabProjectGroupLink fixture = ProjectsCatalogFixtures.projectGroupLink();

        assertThat(GitLabProjectGroupLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectHousekeepingPayloadIsCopied() {
        final GitLabProjectHousekeepingPayload fixture = ProjectsCatalogFixtures.projectHousekeepingPayload();

        assertThat(GitLabProjectHousekeepingPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectListAiAgentIdentitiesFilterIsCopied() {
        final GitLabProjectListAiAgentIdentitiesFilter fixture =
                ProjectsCatalogFixtures.projectListAiAgentIdentitiesFilter();

        assertThat(GitLabProjectListAiAgentIdentitiesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectListAiAgentSessionsFilterIsCopied() {
        final GitLabProjectListAiAgentSessionsFilter fixture =
                ProjectsCatalogFixtures.projectListAiAgentSessionsFilter();

        assertThat(GitLabProjectListAiAgentSessionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectListAnalyticsDeploymentFrequencyFilterIsCopied() {
        final GitLabProjectListAnalyticsDeploymentFrequencyFilter fixture =
                ProjectsCatalogFixtures.projectListAnalyticsDeploymentFrequencyFilter();

        assertThat(GitLabProjectListAnalyticsDeploymentFrequencyFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectListAuditEventsFilterIsCopied() {
        final GitLabProjectListAuditEventsFilter fixture = ProjectsCatalogFixtures.projectListAuditEventsFilter();

        assertThat(GitLabProjectListAuditEventsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectListFilterIsCopied() {
        final GitLabProjectListFilter fixture = ProjectsCatalogFixtures.projectListFilter();

        assertThat(GitLabProjectListFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectListGroupsFilterIsCopied() {
        final GitLabProjectListGroupsFilter fixture = ProjectsCatalogFixtures.projectListGroupsFilter();

        assertThat(GitLabProjectListGroupsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectListInvitedGroupsFilterIsCopied() {
        final GitLabProjectListInvitedGroupsFilter fixture = ProjectsCatalogFixtures.projectListInvitedGroupsFilter();

        assertThat(GitLabProjectListInvitedGroupsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectListShareLocationsFilterIsCopied() {
        final GitLabProjectListShareLocationsFilter fixture = ProjectsCatalogFixtures.projectListShareLocationsFilter();

        assertThat(GitLabProjectListShareLocationsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectListTransferLocationsFilterIsCopied() {
        final GitLabProjectListTransferLocationsFilter fixture =
                ProjectsCatalogFixtures.projectListTransferLocationsFilter();

        assertThat(GitLabProjectListTransferLocationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectListUsersFilterIsCopied() {
        final GitLabProjectListUsersFilter fixture = ProjectsCatalogFixtures.projectListUsersFilter();

        assertThat(GitLabProjectListUsersFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectLogBatchMlMlflowApiMlflowRunMetricIsCopied() {
        final GitLabProjectLogBatchMlMlflowApiMlflowRunMetric fixture =
                ProjectsCatalogFixtures.projectLogBatchMlMlflowApiMlflowRunMetric();

        assertThat(GitLabProjectLogBatchMlMlflowApiMlflowRunMetricBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectLogBatchMlMlflowApiMlflowRunParamIsCopied() {
        final GitLabProjectLogBatchMlMlflowApiMlflowRunParam fixture =
                ProjectsCatalogFixtures.projectLogBatchMlMlflowApiMlflowRunParam();

        assertThat(GitLabProjectLogBatchMlMlflowApiMlflowRunParamBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectLogBatchMlMlflowApiMlflowRunPayloadIsCopied() {
        final GitLabProjectLogBatchMlMlflowApiMlflowRunPayload fixture =
                ProjectsCatalogFixtures.projectLogBatchMlMlflowApiMlflowRunPayload();

        assertThat(GitLabProjectLogBatchMlMlflowApiMlflowRunPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectLogBatchMlMlflowApiMlflowRunTagIsCopied() {
        final GitLabProjectLogBatchMlMlflowApiMlflowRunTag fixture =
                ProjectsCatalogFixtures.projectLogBatchMlMlflowApiMlflowRunTag();

        assertThat(GitLabProjectLogBatchMlMlflowApiMlflowRunTagBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectLogMetricMlMlflowApiMlflowRunPayloadIsCopied() {
        final GitLabProjectLogMetricMlMlflowApiMlflowRunPayload fixture =
                ProjectsCatalogFixtures.projectLogMetricMlMlflowApiMlflowRunPayload();

        assertThat(GitLabProjectLogMetricMlMlflowApiMlflowRunPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectLogParameterMlMlflowApiMlflowRunPayloadIsCopied() {
        final GitLabProjectLogParameterMlMlflowApiMlflowRunPayload fixture =
                ProjectsCatalogFixtures.projectLogParameterMlMlflowApiMlflowRunPayload();

        assertThat(GitLabProjectLogParameterMlMlflowApiMlflowRunPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMlflowRegisteredModelLatestVersionsPayloadIsCopied() {
        final GitLabProjectMlflowRegisteredModelLatestVersionsPayload fixture =
                ProjectsCatalogFixtures.projectMlflowRegisteredModelLatestVersionsPayload();

        assertThat(GitLabProjectMlflowRegisteredModelLatestVersionsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelineRefTriggerPayloadIsCopied() {
        final GitLabProjectPipelineRefTriggerPayload fixture =
                ProjectsCatalogFixtures.projectPipelineRefTriggerPayload();

        assertThat(GitLabProjectPipelineRefTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelineTriggerPayloadIsCopied() {
        final GitLabProjectPipelineTriggerPayload fixture = ProjectsCatalogFixtures.projectPipelineTriggerPayload();

        assertThat(GitLabProjectPipelineTriggerPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPublishCatalogPayloadIsCopied() {
        final GitLabProjectPublishCatalogPayload fixture = ProjectsCatalogFixtures.projectPublishCatalogPayload();

        assertThat(GitLabProjectPublishCatalogPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoryStorageIsCopied() {
        final GitLabProjectRepositoryStorage fixture = ProjectsCatalogFixtures.projectRepositoryStorage();

        assertThat(GitLabProjectRepositoryStorageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSearchMlMlflowApiMlflowExperimentPayloadIsCopied() {
        final GitLabProjectSearchMlMlflowApiMlflowExperimentPayload fixture =
                ProjectsCatalogFixtures.projectSearchMlMlflowApiMlflowExperimentPayload();

        assertThat(GitLabProjectSearchMlMlflowApiMlflowExperimentPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSearchMlMlflowApiMlflowRunPayloadIsCopied() {
        final GitLabProjectSearchMlMlflowApiMlflowRunPayload fixture =
                ProjectsCatalogFixtures.projectSearchMlMlflowApiMlflowRunPayload();

        assertThat(GitLabProjectSearchMlMlflowApiMlflowRunPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSetExperimentTagMlMlflowApiMlflowExperimentPayloadIsCopied() {
        final GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayload fixture =
                ProjectsCatalogFixtures.projectSetExperimentTagMlMlflowApiMlflowExperimentPayload();

        assertThat(GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSetTagMlMlflowApiMlflowRunPayloadIsCopied() {
        final GitLabProjectSetTagMlMlflowApiMlflowRunPayload fixture =
                ProjectsCatalogFixtures.projectSetTagMlMlflowApiMlflowRunPayload();

        assertThat(GitLabProjectSetTagMlMlflowApiMlflowRunPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSharePayloadIsCopied() {
        final GitLabProjectSharePayload fixture = ProjectsCatalogFixtures.projectSharePayload();

        assertThat(GitLabProjectSharePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectStatusComplianceExternalControlPayloadIsCopied() {
        final GitLabProjectStatusComplianceExternalControlPayload fixture =
                ProjectsCatalogFixtures.projectStatusComplianceExternalControlPayload();

        assertThat(GitLabProjectStatusComplianceExternalControlPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectTransferPayloadIsCopied() {
        final GitLabProjectTransferPayload fixture = ProjectsCatalogFixtures.projectTransferPayload();

        assertThat(GitLabProjectTransferPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectUpdateAiAgentSessionPayloadIsCopied() {
        final GitLabProjectUpdateAiAgentSessionPayload fixture =
                ProjectsCatalogFixtures.projectUpdateAiAgentSessionPayload();

        assertThat(GitLabProjectUpdateAiAgentSessionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectUpdateApprovalRulePayloadIsCopied() {
        final GitLabProjectUpdateApprovalRulePayload fixture =
                ProjectsCatalogFixtures.projectUpdateApprovalRulePayload();

        assertThat(GitLabProjectUpdateApprovalRulePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectUpdateApprovalSettingsRulePayloadIsCopied() {
        final GitLabProjectUpdateApprovalSettingsRulePayload fixture =
                ProjectsCatalogFixtures.projectUpdateApprovalSettingsRulePayload();

        assertThat(GitLabProjectUpdateApprovalSettingsRulePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectUpdateContainerExpirationPolicyAttributesIsCopied() {
        final GitLabProjectUpdateContainerExpirationPolicyAttributes fixture =
                ProjectsCatalogFixtures.projectUpdateContainerExpirationPolicyAttributes();

        assertThat(GitLabProjectUpdateContainerExpirationPolicyAttributesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectUpdateManagedLicensePayloadIsCopied() {
        final GitLabProjectUpdateManagedLicensePayload fixture =
                ProjectsCatalogFixtures.projectUpdateManagedLicensePayload();

        assertThat(GitLabProjectUpdateManagedLicensePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectUpdateMlMlflowApiMlflowModelVersionPayloadIsCopied() {
        final GitLabProjectUpdateMlMlflowApiMlflowModelVersionPayload fixture =
                ProjectsCatalogFixtures.projectUpdateMlMlflowApiMlflowModelVersionPayload();

        assertThat(GitLabProjectUpdateMlMlflowApiMlflowModelVersionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectUpdateMlMlflowApiMlflowRegisteredModelPayloadIsCopied() {
        final GitLabProjectUpdateMlMlflowApiMlflowRegisteredModelPayload fixture =
                ProjectsCatalogFixtures.projectUpdateMlMlflowApiMlflowRegisteredModelPayload();

        assertThat(GitLabProjectUpdateMlMlflowApiMlflowRegisteredModelPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectUpdateMlMlflowApiMlflowRunPayloadIsCopied() {
        final GitLabProjectUpdateMlMlflowApiMlflowRunPayload fixture =
                ProjectsCatalogFixtures.projectUpdateMlMlflowApiMlflowRunPayload();

        assertThat(GitLabProjectUpdateMlMlflowApiMlflowRunPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectUpdatePayloadIsCopied() {
        final GitLabProjectUpdatePayload fixture = ProjectsCatalogFixtures.projectUpdatePayload();

        assertThat(GitLabProjectUpdatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWithAccessIsCopied() {
        final GitLabProjectWithAccess fixture = ProjectsCatalogFixtures.projectWithAccess();

        assertThat(GitLabProjectWithAccessBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWithAccessAndCatalogIsCopied() {
        final GitLabProjectWithAccessAndCatalog fixture = ProjectsCatalogFixtures.projectWithAccessAndCatalog();

        assertThat(GitLabProjectWithAccessAndCatalogBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWithAccessAndCatalogLinksIsCopied() {
        final GitLabProjectWithAccessAndCatalogLinks fixture =
                ProjectsCatalogFixtures.projectWithAccessAndCatalogLinks();

        assertThat(GitLabProjectWithAccessAndCatalogLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWithAccessAndCatalogPermissionsIsCopied() {
        final GitLabProjectWithAccessAndCatalogPermissions fixture =
                ProjectsCatalogFixtures.projectWithAccessAndCatalogPermissions();

        assertThat(GitLabProjectWithAccessAndCatalogPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWithAccessLinksIsCopied() {
        final GitLabProjectWithAccessLinks fixture = ProjectsCatalogFixtures.projectWithAccessLinks();

        assertThat(GitLabProjectWithAccessLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWithAccessPermissionsIsCopied() {
        final GitLabProjectWithAccessPermissions fixture = ProjectsCatalogFixtures.projectWithAccessPermissions();

        assertThat(GitLabProjectWithAccessPermissionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWithCatalogIsCopied() {
        final GitLabProjectWithCatalog fixture = ProjectsCatalogFixtures.projectWithCatalog();

        assertThat(GitLabProjectWithCatalogBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWithCatalogLinksIsCopied() {
        final GitLabProjectWithCatalogLinks fixture = ProjectsCatalogFixtures.projectWithCatalogLinks();

        assertThat(GitLabProjectWithCatalogLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPublicGroupDetailsIsCopied() {
        final GitLabPublicGroupDetails fixture = ProjectsCatalogFixtures.publicGroupDetails();

        assertThat(GitLabPublicGroupDetailsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRelationImportTrackerIsCopied() {
        final GitLabRelationImportTracker fixture = ProjectsCatalogFixtures.relationImportTracker();

        assertThat(GitLabRelationImportTrackerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserContributedProjectsListFilterIsCopied() {
        final GitLabUserContributedProjectsListFilter fixture =
                ProjectsCatalogFixtures.userContributedProjectsListFilter();

        assertThat(GitLabUserContributedProjectsListFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserProjectsListFilterIsCopied() {
        final GitLabUserProjectsListFilter fixture = ProjectsCatalogFixtures.userProjectsListFilter();

        assertThat(GitLabUserProjectsListFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserStarredProjectsListFilterIsCopied() {
        final GitLabUserStarredProjectsListFilter fixture = ProjectsCatalogFixtures.userStarredProjectsListFilter();

        assertThat(GitLabUserStarredProjectsListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
