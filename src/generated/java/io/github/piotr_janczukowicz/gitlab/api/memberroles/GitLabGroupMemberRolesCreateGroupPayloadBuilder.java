package io.github.piotr_janczukowicz.gitlab.api.memberroles;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupMemberRolesCreateGroupPayloadBuilder {

    private GitLabGroupMemberRolesCreateGroupBaseAccessLevel baseAccessLevel;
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

    private GitLabGroupMemberRolesCreateGroupPayloadBuilder() {}

    public static GitLabGroupMemberRolesCreateGroupPayloadBuilder builder() {
        return new GitLabGroupMemberRolesCreateGroupPayloadBuilder();
    }

    public static GitLabGroupMemberRolesCreateGroupPayloadBuilder builder(final GitLabGroupMemberRolesCreateGroupPayload from) {
        return new GitLabGroupMemberRolesCreateGroupPayloadBuilder()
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

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder baseAccessLevel(final GitLabGroupMemberRolesCreateGroupBaseAccessLevel baseAccessLevel) {
        this.baseAccessLevel = baseAccessLevel;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder applySecurityScanProfiles(final Boolean applySecurityScanProfiles) {
        this.applySecurityScanProfiles = applySecurityScanProfiles;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder adminMergeRequest(final Boolean adminMergeRequest) {
        this.adminMergeRequest = adminMergeRequest;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder archiveProject(final Boolean archiveProject) {
        this.archiveProject = archiveProject;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder archiveSubgroup(final Boolean archiveSubgroup) {
        this.archiveSubgroup = archiveSubgroup;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder adminAiCatalogItemConsumer(final Boolean adminAiCatalogItemConsumer) {
        this.adminAiCatalogItemConsumer = adminAiCatalogItemConsumer;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder createSecurityScanProfiles(final Boolean createSecurityScanProfiles) {
        this.createSecurityScanProfiles = createSecurityScanProfiles;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder destroyPackage(final Boolean destroyPackage) {
        this.destroyPackage = destroyPackage;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder removeProject(final Boolean removeProject) {
        this.removeProject = removeProject;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder deleteSecurityScanProfiles(final Boolean deleteSecurityScanProfiles) {
        this.deleteSecurityScanProfiles = deleteSecurityScanProfiles;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder removeGroup(final Boolean removeGroup) {
        this.removeGroup = removeGroup;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder dismissVulnerability(final Boolean dismissVulnerability) {
        this.dismissVulnerability = dismissVulnerability;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder updateVulnerabilitySeverity(final Boolean updateVulnerabilitySeverity) {
        this.updateVulnerabilitySeverity = updateVulnerabilitySeverity;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder updateVulnerabilityStatus(final Boolean updateVulnerabilityStatus) {
        this.updateVulnerabilityStatus = updateVulnerabilityStatus;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder manageSecurityPolicyLink(final Boolean manageSecurityPolicyLink) {
        this.manageSecurityPolicyLink = manageSecurityPolicyLink;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder adminAiCatalogItem(final Boolean adminAiCatalogItem) {
        this.adminAiCatalogItem = adminAiCatalogItem;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder adminComplianceFramework(final Boolean adminComplianceFramework) {
        this.adminComplianceFramework = adminComplianceFramework;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder adminCicdVariables(final Boolean adminCicdVariables) {
        this.adminCicdVariables = adminCicdVariables;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder manageDeployTokens(final Boolean manageDeployTokens) {
        this.manageDeployTokens = manageDeployTokens;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder manageGroupAccessTokens(final Boolean manageGroupAccessTokens) {
        this.manageGroupAccessTokens = manageGroupAccessTokens;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder adminGroupMember(final Boolean adminGroupMember) {
        this.adminGroupMember = adminGroupMember;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder adminIntegrations(final Boolean adminIntegrations) {
        this.adminIntegrations = adminIntegrations;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder manageMergeRequestSettings(final Boolean manageMergeRequestSettings) {
        this.manageMergeRequestSettings = manageMergeRequestSettings;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder manageProjectAccessTokens(final Boolean manageProjectAccessTokens) {
        this.manageProjectAccessTokens = manageProjectAccessTokens;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder adminProtectedBranch(final Boolean adminProtectedBranch) {
        this.adminProtectedBranch = adminProtectedBranch;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder adminProtectedEnvironments(final Boolean adminProtectedEnvironments) {
        this.adminProtectedEnvironments = adminProtectedEnvironments;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder adminPushRules(final Boolean adminPushRules) {
        this.adminPushRules = adminPushRules;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder adminRunners(final Boolean adminRunners) {
        this.adminRunners = adminRunners;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder adminSecurityAttributes(final Boolean adminSecurityAttributes) {
        this.adminSecurityAttributes = adminSecurityAttributes;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder adminTerraformState(final Boolean adminTerraformState) {
        this.adminTerraformState = adminTerraformState;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder adminVulnerability(final Boolean adminVulnerability) {
        this.adminVulnerability = adminVulnerability;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder adminWebHook(final Boolean adminWebHook) {
        this.adminWebHook = adminWebHook;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder pullContainerImage(final Boolean pullContainerImage) {
        this.pullContainerImage = pullContainerImage;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder pushContainerImage(final Boolean pushContainerImage) {
        this.pushContainerImage = pushContainerImage;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder readAgentArtifacts(final Boolean readAgentArtifacts) {
        this.readAgentArtifacts = readAgentArtifacts;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder readComplianceDashboard(final Boolean readComplianceDashboard) {
        this.readComplianceDashboard = readComplianceDashboard;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder readSecurityScanProfiles(final Boolean readSecurityScanProfiles) {
        this.readSecurityScanProfiles = readSecurityScanProfiles;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder readVirtualRegistry(final Boolean readVirtualRegistry) {
        this.readVirtualRegistry = readVirtualRegistry;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder updateSecAiWorkflowSettings(final Boolean updateSecAiWorkflowSettings) {
        this.updateSecAiWorkflowSettings = updateSecAiWorkflowSettings;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder updateSecurityScanProfiles(final Boolean updateSecurityScanProfiles) {
        this.updateSecurityScanProfiles = updateSecurityScanProfiles;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder readAdminCicd(final Boolean readAdminCicd) {
        this.readAdminCicd = readAdminCicd;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder readContainerRegistryProtectionRule(final Boolean readContainerRegistryProtectionRule) {
        this.readContainerRegistryProtectionRule = readContainerRegistryProtectionRule;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder readCrmContact(final Boolean readCrmContact) {
        this.readCrmContact = readCrmContact;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder readDependency(final Boolean readDependency) {
        this.readDependency = readDependency;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder readAdminGroups(final Boolean readAdminGroups) {
        this.readAdminGroups = readAdminGroups;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder readPackageProtectionRule(final Boolean readPackageProtectionRule) {
        this.readPackageProtectionRule = readPackageProtectionRule;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder readAdminProjects(final Boolean readAdminProjects) {
        this.readAdminProjects = readAdminProjects;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder readCode(final Boolean readCode) {
        this.readCode = readCode;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder readRunners(final Boolean readRunners) {
        this.readRunners = readRunners;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder readSecurityAttribute(final Boolean readSecurityAttribute) {
        this.readSecurityAttribute = readSecurityAttribute;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder readAdminSubscription(final Boolean readAdminSubscription) {
        this.readAdminSubscription = readAdminSubscription;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder readAdminMonitoring(final Boolean readAdminMonitoring) {
        this.readAdminMonitoring = readAdminMonitoring;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder readAdminUsers(final Boolean readAdminUsers) {
        this.readAdminUsers = readAdminUsers;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayloadBuilder readVulnerability(final Boolean readVulnerability) {
        this.readVulnerability = readVulnerability;
        return this;
    }

    public GitLabGroupMemberRolesCreateGroupPayload build() {
        return new GitLabGroupMemberRolesCreateGroupPayload(baseAccessLevel, name, description, applySecurityScanProfiles, adminMergeRequest, archiveProject, archiveSubgroup, adminAiCatalogItemConsumer, createSecurityScanProfiles, destroyPackage, removeProject, deleteSecurityScanProfiles, removeGroup, dismissVulnerability, updateVulnerabilitySeverity, updateVulnerabilityStatus, manageSecurityPolicyLink, adminAiCatalogItem, adminComplianceFramework, adminCicdVariables, manageDeployTokens, manageGroupAccessTokens, adminGroupMember, adminIntegrations, manageMergeRequestSettings, manageProjectAccessTokens, adminProtectedBranch, adminProtectedEnvironments, adminPushRules, adminRunners, adminSecurityAttributes, adminTerraformState, adminVulnerability, adminWebHook, pullContainerImage, pushContainerImage, readAgentArtifacts, readComplianceDashboard, readSecurityScanProfiles, readVirtualRegistry, updateSecAiWorkflowSettings, updateSecurityScanProfiles, readAdminCicd, readContainerRegistryProtectionRule, readCrmContact, readDependency, readAdminGroups, readPackageProtectionRule, readAdminProjects, readCode, readRunners, readSecurityAttribute, readAdminSubscription, readAdminMonitoring, readAdminUsers, readVulnerability);
    }
}
