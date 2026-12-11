package io.github.piotr_janczukowicz.gitlab.api.memberroles;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupMemberRolesCreateGroupPayload(
        GitLabGroupMemberRolesCreateGroupBaseAccessLevel baseAccessLevel,
        @Nullable String name,
        @Nullable String description,
        @Nullable Boolean applySecurityScanProfiles,
        @Nullable Boolean adminMergeRequest,
        @Nullable Boolean archiveProject,
        @Nullable Boolean archiveSubgroup,
        @Nullable Boolean adminAiCatalogItemConsumer,
        @Nullable Boolean createSecurityScanProfiles,
        @Nullable Boolean destroyPackage,
        @Nullable Boolean removeProject,
        @Nullable Boolean deleteSecurityScanProfiles,
        @Nullable Boolean removeGroup,
        @Nullable Boolean dismissVulnerability,
        @Nullable Boolean updateVulnerabilitySeverity,
        @Nullable Boolean updateVulnerabilityStatus,
        @Nullable Boolean manageSecurityPolicyLink,
        @Nullable Boolean adminAiCatalogItem,
        @Nullable Boolean adminComplianceFramework,
        @Nullable Boolean adminCicdVariables,
        @Nullable Boolean manageDeployTokens,
        @Nullable Boolean manageGroupAccessTokens,
        @Nullable Boolean adminGroupMember,
        @Nullable Boolean adminIntegrations,
        @Nullable Boolean manageMergeRequestSettings,
        @Nullable Boolean manageProjectAccessTokens,
        @Nullable Boolean adminProtectedBranch,
        @Nullable Boolean adminProtectedEnvironments,
        @Nullable Boolean adminPushRules,
        @Nullable Boolean adminRunners,
        @Nullable Boolean adminSecurityAttributes,
        @Nullable Boolean adminTerraformState,
        @Nullable Boolean adminVulnerability,
        @Nullable Boolean adminWebHook,
        @Nullable Boolean pullContainerImage,
        @Nullable Boolean pushContainerImage,
        @Nullable Boolean readAgentArtifacts,
        @Nullable Boolean readComplianceDashboard,
        @Nullable Boolean readSecurityScanProfiles,
        @Nullable Boolean readVirtualRegistry,
        @Nullable Boolean updateSecAiWorkflowSettings,
        @Nullable Boolean updateSecurityScanProfiles,
        @Nullable Boolean readAdminCicd,
        @Nullable Boolean readContainerRegistryProtectionRule,
        @Nullable Boolean readCrmContact,
        @Nullable Boolean readDependency,
        @Nullable Boolean readAdminGroups,
        @Nullable Boolean readPackageProtectionRule,
        @Nullable Boolean readAdminProjects,
        @Nullable Boolean readCode,
        @Nullable Boolean readRunners,
        @Nullable Boolean readSecurityAttribute,
        @Nullable Boolean readAdminSubscription,
        @Nullable Boolean readAdminMonitoring,
        @Nullable Boolean readAdminUsers,
        @Nullable Boolean readVulnerability) {
    public GitLabGroupMemberRolesCreateGroupPayload {
        requireNonNull(baseAccessLevel, "baseAccessLevel");
    }
}
