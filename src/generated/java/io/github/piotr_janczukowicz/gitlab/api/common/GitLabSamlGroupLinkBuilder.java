package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSamlGroupLinkBuilder {

    private String name;
    private GitLabAccessLevel accessLevel;
    private Long memberRoleId;
    private String provider;

    private GitLabSamlGroupLinkBuilder() {}

    public static GitLabSamlGroupLinkBuilder builder() {
        return new GitLabSamlGroupLinkBuilder();
    }

    public static GitLabSamlGroupLinkBuilder builder(final GitLabSamlGroupLink from) {
        return new GitLabSamlGroupLinkBuilder()
                .name(from.name())
                .accessLevel(from.accessLevel())
                .memberRoleId(from.memberRoleId())
                .provider(from.provider());
    }

    public GitLabSamlGroupLinkBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabSamlGroupLinkBuilder accessLevel(final GitLabAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabSamlGroupLinkBuilder memberRoleId(final Long memberRoleId) {
        this.memberRoleId = memberRoleId;
        return this;
    }

    public GitLabSamlGroupLinkBuilder provider(final String provider) {
        this.provider = provider;
        return this;
    }

    public GitLabSamlGroupLink build() {
        return new GitLabSamlGroupLink(name, accessLevel, memberRoleId, provider);
    }
}
