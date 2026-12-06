package io.github.piotr_janczukowicz.gitlab.api.members;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupMembersStatePayloadBuilder {

    private GitLabGroupMembersState state;

    private GitLabGroupMembersStatePayloadBuilder() {}

    public static GitLabGroupMembersStatePayloadBuilder builder() {
        return new GitLabGroupMembersStatePayloadBuilder();
    }

    public static GitLabGroupMembersStatePayloadBuilder builder(final GitLabGroupMembersStatePayload from) {
        return new GitLabGroupMembersStatePayloadBuilder()
                .state(from.state());
    }

    public GitLabGroupMembersStatePayloadBuilder state(final GitLabGroupMembersState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupMembersStatePayload build() {
        return new GitLabGroupMembersStatePayload(state);
    }
}
