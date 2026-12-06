package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabFeatureFlagBasicUserListBuilder {

    private Long id;
    private Long iid;
    private String name;
    private String userXids;

    private GitLabFeatureFlagBasicUserListBuilder() {}

    public static GitLabFeatureFlagBasicUserListBuilder builder() {
        return new GitLabFeatureFlagBasicUserListBuilder();
    }

    public static GitLabFeatureFlagBasicUserListBuilder builder(final GitLabFeatureFlagBasicUserList from) {
        return new GitLabFeatureFlagBasicUserListBuilder()
                .id(from.id())
                .iid(from.iid())
                .name(from.name())
                .userXids(from.userXids());
    }

    public GitLabFeatureFlagBasicUserListBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabFeatureFlagBasicUserListBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabFeatureFlagBasicUserListBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabFeatureFlagBasicUserListBuilder userXids(final String userXids) {
        this.userXids = userXids;
        return this;
    }

    public GitLabFeatureFlagBasicUserList build() {
        return new GitLabFeatureFlagBasicUserList(id, iid, name, userXids);
    }
}
