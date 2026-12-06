package io.github.piotr_janczukowicz.gitlab.api.memberroles;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupMemberRolesCreateAdminMemberRolePayloadBuilder {

    private String name;
    private String description;
    private Boolean readAdminCicd;
    private Boolean readAdminGroups;
    private Boolean readAdminProjects;
    private Boolean readAdminSubscription;
    private Boolean readAdminMonitoring;
    private Boolean readAdminUsers;

    private GitLabGroupMemberRolesCreateAdminMemberRolePayloadBuilder() {}

    public static GitLabGroupMemberRolesCreateAdminMemberRolePayloadBuilder builder() {
        return new GitLabGroupMemberRolesCreateAdminMemberRolePayloadBuilder();
    }

    public static GitLabGroupMemberRolesCreateAdminMemberRolePayloadBuilder builder(final GitLabGroupMemberRolesCreateAdminMemberRolePayload from) {
        return new GitLabGroupMemberRolesCreateAdminMemberRolePayloadBuilder()
                .name(from.name())
                .description(from.description())
                .readAdminCicd(from.readAdminCicd())
                .readAdminGroups(from.readAdminGroups())
                .readAdminProjects(from.readAdminProjects())
                .readAdminSubscription(from.readAdminSubscription())
                .readAdminMonitoring(from.readAdminMonitoring())
                .readAdminUsers(from.readAdminUsers());
    }

    public GitLabGroupMemberRolesCreateAdminMemberRolePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupMemberRolesCreateAdminMemberRolePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupMemberRolesCreateAdminMemberRolePayloadBuilder readAdminCicd(final Boolean readAdminCicd) {
        this.readAdminCicd = readAdminCicd;
        return this;
    }

    public GitLabGroupMemberRolesCreateAdminMemberRolePayloadBuilder readAdminGroups(final Boolean readAdminGroups) {
        this.readAdminGroups = readAdminGroups;
        return this;
    }

    public GitLabGroupMemberRolesCreateAdminMemberRolePayloadBuilder readAdminProjects(final Boolean readAdminProjects) {
        this.readAdminProjects = readAdminProjects;
        return this;
    }

    public GitLabGroupMemberRolesCreateAdminMemberRolePayloadBuilder readAdminSubscription(final Boolean readAdminSubscription) {
        this.readAdminSubscription = readAdminSubscription;
        return this;
    }

    public GitLabGroupMemberRolesCreateAdminMemberRolePayloadBuilder readAdminMonitoring(final Boolean readAdminMonitoring) {
        this.readAdminMonitoring = readAdminMonitoring;
        return this;
    }

    public GitLabGroupMemberRolesCreateAdminMemberRolePayloadBuilder readAdminUsers(final Boolean readAdminUsers) {
        this.readAdminUsers = readAdminUsers;
        return this;
    }

    public GitLabGroupMemberRolesCreateAdminMemberRolePayload build() {
        return new GitLabGroupMemberRolesCreateAdminMemberRolePayload(name, description, readAdminCicd, readAdminGroups, readAdminProjects, readAdminSubscription, readAdminMonitoring, readAdminUsers);
    }
}
