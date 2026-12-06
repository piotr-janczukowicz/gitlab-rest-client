package io.github.piotr_janczukowicz.gitlab.api.featureflaguserlists;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectFeatureFlagUserListsUpdatePayloadBuilder {

    private String name;
    private String userXids;

    private GitLabProjectFeatureFlagUserListsUpdatePayloadBuilder() {}

    public static GitLabProjectFeatureFlagUserListsUpdatePayloadBuilder builder() {
        return new GitLabProjectFeatureFlagUserListsUpdatePayloadBuilder();
    }

    public static GitLabProjectFeatureFlagUserListsUpdatePayloadBuilder builder(final GitLabProjectFeatureFlagUserListsUpdatePayload from) {
        return new GitLabProjectFeatureFlagUserListsUpdatePayloadBuilder()
                .name(from.name())
                .userXids(from.userXids());
    }

    public GitLabProjectFeatureFlagUserListsUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectFeatureFlagUserListsUpdatePayloadBuilder userXids(final String userXids) {
        this.userXids = userXids;
        return this;
    }

    public GitLabProjectFeatureFlagUserListsUpdatePayload build() {
        return new GitLabProjectFeatureFlagUserListsUpdatePayload(name, userXids);
    }
}
