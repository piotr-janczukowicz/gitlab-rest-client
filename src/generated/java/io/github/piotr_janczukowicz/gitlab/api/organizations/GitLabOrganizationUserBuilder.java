package io.github.piotr_janczukowicz.gitlab.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOrganizationUserBuilder {

    private Long userId;
    private String username;
    private Boolean bot;
    private String accessLevel;

    private GitLabOrganizationUserBuilder() {}

    public static GitLabOrganizationUserBuilder builder() {
        return new GitLabOrganizationUserBuilder();
    }

    public static GitLabOrganizationUserBuilder builder(final GitLabOrganizationUser from) {
        return new GitLabOrganizationUserBuilder()
                .userId(from.userId())
                .username(from.username())
                .bot(from.bot())
                .accessLevel(from.accessLevel());
    }

    public GitLabOrganizationUserBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabOrganizationUserBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabOrganizationUserBuilder bot(final Boolean bot) {
        this.bot = bot;
        return this;
    }

    public GitLabOrganizationUserBuilder accessLevel(final String accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabOrganizationUser build() {
        return new GitLabOrganizationUser(userId, username, bot, accessLevel);
    }
}
