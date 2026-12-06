package io.github.piotr_janczukowicz.gitlab.api.groupenterpriseusers;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupEnterpriseUsersUpdatePayloadBuilder {

    private String name;
    private String email;
    private Integer projectsLimit;
    private Boolean canCreateGroup;

    private GitLabGroupEnterpriseUsersUpdatePayloadBuilder() {}

    public static GitLabGroupEnterpriseUsersUpdatePayloadBuilder builder() {
        return new GitLabGroupEnterpriseUsersUpdatePayloadBuilder();
    }

    public static GitLabGroupEnterpriseUsersUpdatePayloadBuilder builder(final GitLabGroupEnterpriseUsersUpdatePayload from) {
        return new GitLabGroupEnterpriseUsersUpdatePayloadBuilder()
                .name(from.name())
                .email(from.email())
                .projectsLimit(from.projectsLimit())
                .canCreateGroup(from.canCreateGroup());
    }

    public GitLabGroupEnterpriseUsersUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupEnterpriseUsersUpdatePayloadBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabGroupEnterpriseUsersUpdatePayloadBuilder projectsLimit(final Integer projectsLimit) {
        this.projectsLimit = projectsLimit;
        return this;
    }

    public GitLabGroupEnterpriseUsersUpdatePayloadBuilder canCreateGroup(final Boolean canCreateGroup) {
        this.canCreateGroup = canCreateGroup;
        return this;
    }

    public GitLabGroupEnterpriseUsersUpdatePayload build() {
        return new GitLabGroupEnterpriseUsersUpdatePayload(name, email, projectsLimit, canCreateGroup);
    }
}
