package io.github.piotr_janczukowicz.gitlab.api;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.api.accesstokens.GitLabResourceAccessTokenWithTokenResourceType;
import io.github.piotr_janczukowicz.gitlab.api.attestations.GitLabSupplyChainAttestationSigningMethod;
import io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations.GitLabBatchedBackgroundMigrationStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBulkImportStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBulkImportsExportBatchStatusStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBulkImportsExportStatusStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiJobArtifactFileFormat;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiJobArtifactFileType;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiRunnerJobExecutionStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiRunnerManagerJobExecutionStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiRunnerWithUuidJobExecutionStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDeploymentStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEnvironmentTier;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEpicIssueSeverity;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEpicIssueType;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGroupDefaultBranchProtectionDefaultsAllowedToPushAccessLevel;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabInstanceSearchListItemSeverity;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIssueBasicType;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIssueState;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIterationState;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabJobStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMemberRoleBaseAccessLevel;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestState;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMilestoneState;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNamespaceTransferStatusStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPackageType;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPipelineStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectImportEntityImportStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProtectedRefAccessLevel;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabReleaseLinkType;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabResourceAccessTokenResourceType;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabRunnerType;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVariableType;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabWikiFormat;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabWorkItemsStatusCategory;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabWorkItemsStatusIconName;
import io.github.piotr_janczukowicz.gitlab.api.encryptionkeyrotations.GitLabCellEncryptionKeyRotationKeyFamily;
import io.github.piotr_janczukowicz.gitlab.api.encryptionkeyrotations.GitLabCellEncryptionKeyRotationStatus;
import io.github.piotr_janczukowicz.gitlab.api.encryptionkeyrotations.GitLabCellEncryptionKeyRotationTableStatus;
import io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer.GitLabBulkImportsEntityStatus;
import io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer.GitLabBulkImportsEntityType;
import io.github.piotr_janczukowicz.gitlab.api.groups.GitLabAiSettingsMinimumAccessLevelEnableOnProjects;
import io.github.piotr_janczukowicz.gitlab.api.groups.GitLabAiSettingsMinimumAccessLevelExecute;
import io.github.piotr_janczukowicz.gitlab.api.groups.GitLabAiSettingsMinimumAccessLevelExecuteAsync;
import io.github.piotr_janczukowicz.gitlab.api.groups.GitLabAiSettingsMinimumAccessLevelManage;
import io.github.piotr_janczukowicz.gitlab.api.groups.GitLabAiSettingsPromptInjectionProtectionLevel;
import io.github.piotr_janczukowicz.gitlab.api.groups.GitLabGroupDetailBranchProtectionMergeAccessLevel;
import io.github.piotr_janczukowicz.gitlab.api.groups.GitLabGroupDetailBranchProtectionPushAccessLevel;
import io.github.piotr_janczukowicz.gitlab.api.issuelinks.GitLabIssueLinkType;
import io.github.piotr_janczukowicz.gitlab.api.issuelinks.GitLabRelatedIssueSeverity;
import io.github.piotr_janczukowicz.gitlab.api.issuelinks.GitLabRelatedIssueType;
import io.github.piotr_janczukowicz.gitlab.api.issues.GitLabIssueDetailsSeverity;
import io.github.piotr_janczukowicz.gitlab.api.issues.GitLabIssueDetailsType;
import io.github.piotr_janczukowicz.gitlab.api.issues.GitLabIssueSeverity;
import io.github.piotr_janczukowicz.gitlab.api.issues.GitLabIssueType;
import io.github.piotr_janczukowicz.gitlab.api.jobsartifacts.GitLabCiJobArtifactEntryType;
import io.github.piotr_janczukowicz.gitlab.api.mergetrains.GitLabMergeTrainsCarStatus;
import io.github.piotr_janczukowicz.gitlab.api.mobilepushsubscriptions.GitLabMobilePushSubscriptionContentKey;
import io.github.piotr_janczukowicz.gitlab.api.notificationsettings.GitLabGlobalNotificationSettingLevel;
import io.github.piotr_janczukowicz.gitlab.api.notificationsettings.GitLabNotificationSettingLevel;
import io.github.piotr_janczukowicz.gitlab.api.offlinetransfers.GitLabImportOfflineExportStatus;
import io.github.piotr_janczukowicz.gitlab.api.offlinetransfers.GitLabImportOfflineImportStatus;
import io.github.piotr_janczukowicz.gitlab.api.planlimits.GitLabPlanLimitGitEgressLimitMode;
import io.github.piotr_janczukowicz.gitlab.api.projectimportexport.GitLabProjectExportStatusExportStatus;
import io.github.piotr_janczukowicz.gitlab.api.remotemirrors.GitLabRemoteMirrorAuthMethod;
import io.github.piotr_janczukowicz.gitlab.api.remotemirrors.GitLabRemoteMirrorUpdateStatus;
import io.github.piotr_janczukowicz.gitlab.api.runners.GitLabCiRunnerDetailsJobExecutionStatus;
import io.github.piotr_janczukowicz.gitlab.api.settings.GitLabApplicationSettingBranchProtectionMergeAccessLevel;
import io.github.piotr_janczukowicz.gitlab.api.settings.GitLabApplicationSettingBranchProtectionPushAccessLevel;
import io.github.piotr_janczukowicz.gitlab.api.tags.GitLabTagSignatureType;
import io.github.piotr_janczukowicz.gitlab.api.users.GitLabUserPreferencesEmojiSkinTone;
import io.github.piotr_janczukowicz.gitlab.api.vulnerabilities.GitLabVulnerabilityRelatedIssueType;
import io.github.piotr_janczukowicz.gitlab.api.workitems.GitLabWorkItemsFeaturesAgentPresenceTriggerSource;
import io.github.piotr_janczukowicz.gitlab.api.workitems.GitLabWorkItemsFeaturesColorTextColor;
import io.github.piotr_janczukowicz.gitlab.api.workitems.GitLabWorkItemsFeaturesCustomFieldsCustomFieldType;
import io.github.piotr_janczukowicz.gitlab.api.workitems.GitLabWorkItemsFeaturesDesignsDesignCollectionCopyState;
import io.github.piotr_janczukowicz.gitlab.api.workitems.GitLabWorkItemsFeaturesHealthStatusHealthStatus;
import io.github.piotr_janczukowicz.gitlab.api.workitems.GitLabWorkItemsFeaturesStatusStatusObjectCategory;
import io.github.piotr_janczukowicz.gitlab.api.workitems.GitLabWorkItemsFeaturesStatusStatusObjectIconName;
import io.github.piotr_janczukowicz.gitlab.api.workitems.GitLabWorkItemsFeaturesVerificationStatusVerificationStatus;
import io.github.piotr_janczukowicz.gitlab.api.workitems.GitLabWorkItemsLinkedWorkItemLinkType;
import io.github.piotr_janczukowicz.gitlab.test.BaseMappingTest;
import java.nio.charset.StandardCharsets;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class GitLabEnumDecodeTest extends BaseMappingTest {

    private static Stream<Arguments> openEnums() {
        return Stream.of(
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.accesstokens.GitLabResourceAccessTokenWithTokenResourceType",
                        GitLabResourceAccessTokenWithTokenResourceType.class,
                        "\"__unknown__\"",
                        GitLabResourceAccessTokenWithTokenResourceType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.attestations.GitLabSupplyChainAttestationSigningMethod",
                        GitLabSupplyChainAttestationSigningMethod.class,
                        "\"__unknown__\"",
                        GitLabSupplyChainAttestationSigningMethod.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations.GitLabBatchedBackgroundMigrationStatus",
                        GitLabBatchedBackgroundMigrationStatus.class,
                        "\"__unknown__\"",
                        GitLabBatchedBackgroundMigrationStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel",
                        GitLabAccessLevel.class,
                        "-12345",
                        GitLabAccessLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabBulkImportStatus",
                        GitLabBulkImportStatus.class,
                        "\"__unknown__\"",
                        GitLabBulkImportStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabBulkImportsExportBatchStatusStatus",
                        GitLabBulkImportsExportBatchStatusStatus.class,
                        "\"__unknown__\"",
                        GitLabBulkImportsExportBatchStatusStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabBulkImportsExportStatusStatus",
                        GitLabBulkImportsExportStatusStatus.class,
                        "\"__unknown__\"",
                        GitLabBulkImportsExportStatusStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiJobArtifactFileFormat",
                        GitLabCiJobArtifactFileFormat.class,
                        "\"__unknown__\"",
                        GitLabCiJobArtifactFileFormat.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiJobArtifactFileType",
                        GitLabCiJobArtifactFileType.class,
                        "\"__unknown__\"",
                        GitLabCiJobArtifactFileType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiRunnerJobExecutionStatus",
                        GitLabCiRunnerJobExecutionStatus.class,
                        "\"__unknown__\"",
                        GitLabCiRunnerJobExecutionStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiRunnerManagerJobExecutionStatus",
                        GitLabCiRunnerManagerJobExecutionStatus.class,
                        "\"__unknown__\"",
                        GitLabCiRunnerManagerJobExecutionStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiRunnerWithUuidJobExecutionStatus",
                        GitLabCiRunnerWithUuidJobExecutionStatus.class,
                        "\"__unknown__\"",
                        GitLabCiRunnerWithUuidJobExecutionStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabDeploymentStatus",
                        GitLabDeploymentStatus.class,
                        "\"__unknown__\"",
                        GitLabDeploymentStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabEnvironmentTier",
                        GitLabEnvironmentTier.class,
                        "\"__unknown__\"",
                        GitLabEnvironmentTier.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabEpicIssueSeverity",
                        GitLabEpicIssueSeverity.class,
                        "\"__unknown__\"",
                        GitLabEpicIssueSeverity.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabEpicIssueType",
                        GitLabEpicIssueType.class,
                        "\"__unknown__\"",
                        GitLabEpicIssueType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel",
                        GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel.class,
                        "-12345",
                        GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabGroupDefaultBranchProtectionDefaultsAllowedToPushAccessLevel",
                        GitLabGroupDefaultBranchProtectionDefaultsAllowedToPushAccessLevel.class,
                        "-12345",
                        GitLabGroupDefaultBranchProtectionDefaultsAllowedToPushAccessLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabInstanceSearchListItemSeverity",
                        GitLabInstanceSearchListItemSeverity.class,
                        "\"__unknown__\"",
                        GitLabInstanceSearchListItemSeverity.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabIssueBasicType",
                        GitLabIssueBasicType.class,
                        "\"__unknown__\"",
                        GitLabIssueBasicType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabIssueState",
                        GitLabIssueState.class,
                        "\"__unknown__\"",
                        GitLabIssueState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabIterationState",
                        GitLabIterationState.class,
                        "-12345",
                        GitLabIterationState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabJobStatus",
                        GitLabJobStatus.class,
                        "\"__unknown__\"",
                        GitLabJobStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabMemberRoleBaseAccessLevel",
                        GitLabMemberRoleBaseAccessLevel.class,
                        "-12345",
                        GitLabMemberRoleBaseAccessLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestState",
                        GitLabMergeRequestState.class,
                        "\"__unknown__\"",
                        GitLabMergeRequestState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabMilestoneState",
                        GitLabMilestoneState.class,
                        "\"__unknown__\"",
                        GitLabMilestoneState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabNamespaceTransferStatusStatus",
                        GitLabNamespaceTransferStatusStatus.class,
                        "\"__unknown__\"",
                        GitLabNamespaceTransferStatusStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabPackageType",
                        GitLabPackageType.class,
                        "\"__unknown__\"",
                        GitLabPackageType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabPipelineStatus",
                        GitLabPipelineStatus.class,
                        "\"__unknown__\"",
                        GitLabPipelineStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectImportEntityImportStatus",
                        GitLabProjectImportEntityImportStatus.class,
                        "\"__unknown__\"",
                        GitLabProjectImportEntityImportStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabProtectedRefAccessLevel",
                        GitLabProtectedRefAccessLevel.class,
                        "-12345",
                        GitLabProtectedRefAccessLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabReleaseLinkType",
                        GitLabReleaseLinkType.class,
                        "\"__unknown__\"",
                        GitLabReleaseLinkType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabResourceAccessTokenResourceType",
                        GitLabResourceAccessTokenResourceType.class,
                        "\"__unknown__\"",
                        GitLabResourceAccessTokenResourceType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabRunnerType",
                        GitLabRunnerType.class,
                        "\"__unknown__\"",
                        GitLabRunnerType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabVariableType",
                        GitLabVariableType.class,
                        "\"__unknown__\"",
                        GitLabVariableType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility",
                        GitLabVisibility.class,
                        "\"__unknown__\"",
                        GitLabVisibility.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabWikiFormat",
                        GitLabWikiFormat.class,
                        "\"__unknown__\"",
                        GitLabWikiFormat.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabWorkItemsStatusCategory",
                        GitLabWorkItemsStatusCategory.class,
                        "\"__unknown__\"",
                        GitLabWorkItemsStatusCategory.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.common.GitLabWorkItemsStatusIconName",
                        GitLabWorkItemsStatusIconName.class,
                        "\"__unknown__\"",
                        GitLabWorkItemsStatusIconName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.encryptionkeyrotations.GitLabCellEncryptionKeyRotationKeyFamily",
                        GitLabCellEncryptionKeyRotationKeyFamily.class,
                        "\"__unknown__\"",
                        GitLabCellEncryptionKeyRotationKeyFamily.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.encryptionkeyrotations.GitLabCellEncryptionKeyRotationStatus",
                        GitLabCellEncryptionKeyRotationStatus.class,
                        "\"__unknown__\"",
                        GitLabCellEncryptionKeyRotationStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.encryptionkeyrotations.GitLabCellEncryptionKeyRotationTableStatus",
                        GitLabCellEncryptionKeyRotationTableStatus.class,
                        "\"__unknown__\"",
                        GitLabCellEncryptionKeyRotationTableStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer.GitLabBulkImportsEntityStatus",
                        GitLabBulkImportsEntityStatus.class,
                        "\"__unknown__\"",
                        GitLabBulkImportsEntityStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer.GitLabBulkImportsEntityType",
                        GitLabBulkImportsEntityType.class,
                        "\"__unknown__\"",
                        GitLabBulkImportsEntityType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.groups.GitLabAiSettingsMinimumAccessLevelEnableOnProjects",
                        GitLabAiSettingsMinimumAccessLevelEnableOnProjects.class,
                        "\"__unknown__\"",
                        GitLabAiSettingsMinimumAccessLevelEnableOnProjects.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.groups.GitLabAiSettingsMinimumAccessLevelExecute",
                        GitLabAiSettingsMinimumAccessLevelExecute.class,
                        "\"__unknown__\"",
                        GitLabAiSettingsMinimumAccessLevelExecute.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.groups.GitLabAiSettingsMinimumAccessLevelExecuteAsync",
                        GitLabAiSettingsMinimumAccessLevelExecuteAsync.class,
                        "\"__unknown__\"",
                        GitLabAiSettingsMinimumAccessLevelExecuteAsync.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.groups.GitLabAiSettingsMinimumAccessLevelManage",
                        GitLabAiSettingsMinimumAccessLevelManage.class,
                        "\"__unknown__\"",
                        GitLabAiSettingsMinimumAccessLevelManage.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.groups.GitLabAiSettingsPromptInjectionProtectionLevel",
                        GitLabAiSettingsPromptInjectionProtectionLevel.class,
                        "\"__unknown__\"",
                        GitLabAiSettingsPromptInjectionProtectionLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.groups.GitLabGroupDetailBranchProtectionMergeAccessLevel",
                        GitLabGroupDetailBranchProtectionMergeAccessLevel.class,
                        "-12345",
                        GitLabGroupDetailBranchProtectionMergeAccessLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.groups.GitLabGroupDetailBranchProtectionPushAccessLevel",
                        GitLabGroupDetailBranchProtectionPushAccessLevel.class,
                        "-12345",
                        GitLabGroupDetailBranchProtectionPushAccessLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.issuelinks.GitLabIssueLinkType",
                        GitLabIssueLinkType.class,
                        "\"__unknown__\"",
                        GitLabIssueLinkType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.issuelinks.GitLabRelatedIssueSeverity",
                        GitLabRelatedIssueSeverity.class,
                        "\"__unknown__\"",
                        GitLabRelatedIssueSeverity.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.issuelinks.GitLabRelatedIssueType",
                        GitLabRelatedIssueType.class,
                        "\"__unknown__\"",
                        GitLabRelatedIssueType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.issues.GitLabIssueDetailsSeverity",
                        GitLabIssueDetailsSeverity.class,
                        "\"__unknown__\"",
                        GitLabIssueDetailsSeverity.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.issues.GitLabIssueDetailsType",
                        GitLabIssueDetailsType.class,
                        "\"__unknown__\"",
                        GitLabIssueDetailsType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.issues.GitLabIssueSeverity",
                        GitLabIssueSeverity.class,
                        "\"__unknown__\"",
                        GitLabIssueSeverity.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.issues.GitLabIssueType",
                        GitLabIssueType.class,
                        "\"__unknown__\"",
                        GitLabIssueType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.jobsartifacts.GitLabCiJobArtifactEntryType",
                        GitLabCiJobArtifactEntryType.class,
                        "\"__unknown__\"",
                        GitLabCiJobArtifactEntryType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.mergetrains.GitLabMergeTrainsCarStatus",
                        GitLabMergeTrainsCarStatus.class,
                        "\"__unknown__\"",
                        GitLabMergeTrainsCarStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.mobilepushsubscriptions.GitLabMobilePushSubscriptionContentKey",
                        GitLabMobilePushSubscriptionContentKey.class,
                        "\"__unknown__\"",
                        GitLabMobilePushSubscriptionContentKey.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.notificationsettings.GitLabGlobalNotificationSettingLevel",
                        GitLabGlobalNotificationSettingLevel.class,
                        "\"__unknown__\"",
                        GitLabGlobalNotificationSettingLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.notificationsettings.GitLabNotificationSettingLevel",
                        GitLabNotificationSettingLevel.class,
                        "\"__unknown__\"",
                        GitLabNotificationSettingLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.offlinetransfers.GitLabImportOfflineExportStatus",
                        GitLabImportOfflineExportStatus.class,
                        "\"__unknown__\"",
                        GitLabImportOfflineExportStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.offlinetransfers.GitLabImportOfflineImportStatus",
                        GitLabImportOfflineImportStatus.class,
                        "\"__unknown__\"",
                        GitLabImportOfflineImportStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.planlimits.GitLabPlanLimitGitEgressLimitMode",
                        GitLabPlanLimitGitEgressLimitMode.class,
                        "\"__unknown__\"",
                        GitLabPlanLimitGitEgressLimitMode.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.projectimportexport.GitLabProjectExportStatusExportStatus",
                        GitLabProjectExportStatusExportStatus.class,
                        "\"__unknown__\"",
                        GitLabProjectExportStatusExportStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.remotemirrors.GitLabRemoteMirrorAuthMethod",
                        GitLabRemoteMirrorAuthMethod.class,
                        "\"__unknown__\"",
                        GitLabRemoteMirrorAuthMethod.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.remotemirrors.GitLabRemoteMirrorUpdateStatus",
                        GitLabRemoteMirrorUpdateStatus.class,
                        "\"__unknown__\"",
                        GitLabRemoteMirrorUpdateStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.runners.GitLabCiRunnerDetailsJobExecutionStatus",
                        GitLabCiRunnerDetailsJobExecutionStatus.class,
                        "\"__unknown__\"",
                        GitLabCiRunnerDetailsJobExecutionStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.settings.GitLabApplicationSettingBranchProtectionMergeAccessLevel",
                        GitLabApplicationSettingBranchProtectionMergeAccessLevel.class,
                        "-12345",
                        GitLabApplicationSettingBranchProtectionMergeAccessLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.settings.GitLabApplicationSettingBranchProtectionPushAccessLevel",
                        GitLabApplicationSettingBranchProtectionPushAccessLevel.class,
                        "-12345",
                        GitLabApplicationSettingBranchProtectionPushAccessLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.tags.GitLabTagSignatureType",
                        GitLabTagSignatureType.class,
                        "\"__unknown__\"",
                        GitLabTagSignatureType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.users.GitLabUserPreferencesEmojiSkinTone",
                        GitLabUserPreferencesEmojiSkinTone.class,
                        "\"__unknown__\"",
                        GitLabUserPreferencesEmojiSkinTone.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.vulnerabilities.GitLabVulnerabilityRelatedIssueType",
                        GitLabVulnerabilityRelatedIssueType.class,
                        "\"__unknown__\"",
                        GitLabVulnerabilityRelatedIssueType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.workitems.GitLabWorkItemsFeaturesAgentPresenceTriggerSource",
                        GitLabWorkItemsFeaturesAgentPresenceTriggerSource.class,
                        "\"__unknown__\"",
                        GitLabWorkItemsFeaturesAgentPresenceTriggerSource.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.workitems.GitLabWorkItemsFeaturesColorTextColor",
                        GitLabWorkItemsFeaturesColorTextColor.class,
                        "\"__unknown__\"",
                        GitLabWorkItemsFeaturesColorTextColor.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.workitems.GitLabWorkItemsFeaturesCustomFieldsCustomFieldType",
                        GitLabWorkItemsFeaturesCustomFieldsCustomFieldType.class,
                        "\"__unknown__\"",
                        GitLabWorkItemsFeaturesCustomFieldsCustomFieldType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.workitems.GitLabWorkItemsFeaturesDesignsDesignCollectionCopyState",
                        GitLabWorkItemsFeaturesDesignsDesignCollectionCopyState.class,
                        "\"__unknown__\"",
                        GitLabWorkItemsFeaturesDesignsDesignCollectionCopyState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.workitems.GitLabWorkItemsFeaturesHealthStatusHealthStatus",
                        GitLabWorkItemsFeaturesHealthStatusHealthStatus.class,
                        "\"__unknown__\"",
                        GitLabWorkItemsFeaturesHealthStatusHealthStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.workitems.GitLabWorkItemsFeaturesStatusStatusObjectCategory",
                        GitLabWorkItemsFeaturesStatusStatusObjectCategory.class,
                        "\"__unknown__\"",
                        GitLabWorkItemsFeaturesStatusStatusObjectCategory.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.workitems.GitLabWorkItemsFeaturesStatusStatusObjectIconName",
                        GitLabWorkItemsFeaturesStatusStatusObjectIconName.class,
                        "\"__unknown__\"",
                        GitLabWorkItemsFeaturesStatusStatusObjectIconName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.workitems.GitLabWorkItemsFeaturesVerificationStatusVerificationStatus",
                        GitLabWorkItemsFeaturesVerificationStatusVerificationStatus.class,
                        "\"__unknown__\"",
                        GitLabWorkItemsFeaturesVerificationStatusVerificationStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.api.workitems.GitLabWorkItemsLinkedWorkItemLinkType",
                        GitLabWorkItemsLinkedWorkItemLinkType.class,
                        "\"__unknown__\"",
                        GitLabWorkItemsLinkedWorkItemLinkType.UNRECOGNIZED));
    }

    @MethodSource("openEnums")
    @ParameterizedTest(name = "{0}")
    void decode_shouldReturnUnrecognized_whenTheValueIsUnknown(
            final String name, final Class<?> type, final String json, final Object unrecognized) {
        final Object decoded = codec().decode(json.getBytes(StandardCharsets.UTF_8), type);

        assertThat(decoded).isEqualTo(unrecognized);
    }
}
