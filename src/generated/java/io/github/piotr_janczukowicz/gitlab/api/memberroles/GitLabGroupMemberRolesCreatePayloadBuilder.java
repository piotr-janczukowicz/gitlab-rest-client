package io.github.piotr_janczukowicz.gitlab.api.memberroles;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupMemberRolesCreatePayloadBuilder {

    private GitLabGroupMemberRolesCreateBaseAccessLevel baseAccessLevel;
    private String name;
    private String description;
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

    private GitLabGroupMemberRolesCreatePayloadBuilder() {}

    public static GitLabGroupMemberRolesCreatePayloadBuilder builder() {
        return new GitLabGroupMemberRolesCreatePayloadBuilder();
    }

    public static GitLabGroupMemberRolesCreatePayloadBuilder builder(final GitLabGroupMemberRolesCreatePayload from) {
        return new GitLabGroupMemberRolesCreatePayloadBuilder()
                .baseAccessLevel(from.baseAccessLevel())
                .name(from.name())
                .description(from.description())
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

    public GitLabGroupMemberRolesCreatePayloadBuilder baseAccessLevel(final GitLabGroupMemberRolesCreateBaseAccessLevel baseAccessLevel) {
        this.baseAccessLevel = baseAccessLevel;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder applySecurityScanProfiles(final Boolean applySecurityScanProfiles) {
        this.applySecurityScanProfiles = applySecurityScanProfiles;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder adminMergeRequest(final Boolean adminMergeRequest) {
        this.adminMergeRequest = adminMergeRequest;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder archiveProject(final Boolean archiveProject) {
        this.archiveProject = archiveProject;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder archiveSubgroup(final Boolean archiveSubgroup) {
        this.archiveSubgroup = archiveSubgroup;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder adminAiCatalogItemConsumer(final Boolean adminAiCatalogItemConsumer) {
        this.adminAiCatalogItemConsumer = adminAiCatalogItemConsumer;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder createSecurityScanProfiles(final Boolean createSecurityScanProfiles) {
        this.createSecurityScanProfiles = createSecurityScanProfiles;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder destroyPackage(final Boolean destroyPackage) {
        this.destroyPackage = destroyPackage;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder removeProject(final Boolean removeProject) {
        this.removeProject = removeProject;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder deleteSecurityScanProfiles(final Boolean deleteSecurityScanProfiles) {
        this.deleteSecurityScanProfiles = deleteSecurityScanProfiles;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder removeGroup(final Boolean removeGroup) {
        this.removeGroup = removeGroup;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder dismissVulnerability(final Boolean dismissVulnerability) {
        this.dismissVulnerability = dismissVulnerability;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder updateVulnerabilitySeverity(final Boolean updateVulnerabilitySeverity) {
        this.updateVulnerabilitySeverity = updateVulnerabilitySeverity;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder updateVulnerabilityStatus(final Boolean updateVulnerabilityStatus) {
        this.updateVulnerabilityStatus = updateVulnerabilityStatus;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder manageSecurityPolicyLink(final Boolean manageSecurityPolicyLink) {
        this.manageSecurityPolicyLink = manageSecurityPolicyLink;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder adminAiCatalogItem(final Boolean adminAiCatalogItem) {
        this.adminAiCatalogItem = adminAiCatalogItem;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder adminComplianceFramework(final Boolean adminComplianceFramework) {
        this.adminComplianceFramework = adminComplianceFramework;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder adminCicdVariables(final Boolean adminCicdVariables) {
        this.adminCicdVariables = adminCicdVariables;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder manageDeployTokens(final Boolean manageDeployTokens) {
        this.manageDeployTokens = manageDeployTokens;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder manageGroupAccessTokens(final Boolean manageGroupAccessTokens) {
        this.manageGroupAccessTokens = manageGroupAccessTokens;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder adminGroupMember(final Boolean adminGroupMember) {
        this.adminGroupMember = adminGroupMember;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder adminIntegrations(final Boolean adminIntegrations) {
        this.adminIntegrations = adminIntegrations;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder manageMergeRequestSettings(final Boolean manageMergeRequestSettings) {
        this.manageMergeRequestSettings = manageMergeRequestSettings;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder manageProjectAccessTokens(final Boolean manageProjectAccessTokens) {
        this.manageProjectAccessTokens = manageProjectAccessTokens;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder adminProtectedBranch(final Boolean adminProtectedBranch) {
        this.adminProtectedBranch = adminProtectedBranch;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder adminProtectedEnvironments(final Boolean adminProtectedEnvironments) {
        this.adminProtectedEnvironments = adminProtectedEnvironments;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder adminPushRules(final Boolean adminPushRules) {
        this.adminPushRules = adminPushRules;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder adminRunners(final Boolean adminRunners) {
        this.adminRunners = adminRunners;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder adminSecurityAttributes(final Boolean adminSecurityAttributes) {
        this.adminSecurityAttributes = adminSecurityAttributes;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder adminTerraformState(final Boolean adminTerraformState) {
        this.adminTerraformState = adminTerraformState;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder adminVulnerability(final Boolean adminVulnerability) {
        this.adminVulnerability = adminVulnerability;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder adminWebHook(final Boolean adminWebHook) {
        this.adminWebHook = adminWebHook;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder pullContainerImage(final Boolean pullContainerImage) {
        this.pullContainerImage = pullContainerImage;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder pushContainerImage(final Boolean pushContainerImage) {
        this.pushContainerImage = pushContainerImage;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder readAgentArtifacts(final Boolean readAgentArtifacts) {
        this.readAgentArtifacts = readAgentArtifacts;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder readComplianceDashboard(final Boolean readComplianceDashboard) {
        this.readComplianceDashboard = readComplianceDashboard;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder readSecurityScanProfiles(final Boolean readSecurityScanProfiles) {
        this.readSecurityScanProfiles = readSecurityScanProfiles;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder readVirtualRegistry(final Boolean readVirtualRegistry) {
        this.readVirtualRegistry = readVirtualRegistry;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder updateSecAiWorkflowSettings(final Boolean updateSecAiWorkflowSettings) {
        this.updateSecAiWorkflowSettings = updateSecAiWorkflowSettings;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder updateSecurityScanProfiles(final Boolean updateSecurityScanProfiles) {
        this.updateSecurityScanProfiles = updateSecurityScanProfiles;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder readAdminCicd(final Boolean readAdminCicd) {
        this.readAdminCicd = readAdminCicd;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder readContainerRegistryProtectionRule(final Boolean readContainerRegistryProtectionRule) {
        this.readContainerRegistryProtectionRule = readContainerRegistryProtectionRule;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder readCrmContact(final Boolean readCrmContact) {
        this.readCrmContact = readCrmContact;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder readDependency(final Boolean readDependency) {
        this.readDependency = readDependency;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder readAdminGroups(final Boolean readAdminGroups) {
        this.readAdminGroups = readAdminGroups;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder readPackageProtectionRule(final Boolean readPackageProtectionRule) {
        this.readPackageProtectionRule = readPackageProtectionRule;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder readAdminProjects(final Boolean readAdminProjects) {
        this.readAdminProjects = readAdminProjects;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder readCode(final Boolean readCode) {
        this.readCode = readCode;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder readRunners(final Boolean readRunners) {
        this.readRunners = readRunners;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder readSecurityAttribute(final Boolean readSecurityAttribute) {
        this.readSecurityAttribute = readSecurityAttribute;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder readAdminSubscription(final Boolean readAdminSubscription) {
        this.readAdminSubscription = readAdminSubscription;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder readAdminMonitoring(final Boolean readAdminMonitoring) {
        this.readAdminMonitoring = readAdminMonitoring;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder readAdminUsers(final Boolean readAdminUsers) {
        this.readAdminUsers = readAdminUsers;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayloadBuilder readVulnerability(final Boolean readVulnerability) {
        this.readVulnerability = readVulnerability;
        return this;
    }

    public GitLabGroupMemberRolesCreatePayload build() {
        return new GitLabGroupMemberRolesCreatePayload(baseAccessLevel, name, description, applySecurityScanProfiles, adminMergeRequest, archiveProject, archiveSubgroup, adminAiCatalogItemConsumer, createSecurityScanProfiles, destroyPackage, removeProject, deleteSecurityScanProfiles, removeGroup, dismissVulnerability, updateVulnerabilitySeverity, updateVulnerabilityStatus, manageSecurityPolicyLink, adminAiCatalogItem, adminComplianceFramework, adminCicdVariables, manageDeployTokens, manageGroupAccessTokens, adminGroupMember, adminIntegrations, manageMergeRequestSettings, manageProjectAccessTokens, adminProtectedBranch, adminProtectedEnvironments, adminPushRules, adminRunners, adminSecurityAttributes, adminTerraformState, adminVulnerability, adminWebHook, pullContainerImage, pushContainerImage, readAgentArtifacts, readComplianceDashboard, readSecurityScanProfiles, readVirtualRegistry, updateSecAiWorkflowSettings, updateSecurityScanProfiles, readAdminCicd, readContainerRegistryProtectionRule, readCrmContact, readDependency, readAdminGroups, readPackageProtectionRule, readAdminProjects, readCode, readRunners, readSecurityAttribute, readAdminSubscription, readAdminMonitoring, readAdminUsers, readVulnerability);
    }
}
