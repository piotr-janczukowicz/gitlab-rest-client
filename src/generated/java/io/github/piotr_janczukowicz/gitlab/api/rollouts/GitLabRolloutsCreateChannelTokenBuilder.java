package io.github.piotr_janczukowicz.gitlab.api.rollouts;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRolloutsCreateChannelTokenBuilder {

    private String channelName;
    private String token;

    private GitLabRolloutsCreateChannelTokenBuilder() {}

    public static GitLabRolloutsCreateChannelTokenBuilder builder() {
        return new GitLabRolloutsCreateChannelTokenBuilder();
    }

    public static GitLabRolloutsCreateChannelTokenBuilder builder(final GitLabRolloutsCreateChannelToken from) {
        return new GitLabRolloutsCreateChannelTokenBuilder()
                .channelName(from.channelName())
                .token(from.token());
    }

    public GitLabRolloutsCreateChannelTokenBuilder channelName(final String channelName) {
        this.channelName = channelName;
        return this;
    }

    public GitLabRolloutsCreateChannelTokenBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabRolloutsCreateChannelToken build() {
        return new GitLabRolloutsCreateChannelToken(channelName, token);
    }
}
