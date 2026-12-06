package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMembershipBuilder {

    private String sourceId;
    private String sourceName;
    private String sourceType;
    private String accessLevel;

    private GitLabMembershipBuilder() {}

    public static GitLabMembershipBuilder builder() {
        return new GitLabMembershipBuilder();
    }

    public static GitLabMembershipBuilder builder(final GitLabMembership from) {
        return new GitLabMembershipBuilder()
                .sourceId(from.sourceId())
                .sourceName(from.sourceName())
                .sourceType(from.sourceType())
                .accessLevel(from.accessLevel());
    }

    public GitLabMembershipBuilder sourceId(final String sourceId) {
        this.sourceId = sourceId;
        return this;
    }

    public GitLabMembershipBuilder sourceName(final String sourceName) {
        this.sourceName = sourceName;
        return this;
    }

    public GitLabMembershipBuilder sourceType(final String sourceType) {
        this.sourceType = sourceType;
        return this;
    }

    public GitLabMembershipBuilder accessLevel(final String accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabMembership build() {
        return new GitLabMembership(sourceId, sourceName, sourceType, accessLevel);
    }
}
