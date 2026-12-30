package io.github.piotr_janczukowicz.gitlab.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CommonCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenApplicationIsCopied() {
        final GitLabApplication fixture = CommonCatalogFixtures.application();

        assertThat(GitLabApplicationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationWithSecretIsCopied() {
        final GitLabApplicationWithSecret fixture = CommonCatalogFixtures.applicationWithSecret();

        assertThat(GitLabApplicationWithSecretBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApprovalRuleShortIsCopied() {
        final GitLabApprovalRuleShort fixture = CommonCatalogFixtures.approvalRuleShort();

        assertThat(GitLabApprovalRuleShortBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApprovalsIsCopied() {
        final GitLabApprovals fixture = CommonCatalogFixtures.approvals();

        assertThat(GitLabApprovalsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventIsCopied() {
        final GitLabAuditEvent fixture = CommonCatalogFixtures.auditEvent();

        assertThat(GitLabAuditEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAwardEmojiIsCopied() {
        final GitLabAwardEmoji fixture = CommonCatalogFixtures.awardEmoji();

        assertThat(GitLabAwardEmojiBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBadgeIsCopied() {
        final GitLabBadge fixture = CommonCatalogFixtures.badge();

        assertThat(GitLabBadgeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBasicBadgeDetailsIsCopied() {
        final GitLabBasicBadgeDetails fixture = CommonCatalogFixtures.basicBadgeDetails();

        assertThat(GitLabBasicBadgeDetailsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBasicGroupDetailsIsCopied() {
        final GitLabBasicGroupDetails fixture = CommonCatalogFixtures.basicGroupDetails();

        assertThat(GitLabBasicGroupDetailsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBasicProjectDetailsIsCopied() {
        final GitLabBasicProjectDetails fixture = CommonCatalogFixtures.basicProjectDetails();

        assertThat(GitLabBasicProjectDetailsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBasicSnippetIsCopied() {
        final GitLabBasicSnippet fixture = CommonCatalogFixtures.basicSnippet();

        assertThat(GitLabBasicSnippetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBasicSuccessIsCopied() {
        final GitLabBasicSuccess fixture = CommonCatalogFixtures.basicSuccess();

        assertThat(GitLabBasicSuccessBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBlobIsCopied() {
        final GitLabBlob fixture = CommonCatalogFixtures.blob();

        assertThat(GitLabBlobBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBoardIsCopied() {
        final GitLabBoard fixture = CommonCatalogFixtures.board();

        assertThat(GitLabBoardBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkImportIsCopied() {
        final GitLabBulkImport fixture = CommonCatalogFixtures.bulkImport();

        assertThat(GitLabBulkImportBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkImportsExportBatchStatusIsCopied() {
        final GitLabBulkImportsExportBatchStatus fixture = CommonCatalogFixtures.bulkImportsExportBatchStatus();

        assertThat(GitLabBulkImportsExportBatchStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkImportsExportStatusIsCopied() {
        final GitLabBulkImportsExportStatus fixture = CommonCatalogFixtures.bulkImportsExportStatus();

        assertThat(GitLabBulkImportsExportStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBurndownEventIsCopied() {
        final GitLabBurndownEvent fixture = CommonCatalogFixtures.burndownEvent();

        assertThat(GitLabBurndownEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiBridgeIsCopied() {
        final GitLabCiBridge fixture = CommonCatalogFixtures.ciBridge();

        assertThat(GitLabCiBridgeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiBridgeProjectIsCopied() {
        final GitLabCiBridgeProject fixture = CommonCatalogFixtures.ciBridgeProject();

        assertThat(GitLabCiBridgeProjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobIsCopied() {
        final GitLabCiJob fixture = CommonCatalogFixtures.ciJob();

        assertThat(GitLabCiJobBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobArtifactIsCopied() {
        final GitLabCiJobArtifact fixture = CommonCatalogFixtures.ciJobArtifact();

        assertThat(GitLabCiJobArtifactBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobArtifactFileIsCopied() {
        final GitLabCiJobArtifactFile fixture = CommonCatalogFixtures.ciJobArtifactFile();

        assertThat(GitLabCiJobArtifactFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobProjectIsCopied() {
        final GitLabCiJobProject fixture = CommonCatalogFixtures.ciJobProject();

        assertThat(GitLabCiJobProjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiPipelineIsCopied() {
        final GitLabCiPipeline fixture = CommonCatalogFixtures.ciPipeline();

        assertThat(GitLabCiPipelineBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiPipelineBasicIsCopied() {
        final GitLabCiPipelineBasic fixture = CommonCatalogFixtures.ciPipelineBasic();

        assertThat(GitLabCiPipelineBasicBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiResetTokenResultIsCopied() {
        final GitLabCiResetTokenResult fixture = CommonCatalogFixtures.ciResetTokenResult();

        assertThat(GitLabCiResetTokenResultBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiRunnerIsCopied() {
        final GitLabCiRunner fixture = CommonCatalogFixtures.ciRunner();

        assertThat(GitLabCiRunnerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiRunnerControllerIsCopied() {
        final GitLabCiRunnerController fixture = CommonCatalogFixtures.ciRunnerController();

        assertThat(GitLabCiRunnerControllerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiRunnerManagerIsCopied() {
        final GitLabCiRunnerManager fixture = CommonCatalogFixtures.ciRunnerManager();

        assertThat(GitLabCiRunnerManagerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiRunnerRegistrationDetailsIsCopied() {
        final GitLabCiRunnerRegistrationDetails fixture = CommonCatalogFixtures.ciRunnerRegistrationDetails();

        assertThat(GitLabCiRunnerRegistrationDetailsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiRunnerWithUuidIsCopied() {
        final GitLabCiRunnerWithUuid fixture = CommonCatalogFixtures.ciRunnerWithUuid();

        assertThat(GitLabCiRunnerWithUuidBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiVariableIsCopied() {
        final GitLabCiVariable fixture = CommonCatalogFixtures.ciVariable();

        assertThat(GitLabCiVariableBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenClusterIsCopied() {
        final GitLabCluster fixture = CommonCatalogFixtures.cluster();

        assertThat(GitLabClusterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenClusterAgentIsCopied() {
        final GitLabClusterAgent fixture = CommonCatalogFixtures.clusterAgent();

        assertThat(GitLabClusterAgentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenClusterProjectIsCopied() {
        final GitLabClusterProject fixture = CommonCatalogFixtures.clusterProject();

        assertThat(GitLabClusterProjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitIsCopied() {
        final GitLabCommit fixture = CommonCatalogFixtures.commit();

        assertThat(GitLabCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitDetailIsCopied() {
        final GitLabCommitDetail fixture = CommonCatalogFixtures.commitDetail();

        assertThat(GitLabCommitDetailBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitStatsIsCopied() {
        final GitLabCommitStats fixture = CommonCatalogFixtures.commitStats();

        assertThat(GitLabCommitStatsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContainerExpirationPolicyIsCopied() {
        final GitLabContainerExpirationPolicy fixture = CommonCatalogFixtures.containerExpirationPolicy();

        assertThat(GitLabContainerExpirationPolicyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContainerRegistryRepositoryIsCopied() {
        final GitLabContainerRegistryRepository fixture = CommonCatalogFixtures.containerRegistryRepository();

        assertThat(GitLabContainerRegistryRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContainerRegistryTagIsCopied() {
        final GitLabContainerRegistryTag fixture = CommonCatalogFixtures.containerRegistryTag();

        assertThat(GitLabContainerRegistryTagBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCustomAttributeIsCopied() {
        final GitLabCustomAttribute fixture = CommonCatalogFixtures.customAttribute();

        assertThat(GitLabCustomAttributeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependencyListExportIsCopied() {
        final GitLabDependencyListExport fixture = CommonCatalogFixtures.dependencyListExport();

        assertThat(GitLabDependencyListExportBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeployKeyIsCopied() {
        final GitLabDeployKey fixture = CommonCatalogFixtures.deployKey();

        assertThat(GitLabDeployKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeployKeyWithUserIsCopied() {
        final GitLabDeployKeyWithUser fixture = CommonCatalogFixtures.deployKeyWithUser();

        assertThat(GitLabDeployKeyWithUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentIsCopied() {
        final GitLabDeployment fixture = CommonCatalogFixtures.deployment();

        assertThat(GitLabDeploymentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDetailedStatusEntityIsCopied() {
        final GitLabDetailedStatusEntity fixture = CommonCatalogFixtures.detailedStatusEntity();

        assertThat(GitLabDetailedStatusEntityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDetailedStatusEntityActionIsCopied() {
        final GitLabDetailedStatusEntityAction fixture = CommonCatalogFixtures.detailedStatusEntityAction();

        assertThat(GitLabDetailedStatusEntityActionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDiffIsCopied() {
        final GitLabDiff fixture = CommonCatalogFixtures.diff();

        assertThat(GitLabDiffBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDiffRefsIsCopied() {
        final GitLabDiffRefs fixture = CommonCatalogFixtures.diffRefs();

        assertThat(GitLabDiffRefsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDiscussionIsCopied() {
        final GitLabDiscussion fixture = CommonCatalogFixtures.discussion();

        assertThat(GitLabDiscussionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEmailIsCopied() {
        final GitLabEmail fixture = CommonCatalogFixtures.email();

        assertThat(GitLabEmailBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnvironmentBasicIsCopied() {
        final GitLabEnvironmentBasic fixture = CommonCatalogFixtures.environmentBasic();

        assertThat(GitLabEnvironmentBasicBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicIsCopied() {
        final GitLabEpic fixture = CommonCatalogFixtures.epic();

        assertThat(GitLabEpicBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicBaseEntityIsCopied() {
        final GitLabEpicBaseEntity fixture = CommonCatalogFixtures.epicBaseEntity();

        assertThat(GitLabEpicBaseEntityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicIssueIsCopied() {
        final GitLabEpicIssue fixture = CommonCatalogFixtures.epicIssue();

        assertThat(GitLabEpicIssueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicIssueLinksIsCopied() {
        final GitLabEpicIssueLinks fixture = CommonCatalogFixtures.epicIssueLinks();

        assertThat(GitLabEpicIssueLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicLinksIsCopied() {
        final GitLabEpicLinks fixture = CommonCatalogFixtures.epicLinks();

        assertThat(GitLabEpicLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenExternalIssueIsCopied() {
        final GitLabExternalIssue fixture = CommonCatalogFixtures.externalIssue();

        assertThat(GitLabExternalIssueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFeatureDefinitionIsCopied() {
        final GitLabFeatureDefinition fixture = CommonCatalogFixtures.featureDefinition();

        assertThat(GitLabFeatureDefinitionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFeatureGateIsCopied() {
        final GitLabFeatureGate fixture = CommonCatalogFixtures.featureGate();

        assertThat(GitLabFeatureGateBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusIsCopied() {
        final GitLabGeoNodeStatus fixture = CommonCatalogFixtures.geoNodeStatus();

        assertThat(GitLabGeoNodeStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusAbuseIsCopied() {
        final GitLabGeoNodeStatusAbuse fixture = CommonCatalogFixtures.geoNodeStatusAbuse();

        assertThat(GitLabGeoNodeStatusAbuseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusAchievementIsCopied() {
        final GitLabGeoNodeStatusAchievement fixture = CommonCatalogFixtures.geoNodeStatusAchievement();

        assertThat(GitLabGeoNodeStatusAchievementBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusAiIsCopied() {
        final GitLabGeoNodeStatusAi fixture = CommonCatalogFixtures.geoNodeStatusAi();

        assertThat(GitLabGeoNodeStatusAiBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusAlertIsCopied() {
        final GitLabGeoNodeStatusAlert fixture = CommonCatalogFixtures.geoNodeStatusAlert();

        assertThat(GitLabGeoNodeStatusAlertBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusAppearanceIsCopied() {
        final GitLabGeoNodeStatusAppearance fixture = CommonCatalogFixtures.geoNodeStatusAppearance();

        assertThat(GitLabGeoNodeStatusAppearanceBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusBulkIsCopied() {
        final GitLabGeoNodeStatusBulk fixture = CommonCatalogFixtures.geoNodeStatusBulk();

        assertThat(GitLabGeoNodeStatusBulkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusCiIsCopied() {
        final GitLabGeoNodeStatusCi fixture = CommonCatalogFixtures.geoNodeStatusCi();

        assertThat(GitLabGeoNodeStatusCiBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusContainerIsCopied() {
        final GitLabGeoNodeStatusContainer fixture = CommonCatalogFixtures.geoNodeStatusContainer();

        assertThat(GitLabGeoNodeStatusContainerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusDependencyIsCopied() {
        final GitLabGeoNodeStatusDependency fixture = CommonCatalogFixtures.geoNodeStatusDependency();

        assertThat(GitLabGeoNodeStatusDependencyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusDesignIsCopied() {
        final GitLabGeoNodeStatusDesign fixture = CommonCatalogFixtures.geoNodeStatusDesign();

        assertThat(GitLabGeoNodeStatusDesignBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusDuoIsCopied() {
        final GitLabGeoNodeStatusDuo fixture = CommonCatalogFixtures.geoNodeStatusDuo();

        assertThat(GitLabGeoNodeStatusDuoBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusGroupIsCopied() {
        final GitLabGeoNodeStatusGroup fixture = CommonCatalogFixtures.geoNodeStatusGroup();

        assertThat(GitLabGeoNodeStatusGroupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusImportIsCopied() {
        final GitLabGeoNodeStatusImport fixture = CommonCatalogFixtures.geoNodeStatusImport();

        assertThat(GitLabGeoNodeStatusImportBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusIssuableIsCopied() {
        final GitLabGeoNodeStatusIssuable fixture = CommonCatalogFixtures.geoNodeStatusIssuable();

        assertThat(GitLabGeoNodeStatusIssuableBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusJobIsCopied() {
        final GitLabGeoNodeStatusJob fixture = CommonCatalogFixtures.geoNodeStatusJob();

        assertThat(GitLabGeoNodeStatusJobBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusLfsIsCopied() {
        final GitLabGeoNodeStatusLfs fixture = CommonCatalogFixtures.geoNodeStatusLfs();

        assertThat(GitLabGeoNodeStatusLfsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusLinksIsCopied() {
        final GitLabGeoNodeStatusLinks fixture = CommonCatalogFixtures.geoNodeStatusLinks();

        assertThat(GitLabGeoNodeStatusLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusMergeIsCopied() {
        final GitLabGeoNodeStatusMerge fixture = CommonCatalogFixtures.geoNodeStatusMerge();

        assertThat(GitLabGeoNodeStatusMergeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusOrganizationIsCopied() {
        final GitLabGeoNodeStatusOrganization fixture = CommonCatalogFixtures.geoNodeStatusOrganization();

        assertThat(GitLabGeoNodeStatusOrganizationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusOtherIsCopied() {
        final GitLabGeoNodeStatusOther fixture = CommonCatalogFixtures.geoNodeStatusOther();

        assertThat(GitLabGeoNodeStatusOtherBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusPackageIsCopied() {
        final GitLabGeoNodeStatusPackage fixture = CommonCatalogFixtures.geoNodeStatusPackage();

        assertThat(GitLabGeoNodeStatusPackageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusPackagesIsCopied() {
        final GitLabGeoNodeStatusPackages fixture = CommonCatalogFixtures.geoNodeStatusPackages();

        assertThat(GitLabGeoNodeStatusPackagesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusPagesIsCopied() {
        final GitLabGeoNodeStatusPages fixture = CommonCatalogFixtures.geoNodeStatusPages();

        assertThat(GitLabGeoNodeStatusPagesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusPersonalIsCopied() {
        final GitLabGeoNodeStatusPersonal fixture = CommonCatalogFixtures.geoNodeStatusPersonal();

        assertThat(GitLabGeoNodeStatusPersonalBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusPipelineIsCopied() {
        final GitLabGeoNodeStatusPipeline fixture = CommonCatalogFixtures.geoNodeStatusPipeline();

        assertThat(GitLabGeoNodeStatusPipelineBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusProjectIsCopied() {
        final GitLabGeoNodeStatusProject fixture = CommonCatalogFixtures.geoNodeStatusProject();

        assertThat(GitLabGeoNodeStatusProjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusSnippetIsCopied() {
        final GitLabGeoNodeStatusSnippet fixture = CommonCatalogFixtures.geoNodeStatusSnippet();

        assertThat(GitLabGeoNodeStatusSnippetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusSupplyIsCopied() {
        final GitLabGeoNodeStatusSupply fixture = CommonCatalogFixtures.geoNodeStatusSupply();

        assertThat(GitLabGeoNodeStatusSupplyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusTerraformIsCopied() {
        final GitLabGeoNodeStatusTerraform fixture = CommonCatalogFixtures.geoNodeStatusTerraform();

        assertThat(GitLabGeoNodeStatusTerraformBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusUploadsIsCopied() {
        final GitLabGeoNodeStatusUploads fixture = CommonCatalogFixtures.geoNodeStatusUploads();

        assertThat(GitLabGeoNodeStatusUploadsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusUserIsCopied() {
        final GitLabGeoNodeStatusUser fixture = CommonCatalogFixtures.geoNodeStatusUser();

        assertThat(GitLabGeoNodeStatusUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeStatusVulnerabilityIsCopied() {
        final GitLabGeoNodeStatusVulnerability fixture = CommonCatalogFixtures.geoNodeStatusVulnerability();

        assertThat(GitLabGeoNodeStatusVulnerabilityBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGranularScopeIsCopied() {
        final GitLabGranularScope fixture = CommonCatalogFixtures.granularScope();

        assertThat(GitLabGranularScopeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIsCopied() {
        final GitLabGroup fixture = CommonCatalogFixtures.group();

        assertThat(GitLabGroupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDefaultBranchProtectionDefaultsIsCopied() {
        final GitLabGroupDefaultBranchProtectionDefaults fixture =
                CommonCatalogFixtures.groupDefaultBranchProtectionDefaults();

        assertThat(GitLabGroupDefaultBranchProtectionDefaultsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDefaultBranchProtectionDefaultsAllowedToMergeIsCopied() {
        final GitLabGroupDefaultBranchProtectionDefaultsAllowedToMerge fixture =
                CommonCatalogFixtures.groupDefaultBranchProtectionDefaultsAllowedToMerge();

        assertThat(GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDefaultBranchProtectionDefaultsAllowedToPushIsCopied() {
        final GitLabGroupDefaultBranchProtectionDefaultsAllowedToPush fixture =
                CommonCatalogFixtures.groupDefaultBranchProtectionDefaultsAllowedToPush();

        assertThat(GitLabGroupDefaultBranchProtectionDefaultsAllowedToPushBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupLabelIsCopied() {
        final GitLabGroupLabel fixture = CommonCatalogFixtures.groupLabel();

        assertThat(GitLabGroupLabelBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupRepositoryStorageMoveIsCopied() {
        final GitLabGroupRepositoryStorageMove fixture = CommonCatalogFixtures.groupRepositoryStorageMove();

        assertThat(GitLabGroupRepositoryStorageMoveBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupSearchListItemIsCopied() {
        final GitLabGroupSearchListItem fixture = CommonCatalogFixtures.groupSearchListItem();

        assertThat(GitLabGroupSearchListItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupStatisticsIsCopied() {
        final GitLabGroupStatistics fixture = CommonCatalogFixtures.groupStatistics();

        assertThat(GitLabGroupStatisticsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIdentityIsCopied() {
        final GitLabIdentity fixture = CommonCatalogFixtures.identity();

        assertThat(GitLabIdentityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIdentityDetailIsCopied() {
        final GitLabIdentityDetail fixture = CommonCatalogFixtures.identityDetail();

        assertThat(GitLabIdentityDetailBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceSearchListItemIsCopied() {
        final GitLabInstanceSearchListItem fixture = CommonCatalogFixtures.instanceSearchListItem();

        assertThat(GitLabInstanceSearchListItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceSearchListItemLinksIsCopied() {
        final GitLabInstanceSearchListItemLinks fixture = CommonCatalogFixtures.instanceSearchListItemLinks();

        assertThat(GitLabInstanceSearchListItemLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIntegrationIsCopied() {
        final GitLabIntegration fixture = CommonCatalogFixtures.integration();

        assertThat(GitLabIntegrationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIntegrationBasicIsCopied() {
        final GitLabIntegrationBasic fixture = CommonCatalogFixtures.integrationBasic();

        assertThat(GitLabIntegrationBasicBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssuableReferencesIsCopied() {
        final GitLabIssuableReferences fixture = CommonCatalogFixtures.issuableReferences();

        assertThat(GitLabIssuableReferencesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssuableTimeStatsIsCopied() {
        final GitLabIssuableTimeStats fixture = CommonCatalogFixtures.issuableTimeStats();

        assertThat(GitLabIssuableTimeStatsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueBasicIsCopied() {
        final GitLabIssueBasic fixture = CommonCatalogFixtures.issueBasic();

        assertThat(GitLabIssueBasicBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIterationIsCopied() {
        final GitLabIteration fixture = CommonCatalogFixtures.iteration();

        assertThat(GitLabIterationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLabelBasicIsCopied() {
        final GitLabLabelBasic fixture = CommonCatalogFixtures.labelBasic();

        assertThat(GitLabLabelBasicBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLdapGroupLinkIsCopied() {
        final GitLabLdapGroupLink fixture = CommonCatalogFixtures.ldapGroupLink();

        assertThat(GitLabLdapGroupLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLicenseIsCopied() {
        final GitLabLicense fixture = CommonCatalogFixtures.license();

        assertThat(GitLabLicenseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLicenseBasicIsCopied() {
        final GitLabLicenseBasic fixture = CommonCatalogFixtures.licenseBasic();

        assertThat(GitLabLicenseBasicBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListIsCopied() {
        final GitLabList fixture = CommonCatalogFixtures.list();

        assertThat(GitLabListBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMarkdownUploadAdminIsCopied() {
        final GitLabMarkdownUploadAdmin fixture = CommonCatalogFixtures.markdownUploadAdmin();

        assertThat(GitLabMarkdownUploadAdminBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMemberIsCopied() {
        final GitLabMember fixture = CommonCatalogFixtures.member();

        assertThat(GitLabMemberBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMemberRoleIsCopied() {
        final GitLabMemberRole fixture = CommonCatalogFixtures.memberRole();

        assertThat(GitLabMemberRoleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestIsCopied() {
        final GitLabMergeRequest fixture = CommonCatalogFixtures.mergeRequest();

        assertThat(GitLabMergeRequestBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestApprovalRuleSourceRuleIsCopied() {
        final GitLabMergeRequestApprovalRuleSourceRule fixture =
                CommonCatalogFixtures.mergeRequestApprovalRuleSourceRule();

        assertThat(GitLabMergeRequestApprovalRuleSourceRuleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestApprovalsIsCopied() {
        final GitLabMergeRequestApprovals fixture = CommonCatalogFixtures.mergeRequestApprovals();

        assertThat(GitLabMergeRequestApprovalsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestAuthorIsCopied() {
        final GitLabMergeRequestAuthor fixture = CommonCatalogFixtures.mergeRequestAuthor();

        assertThat(GitLabMergeRequestAuthorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestBasicIsCopied() {
        final GitLabMergeRequestBasic fixture = CommonCatalogFixtures.mergeRequestBasic();

        assertThat(GitLabMergeRequestBasicBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestUserIsCopied() {
        final GitLabMergeRequestUser fixture = CommonCatalogFixtures.mergeRequestUser();

        assertThat(GitLabMergeRequestUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMilestoneIsCopied() {
        final GitLabMilestone fixture = CommonCatalogFixtures.milestone();

        assertThat(GitLabMilestoneBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMilestoneWithStatsIsCopied() {
        final GitLabMilestoneWithStats fixture = CommonCatalogFixtures.milestoneWithStats();

        assertThat(GitLabMilestoneWithStatsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMilestoneWithStatsIssueStatsIsCopied() {
        final GitLabMilestoneWithStatsIssueStats fixture = CommonCatalogFixtures.milestoneWithStatsIssueStats();

        assertThat(GitLabMilestoneWithStatsIssueStatsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceBasicIsCopied() {
        final GitLabNamespaceBasic fixture = CommonCatalogFixtures.namespaceBasic();

        assertThat(GitLabNamespaceBasicBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceRootStorageStatisticsIsCopied() {
        final GitLabNamespaceRootStorageStatistics fixture = CommonCatalogFixtures.namespaceRootStorageStatistics();

        assertThat(GitLabNamespaceRootStorageStatisticsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceTransferStatusIsCopied() {
        final GitLabNamespaceTransferStatus fixture = CommonCatalogFixtures.namespaceTransferStatus();

        assertThat(GitLabNamespaceTransferStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNoteIsCopied() {
        final GitLabNote fixture = CommonCatalogFixtures.note();

        assertThat(GitLabNoteBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNugetDependencyIsCopied() {
        final GitLabNugetDependency fixture = CommonCatalogFixtures.nugetDependency();

        assertThat(GitLabNugetDependencyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNugetDependencyGroupIsCopied() {
        final GitLabNugetDependencyGroup fixture = CommonCatalogFixtures.nugetDependencyGroup();

        assertThat(GitLabNugetDependencyGroupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNugetPackageMetadataIsCopied() {
        final GitLabNugetPackageMetadata fixture = CommonCatalogFixtures.nugetPackageMetadata();

        assertThat(GitLabNugetPackageMetadataBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNugetPackageMetadataCatalogEntryIsCopied() {
        final GitLabNugetPackageMetadataCatalogEntry fixture = CommonCatalogFixtures.nugetPackageMetadataCatalogEntry();

        assertThat(GitLabNugetPackageMetadataCatalogEntryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNugetPackagesMetadataIsCopied() {
        final GitLabNugetPackagesMetadata fixture = CommonCatalogFixtures.nugetPackagesMetadata();

        assertThat(GitLabNugetPackagesMetadataBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNugetPackagesMetadataItemIsCopied() {
        final GitLabNugetPackagesMetadataItem fixture = CommonCatalogFixtures.nugetPackagesMetadataItem();

        assertThat(GitLabNugetPackagesMetadataItemBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNugetSearchResultIsCopied() {
        final GitLabNugetSearchResult fixture = CommonCatalogFixtures.nugetSearchResult();

        assertThat(GitLabNugetSearchResultBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNugetSearchResultVersionIsCopied() {
        final GitLabNugetSearchResultVersion fixture = CommonCatalogFixtures.nugetSearchResultVersion();

        assertThat(GitLabNugetSearchResultVersionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNugetSearchResultsIsCopied() {
        final GitLabNugetSearchResults fixture = CommonCatalogFixtures.nugetSearchResults();

        assertThat(GitLabNugetSearchResultsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNugetServiceIndexIsCopied() {
        final GitLabNugetServiceIndex fixture = CommonCatalogFixtures.nugetServiceIndex();

        assertThat(GitLabNugetServiceIndexBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackageValueIsCopied() {
        final GitLabPackage fixture = CommonCatalogFixtures.packageValue();

        assertThat(GitLabPackageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackageDebianDistributionIsCopied() {
        final GitLabPackageDebianDistribution fixture = CommonCatalogFixtures.packageDebianDistribution();

        assertThat(GitLabPackageDebianDistributionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackageLinksIsCopied() {
        final GitLabPackageLinks fixture = CommonCatalogFixtures.packageLinks();

        assertThat(GitLabPackageLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackagePipelineIsCopied() {
        final GitLabPackagePipeline fixture = CommonCatalogFixtures.packagePipeline();

        assertThat(GitLabPackagePipelineBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackageTagIsCopied() {
        final GitLabPackageTag fixture = CommonCatalogFixtures.packageTag();

        assertThat(GitLabPackageTagBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackageVersionIsCopied() {
        final GitLabPackageVersion fixture = CommonCatalogFixtures.packageVersion();

        assertThat(GitLabPackageVersionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackageVersionTagIsCopied() {
        final GitLabPackageVersionTag fixture = CommonCatalogFixtures.packageVersionTag();

        assertThat(GitLabPackageVersionTagBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPersonalAccessTokenIsCopied() {
        final GitLabPersonalAccessToken fixture = CommonCatalogFixtures.personalAccessToken();

        assertThat(GitLabPersonalAccessTokenBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPersonalAccessTokenWithTokenIsCopied() {
        final GitLabPersonalAccessTokenWithToken fixture = CommonCatalogFixtures.personalAccessTokenWithToken();

        assertThat(GitLabPersonalAccessTokenWithTokenBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPlatformKubernetesIsCopied() {
        final GitLabPlatformKubernetes fixture = CommonCatalogFixtures.platformKubernetes();

        assertThat(GitLabPlatformKubernetesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIsCopied() {
        final GitLabProject fixture = CommonCatalogFixtures.project();

        assertThat(GitLabProjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectEntityIsCopied() {
        final GitLabProjectEntity fixture = CommonCatalogFixtures.projectEntity();

        assertThat(GitLabProjectEntityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIdentityIsCopied() {
        final GitLabProjectIdentity fixture = CommonCatalogFixtures.projectIdentity();

        assertThat(GitLabProjectIdentityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectImportEntityIsCopied() {
        final GitLabProjectImportEntity fixture = CommonCatalogFixtures.projectImportEntity();

        assertThat(GitLabProjectImportEntityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectImportFailedRelationIsCopied() {
        final GitLabProjectImportFailedRelation fixture = CommonCatalogFixtures.projectImportFailedRelation();

        assertThat(GitLabProjectImportFailedRelationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectImportStatusIsCopied() {
        final GitLabProjectImportStatus fixture = CommonCatalogFixtures.projectImportStatus();

        assertThat(GitLabProjectImportStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectLinksIsCopied() {
        final GitLabProjectLinks fixture = CommonCatalogFixtures.projectLinks();

        assertThat(GitLabProjectLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoryStorageMoveIsCopied() {
        final GitLabProjectRepositoryStorageMove fixture = CommonCatalogFixtures.projectRepositoryStorageMove();

        assertThat(GitLabProjectRepositoryStorageMoveBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectStatisticsIsCopied() {
        final GitLabProjectStatistics fixture = CommonCatalogFixtures.projectStatistics();

        assertThat(GitLabProjectStatisticsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProtectedBranchIsCopied() {
        final GitLabProtectedBranch fixture = CommonCatalogFixtures.protectedBranch();

        assertThat(GitLabProtectedBranchBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProtectedEnvironmentIsCopied() {
        final GitLabProtectedEnvironment fixture = CommonCatalogFixtures.protectedEnvironment();

        assertThat(GitLabProtectedEnvironmentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProtectedEnvironmentsApprovalRuleIsCopied() {
        final GitLabProtectedEnvironmentsApprovalRule fixture =
                CommonCatalogFixtures.protectedEnvironmentsApprovalRule();

        assertThat(GitLabProtectedEnvironmentsApprovalRuleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProtectedEnvironmentsDeployAccessLevelIsCopied() {
        final GitLabProtectedEnvironmentsDeployAccessLevel fixture =
                CommonCatalogFixtures.protectedEnvironmentsDeployAccessLevel();

        assertThat(GitLabProtectedEnvironmentsDeployAccessLevelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProtectedRefAccessIsCopied() {
        final GitLabProtectedRefAccess fixture = CommonCatalogFixtures.protectedRefAccess();

        assertThat(GitLabProtectedRefAccessBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProviderGcpIsCopied() {
        final GitLabProviderGcp fixture = CommonCatalogFixtures.providerGcp();

        assertThat(GitLabProviderGcpBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRelatedEpicLinkIsCopied() {
        final GitLabRelatedEpicLink fixture = CommonCatalogFixtures.relatedEpicLink();

        assertThat(GitLabRelatedEpicLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReleaseIsCopied() {
        final GitLabRelease fixture = CommonCatalogFixtures.release();

        assertThat(GitLabReleaseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReleaseAssetsIsCopied() {
        final GitLabReleaseAssets fixture = CommonCatalogFixtures.releaseAssets();

        assertThat(GitLabReleaseAssetsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReleaseEvidenceIsCopied() {
        final GitLabReleaseEvidence fixture = CommonCatalogFixtures.releaseEvidence();

        assertThat(GitLabReleaseEvidenceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReleaseLinkIsCopied() {
        final GitLabReleaseLink fixture = CommonCatalogFixtures.releaseLink();

        assertThat(GitLabReleaseLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReleaseLinksIsCopied() {
        final GitLabReleaseLinks fixture = CommonCatalogFixtures.releaseLinks();

        assertThat(GitLabReleaseLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReleaseSourceIsCopied() {
        final GitLabReleaseSource fixture = CommonCatalogFixtures.releaseSource();

        assertThat(GitLabReleaseSourceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenResourceAccessTokenIsCopied() {
        final GitLabResourceAccessToken fixture = CommonCatalogFixtures.resourceAccessToken();

        assertThat(GitLabResourceAccessTokenBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenResourceLabelEventIsCopied() {
        final GitLabResourceLabelEvent fixture = CommonCatalogFixtures.resourceLabelEvent();

        assertThat(GitLabResourceLabelEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSamlGroupLinkIsCopied() {
        final GitLabSamlGroupLink fixture = CommonCatalogFixtures.samlGroupLink();

        assertThat(GitLabSamlGroupLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenScimIdentityIsCopied() {
        final GitLabScimIdentity fixture = CommonCatalogFixtures.scimIdentity();

        assertThat(GitLabScimIdentityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetIsCopied() {
        final GitLabSnippet fixture = CommonCatalogFixtures.snippet();

        assertThat(GitLabSnippetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetRepositoryStorageMoveIsCopied() {
        final GitLabSnippetRepositoryStorageMove fixture = CommonCatalogFixtures.snippetRepositoryStorageMove();

        assertThat(GitLabSnippetRepositoryStorageMoveBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSshKeyIsCopied() {
        final GitLabSshKey fixture = CommonCatalogFixtures.sshKey();

        assertThat(GitLabSshKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSshKeyWithUserIsCopied() {
        final GitLabSshKeyWithUser fixture = CommonCatalogFixtures.sshKeyWithUser();

        assertThat(GitLabSshKeyWithUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenStorageShardEntityIsCopied() {
        final GitLabStorageShardEntity fixture = CommonCatalogFixtures.storageShardEntity();

        assertThat(GitLabStorageShardEntityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSuggestionIsCopied() {
        final GitLabSuggestion fixture = CommonCatalogFixtures.suggestion();

        assertThat(GitLabSuggestionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTaskCompletionStatusIsCopied() {
        final GitLabTaskCompletionStatus fixture = CommonCatalogFixtures.taskCompletionStatus();

        assertThat(GitLabTaskCompletionStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTemplateIsCopied() {
        final GitLabTemplate fixture = CommonCatalogFixtures.template();

        assertThat(GitLabTemplateBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTemplateListIsCopied() {
        final GitLabTemplateList fixture = CommonCatalogFixtures.templateList();

        assertThat(GitLabTemplateListBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTodoIsCopied() {
        final GitLabTodo fixture = CommonCatalogFixtures.todo();

        assertThat(GitLabTodoBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserIsCopied() {
        final GitLabUser fixture = CommonCatalogFixtures.user();

        assertThat(GitLabUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserAgentDetailIsCopied() {
        final GitLabUserAgentDetail fixture = CommonCatalogFixtures.userAgentDetail();

        assertThat(GitLabUserAgentDetailBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserBasicIsCopied() {
        final GitLabUserBasic fixture = CommonCatalogFixtures.userBasic();

        assertThat(GitLabUserBasicBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserPublicIsCopied() {
        final GitLabUserPublic fixture = CommonCatalogFixtures.userPublic();

        assertThat(GitLabUserPublicBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserSafeIsCopied() {
        final GitLabUserSafe fixture = CommonCatalogFixtures.userSafe();

        assertThat(GitLabUserSafeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityIsCopied() {
        final GitLabVulnerability fixture = CommonCatalogFixtures.vulnerability();

        assertThat(GitLabVulnerabilityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebHookLogIsCopied() {
        final GitLabWebHookLog fixture = CommonCatalogFixtures.webHookLog();

        assertThat(GitLabWebHookLogBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWikiAttachmentIsCopied() {
        final GitLabWikiAttachment fixture = CommonCatalogFixtures.wikiAttachment();

        assertThat(GitLabWikiAttachmentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWikiAttachmentLinkIsCopied() {
        final GitLabWikiAttachmentLink fixture = CommonCatalogFixtures.wikiAttachmentLink();

        assertThat(GitLabWikiAttachmentLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWikiPageIsCopied() {
        final GitLabWikiPage fixture = CommonCatalogFixtures.wikiPage();

        assertThat(GitLabWikiPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWikiPageBasicIsCopied() {
        final GitLabWikiPageBasic fixture = CommonCatalogFixtures.wikiPageBasic();

        assertThat(GitLabWikiPageBasicBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemIsCopied() {
        final GitLabWorkItem fixture = CommonCatalogFixtures.workItem();

        assertThat(GitLabWorkItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsStatusIsCopied() {
        final GitLabWorkItemsStatus fixture = CommonCatalogFixtures.workItemsStatus();

        assertThat(GitLabWorkItemsStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
