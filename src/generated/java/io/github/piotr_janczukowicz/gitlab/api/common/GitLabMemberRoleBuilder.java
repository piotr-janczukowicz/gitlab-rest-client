package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMemberRoleBuilder {

    private Long id;
    private Long groupId;
    private String name;
    private String description;
    private GitLabMemberRoleBaseAccessLevel baseAccessLevel;
    private Boolean applySecurityScanProfiles;
    private Boolean adminMergeRequest;
    private Boolean archiveProject;
    private Boolean archiveSubgroup;
    private Boolean adminAiCatalogItemConsumer;
    private Boolean createSecurityScanProfiles;
    private Boolean destroyPackage;
    private Boolean removeProject;
    private Boolean deleteSecurityScanProfiles;
    private Boolean removeGroup;
    private Boolean dismissVulnerability;
    private Boolean updateVulnerabilitySeverity;
    private Boolean updateVulnerabilityStatus;
    private Boolean manageSecurityPolicyLink;
    private Boolean adminAiCatalogItem;
    private Boolean adminComplianceFramework;
    private Boolean adminCicdVariables;
    private Boolean manageDeployTokens;
    private Boolean manageGroupAccessTokens;
    private Boolean adminGroupMember;
    private Boolean adminIntegrations;
    private Boolean manageMergeRequestSettings;
    private Boolean manageProjectAccessTokens;
    private Boolean adminProtectedBranch;
    private Boolean adminProtectedEnvironments;
    private Boolean adminPushRules;
    private Boolean adminRunners;
    private Boolean adminSecurityAttributes;
    private Boolean adminTerraformState;
    private Boolean adminVulnerability;
    private Boolean adminWebHook;
    private Boolean pullContainerImage;
    private Boolean pushContainerImage;
    private Boolean readAgentArtifacts;
    private Boolean readComplianceDashboard;
    private Boolean readSecurityScanProfiles;
    private Boolean readVirtualRegistry;
    private Boolean updateSecAiWorkflowSettings;
    private Boolean updateSecurityScanProfiles;
    private Boolean readAdminCicd;
    private Boolean readContainerRegistryProtectionRule;
    private Boolean readCrmContact;
    private Boolean readDependency;
    private Boolean readAdminGroups;
    private Boolean readPackageProtectionRule;
    private Boolean readAdminProjects;
    private Boolean readCode;
    private Boolean readRunners;
    private Boolean readSecurityAttribute;
    private Boolean readAdminSubscription;
    private Boolean readAdminMonitoring;
    private Boolean readAdminUsers;
    private Boolean readVulnerability;

    private GitLabMemberRoleBuilder() {}

    public static GitLabMemberRoleBuilder builder() {
        return new GitLabMemberRoleBuilder();
    }

    public static GitLabMemberRoleBuilder builder(final GitLabMemberRole from) {
        return new GitLabMemberRoleBuilder()
                .id(from.id())
                .groupId(from.groupId())
                .name(from.name())
                .description(from.description())
                .baseAccessLevel(from.baseAccessLevel())
                .applySecurityScanProfiles(from.applySecurityScanProfiles())
                .adminMergeRequest(from.adminMergeRequest())
                .archiveProject(from.archiveProject())
                .archiveSubgroup(from.archiveSubgroup())
                .adminAiCatalogItemConsumer(from.adminAiCatalogItemConsumer())
                .createSecurityScanProfiles(from.createSecurityScanProfiles())
                .destroyPackage(from.destroyPackage())
                .removeProject(from.removeProject())
                .deleteSecurityScanProfiles(from.deleteSecurityScanProfiles())
                .removeGroup(from.removeGroup())
                .dismissVulnerability(from.dismissVulnerability())
                .updateVulnerabilitySeverity(from.updateVulnerabilitySeverity())
                .updateVulnerabilityStatus(from.updateVulnerabilityStatus())
                .manageSecurityPolicyLink(from.manageSecurityPolicyLink())
                .adminAiCatalogItem(from.adminAiCatalogItem())
                .adminComplianceFramework(from.adminComplianceFramework())
                .adminCicdVariables(from.adminCicdVariables())
                .manageDeployTokens(from.manageDeployTokens())
                .manageGroupAccessTokens(from.manageGroupAccessTokens())
                .adminGroupMember(from.adminGroupMember())
                .adminIntegrations(from.adminIntegrations())
                .manageMergeRequestSettings(from.manageMergeRequestSettings())
                .manageProjectAccessTokens(from.manageProjectAccessTokens())
                .adminProtectedBranch(from.adminProtectedBranch())
                .adminProtectedEnvironments(from.adminProtectedEnvironments())
                .adminPushRules(from.adminPushRules())
                .adminRunners(from.adminRunners())
                .adminSecurityAttributes(from.adminSecurityAttributes())
                .adminTerraformState(from.adminTerraformState())
                .adminVulnerability(from.adminVulnerability())
                .adminWebHook(from.adminWebHook())
                .pullContainerImage(from.pullContainerImage())
                .pushContainerImage(from.pushContainerImage())
                .readAgentArtifacts(from.readAgentArtifacts())
                .readComplianceDashboard(from.readComplianceDashboard())
                .readSecurityScanProfiles(from.readSecurityScanProfiles())
                .readVirtualRegistry(from.readVirtualRegistry())
                .updateSecAiWorkflowSettings(from.updateSecAiWorkflowSettings())
                .updateSecurityScanProfiles(from.updateSecurityScanProfiles())
                .readAdminCicd(from.readAdminCicd())
                .readContainerRegistryProtectionRule(from.readContainerRegistryProtectionRule())
                .readCrmContact(from.readCrmContact())
                .readDependency(from.readDependency())
                .readAdminGroups(from.readAdminGroups())
                .readPackageProtectionRule(from.readPackageProtectionRule())
                .readAdminProjects(from.readAdminProjects())
                .readCode(from.readCode())
                .readRunners(from.readRunners())
                .readSecurityAttribute(from.readSecurityAttribute())
                .readAdminSubscription(from.readAdminSubscription())
                .readAdminMonitoring(from.readAdminMonitoring())
                .readAdminUsers(from.readAdminUsers())
                .readVulnerability(from.readVulnerability());
    }

    public GitLabMemberRoleBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabMemberRoleBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabMemberRoleBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabMemberRoleBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabMemberRoleBuilder baseAccessLevel(final GitLabMemberRoleBaseAccessLevel baseAccessLevel) {
        this.baseAccessLevel = baseAccessLevel;
        return this;
    }

    public GitLabMemberRoleBuilder applySecurityScanProfiles(final Boolean applySecurityScanProfiles) {
        this.applySecurityScanProfiles = applySecurityScanProfiles;
        return this;
    }

    public GitLabMemberRoleBuilder adminMergeRequest(final Boolean adminMergeRequest) {
        this.adminMergeRequest = adminMergeRequest;
        return this;
    }

    public GitLabMemberRoleBuilder archiveProject(final Boolean archiveProject) {
        this.archiveProject = archiveProject;
        return this;
    }

    public GitLabMemberRoleBuilder archiveSubgroup(final Boolean archiveSubgroup) {
        this.archiveSubgroup = archiveSubgroup;
        return this;
    }

    public GitLabMemberRoleBuilder adminAiCatalogItemConsumer(final Boolean adminAiCatalogItemConsumer) {
        this.adminAiCatalogItemConsumer = adminAiCatalogItemConsumer;
        return this;
    }

    public GitLabMemberRoleBuilder createSecurityScanProfiles(final Boolean createSecurityScanProfiles) {
        this.createSecurityScanProfiles = createSecurityScanProfiles;
        return this;
    }

    public GitLabMemberRoleBuilder destroyPackage(final Boolean destroyPackage) {
        this.destroyPackage = destroyPackage;
        return this;
    }

    public GitLabMemberRoleBuilder removeProject(final Boolean removeProject) {
        this.removeProject = removeProject;
        return this;
    }

    public GitLabMemberRoleBuilder deleteSecurityScanProfiles(final Boolean deleteSecurityScanProfiles) {
        this.deleteSecurityScanProfiles = deleteSecurityScanProfiles;
        return this;
    }

    public GitLabMemberRoleBuilder removeGroup(final Boolean removeGroup) {
        this.removeGroup = removeGroup;
        return this;
    }

    public GitLabMemberRoleBuilder dismissVulnerability(final Boolean dismissVulnerability) {
        this.dismissVulnerability = dismissVulnerability;
        return this;
    }

    public GitLabMemberRoleBuilder updateVulnerabilitySeverity(final Boolean updateVulnerabilitySeverity) {
        this.updateVulnerabilitySeverity = updateVulnerabilitySeverity;
        return this;
    }

    public GitLabMemberRoleBuilder updateVulnerabilityStatus(final Boolean updateVulnerabilityStatus) {
        this.updateVulnerabilityStatus = updateVulnerabilityStatus;
        return this;
    }

    public GitLabMemberRoleBuilder manageSecurityPolicyLink(final Boolean manageSecurityPolicyLink) {
        this.manageSecurityPolicyLink = manageSecurityPolicyLink;
        return this;
    }

    public GitLabMemberRoleBuilder adminAiCatalogItem(final Boolean adminAiCatalogItem) {
        this.adminAiCatalogItem = adminAiCatalogItem;
        return this;
    }

    public GitLabMemberRoleBuilder adminComplianceFramework(final Boolean adminComplianceFramework) {
        this.adminComplianceFramework = adminComplianceFramework;
        return this;
    }

    public GitLabMemberRoleBuilder adminCicdVariables(final Boolean adminCicdVariables) {
        this.adminCicdVariables = adminCicdVariables;
        return this;
    }

    public GitLabMemberRoleBuilder manageDeployTokens(final Boolean manageDeployTokens) {
        this.manageDeployTokens = manageDeployTokens;
        return this;
    }

    public GitLabMemberRoleBuilder manageGroupAccessTokens(final Boolean manageGroupAccessTokens) {
        this.manageGroupAccessTokens = manageGroupAccessTokens;
        return this;
    }

    public GitLabMemberRoleBuilder adminGroupMember(final Boolean adminGroupMember) {
        this.adminGroupMember = adminGroupMember;
        return this;
    }

    public GitLabMemberRoleBuilder adminIntegrations(final Boolean adminIntegrations) {
        this.adminIntegrations = adminIntegrations;
        return this;
    }

    public GitLabMemberRoleBuilder manageMergeRequestSettings(final Boolean manageMergeRequestSettings) {
        this.manageMergeRequestSettings = manageMergeRequestSettings;
        return this;
    }

    public GitLabMemberRoleBuilder manageProjectAccessTokens(final Boolean manageProjectAccessTokens) {
        this.manageProjectAccessTokens = manageProjectAccessTokens;
        return this;
    }

    public GitLabMemberRoleBuilder adminProtectedBranch(final Boolean adminProtectedBranch) {
        this.adminProtectedBranch = adminProtectedBranch;
        return this;
    }

    public GitLabMemberRoleBuilder adminProtectedEnvironments(final Boolean adminProtectedEnvironments) {
        this.adminProtectedEnvironments = adminProtectedEnvironments;
        return this;
    }

    public GitLabMemberRoleBuilder adminPushRules(final Boolean adminPushRules) {
        this.adminPushRules = adminPushRules;
        return this;
    }

    public GitLabMemberRoleBuilder adminRunners(final Boolean adminRunners) {
        this.adminRunners = adminRunners;
        return this;
    }

    public GitLabMemberRoleBuilder adminSecurityAttributes(final Boolean adminSecurityAttributes) {
        this.adminSecurityAttributes = adminSecurityAttributes;
        return this;
    }

    public GitLabMemberRoleBuilder adminTerraformState(final Boolean adminTerraformState) {
        this.adminTerraformState = adminTerraformState;
        return this;
    }

    public GitLabMemberRoleBuilder adminVulnerability(final Boolean adminVulnerability) {
        this.adminVulnerability = adminVulnerability;
        return this;
    }

    public GitLabMemberRoleBuilder adminWebHook(final Boolean adminWebHook) {
        this.adminWebHook = adminWebHook;
        return this;
    }

    public GitLabMemberRoleBuilder pullContainerImage(final Boolean pullContainerImage) {
        this.pullContainerImage = pullContainerImage;
        return this;
    }

    public GitLabMemberRoleBuilder pushContainerImage(final Boolean pushContainerImage) {
        this.pushContainerImage = pushContainerImage;
        return this;
    }

    public GitLabMemberRoleBuilder readAgentArtifacts(final Boolean readAgentArtifacts) {
        this.readAgentArtifacts = readAgentArtifacts;
        return this;
    }

    public GitLabMemberRoleBuilder readComplianceDashboard(final Boolean readComplianceDashboard) {
        this.readComplianceDashboard = readComplianceDashboard;
        return this;
    }

    public GitLabMemberRoleBuilder readSecurityScanProfiles(final Boolean readSecurityScanProfiles) {
        this.readSecurityScanProfiles = readSecurityScanProfiles;
        return this;
    }

    public GitLabMemberRoleBuilder readVirtualRegistry(final Boolean readVirtualRegistry) {
        this.readVirtualRegistry = readVirtualRegistry;
        return this;
    }

    public GitLabMemberRoleBuilder updateSecAiWorkflowSettings(final Boolean updateSecAiWorkflowSettings) {
        this.updateSecAiWorkflowSettings = updateSecAiWorkflowSettings;
        return this;
    }

    public GitLabMemberRoleBuilder updateSecurityScanProfiles(final Boolean updateSecurityScanProfiles) {
        this.updateSecurityScanProfiles = updateSecurityScanProfiles;
        return this;
    }

    public GitLabMemberRoleBuilder readAdminCicd(final Boolean readAdminCicd) {
        this.readAdminCicd = readAdminCicd;
        return this;
    }

    public GitLabMemberRoleBuilder readContainerRegistryProtectionRule(final Boolean readContainerRegistryProtectionRule) {
        this.readContainerRegistryProtectionRule = readContainerRegistryProtectionRule;
        return this;
    }

    public GitLabMemberRoleBuilder readCrmContact(final Boolean readCrmContact) {
        this.readCrmContact = readCrmContact;
        return this;
    }

    public GitLabMemberRoleBuilder readDependency(final Boolean readDependency) {
        this.readDependency = readDependency;
        return this;
    }

    public GitLabMemberRoleBuilder readAdminGroups(final Boolean readAdminGroups) {
        this.readAdminGroups = readAdminGroups;
        return this;
    }

    public GitLabMemberRoleBuilder readPackageProtectionRule(final Boolean readPackageProtectionRule) {
        this.readPackageProtectionRule = readPackageProtectionRule;
        return this;
    }

    public GitLabMemberRoleBuilder readAdminProjects(final Boolean readAdminProjects) {
        this.readAdminProjects = readAdminProjects;
        return this;
    }

    public GitLabMemberRoleBuilder readCode(final Boolean readCode) {
        this.readCode = readCode;
        return this;
    }

    public GitLabMemberRoleBuilder readRunners(final Boolean readRunners) {
        this.readRunners = readRunners;
        return this;
    }

    public GitLabMemberRoleBuilder readSecurityAttribute(final Boolean readSecurityAttribute) {
        this.readSecurityAttribute = readSecurityAttribute;
        return this;
    }

    public GitLabMemberRoleBuilder readAdminSubscription(final Boolean readAdminSubscription) {
        this.readAdminSubscription = readAdminSubscription;
        return this;
    }

    public GitLabMemberRoleBuilder readAdminMonitoring(final Boolean readAdminMonitoring) {
        this.readAdminMonitoring = readAdminMonitoring;
        return this;
    }

    public GitLabMemberRoleBuilder readAdminUsers(final Boolean readAdminUsers) {
        this.readAdminUsers = readAdminUsers;
        return this;
    }

    public GitLabMemberRoleBuilder readVulnerability(final Boolean readVulnerability) {
        this.readVulnerability = readVulnerability;
        return this;
    }

    public GitLabMemberRole build() {
        return new GitLabMemberRole(id, groupId, name, description, baseAccessLevel, applySecurityScanProfiles, adminMergeRequest, archiveProject, archiveSubgroup, adminAiCatalogItemConsumer, createSecurityScanProfiles, destroyPackage, removeProject, deleteSecurityScanProfiles, removeGroup, dismissVulnerability, updateVulnerabilitySeverity, updateVulnerabilityStatus, manageSecurityPolicyLink, adminAiCatalogItem, adminComplianceFramework, adminCicdVariables, manageDeployTokens, manageGroupAccessTokens, adminGroupMember, adminIntegrations, manageMergeRequestSettings, manageProjectAccessTokens, adminProtectedBranch, adminProtectedEnvironments, adminPushRules, adminRunners, adminSecurityAttributes, adminTerraformState, adminVulnerability, adminWebHook, pullContainerImage, pushContainerImage, readAgentArtifacts, readComplianceDashboard, readSecurityScanProfiles, readVirtualRegistry, updateSecAiWorkflowSettings, updateSecurityScanProfiles, readAdminCicd, readContainerRegistryProtectionRule, readCrmContact, readDependency, readAdminGroups, readPackageProtectionRule, readAdminProjects, readCode, readRunners, readSecurityAttribute, readAdminSubscription, readAdminMonitoring, readAdminUsers, readVulnerability);
    }
}
