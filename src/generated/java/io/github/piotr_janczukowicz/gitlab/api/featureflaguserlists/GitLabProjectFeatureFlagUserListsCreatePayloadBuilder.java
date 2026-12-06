package io.github.piotr_janczukowicz.gitlab.api.featureflaguserlists;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectFeatureFlagUserListsCreatePayloadBuilder {

    private String name;
    private String userXids;

    private GitLabProjectFeatureFlagUserListsCreatePayloadBuilder() {}

    public static GitLabProjectFeatureFlagUserListsCreatePayloadBuilder builder() {
        return new GitLabProjectFeatureFlagUserListsCreatePayloadBuilder();
    }

    public static GitLabProjectFeatureFlagUserListsCreatePayloadBuilder builder(final GitLabProjectFeatureFlagUserListsCreatePayload from) {
        return new GitLabProjectFeatureFlagUserListsCreatePayloadBuilder()
                .name(from.name())
                .userXids(from.userXids());
    }

    public GitLabProjectFeatureFlagUserListsCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectFeatureFlagUserListsCreatePayloadBuilder userXids(final String userXids) {
        this.userXids = userXids;
        return this;
    }

    public GitLabProjectFeatureFlagUserListsCreatePayload build() {
        return new GitLabProjectFeatureFlagUserListsCreatePayload(name, userXids);
    }
}
