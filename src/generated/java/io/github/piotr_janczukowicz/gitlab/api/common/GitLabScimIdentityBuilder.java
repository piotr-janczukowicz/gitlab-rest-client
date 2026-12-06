package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabScimIdentityBuilder {

    private String externUid;
    private Long groupId;
    private Boolean active;

    private GitLabScimIdentityBuilder() {}

    public static GitLabScimIdentityBuilder builder() {
        return new GitLabScimIdentityBuilder();
    }

    public static GitLabScimIdentityBuilder builder(final GitLabScimIdentity from) {
        return new GitLabScimIdentityBuilder()
                .externUid(from.externUid())
                .groupId(from.groupId())
                .active(from.active());
    }

    public GitLabScimIdentityBuilder externUid(final String externUid) {
        this.externUid = externUid;
        return this;
    }

    public GitLabScimIdentityBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabScimIdentityBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabScimIdentity build() {
        return new GitLabScimIdentity(externUid, groupId, active);
    }
}
