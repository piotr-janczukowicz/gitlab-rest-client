package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabIdentityDetailBuilder {

    private String externUid;
    private Long userId;
    private Boolean active;

    private GitLabIdentityDetailBuilder() {}

    public static GitLabIdentityDetailBuilder builder() {
        return new GitLabIdentityDetailBuilder();
    }

    public static GitLabIdentityDetailBuilder builder(final GitLabIdentityDetail from) {
        return new GitLabIdentityDetailBuilder()
                .externUid(from.externUid())
                .userId(from.userId())
                .active(from.active());
    }

    public GitLabIdentityDetailBuilder externUid(final String externUid) {
        this.externUid = externUid;
        return this;
    }

    public GitLabIdentityDetailBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabIdentityDetailBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabIdentityDetail build() {
        return new GitLabIdentityDetail(externUid, userId, active);
    }
}
