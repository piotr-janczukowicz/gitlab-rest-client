package io.github.piotr_janczukowicz.gitlab.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOrganizationsCreateUserPayloadBuilder {

    private Long userId;
    private String username;
    private GitLabOrganizationsCreateUserAccessLevel accessLevel;

    private GitLabOrganizationsCreateUserPayloadBuilder() {}

    public static GitLabOrganizationsCreateUserPayloadBuilder builder() {
        return new GitLabOrganizationsCreateUserPayloadBuilder();
    }

    public static GitLabOrganizationsCreateUserPayloadBuilder builder(final GitLabOrganizationsCreateUserPayload from) {
        return new GitLabOrganizationsCreateUserPayloadBuilder()
                .userId(from.userId())
                .username(from.username())
                .accessLevel(from.accessLevel());
    }

    public GitLabOrganizationsCreateUserPayloadBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabOrganizationsCreateUserPayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabOrganizationsCreateUserPayloadBuilder accessLevel(final GitLabOrganizationsCreateUserAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabOrganizationsCreateUserPayload build() {
        return new GitLabOrganizationsCreateUserPayload(userId, username, accessLevel);
    }
}
