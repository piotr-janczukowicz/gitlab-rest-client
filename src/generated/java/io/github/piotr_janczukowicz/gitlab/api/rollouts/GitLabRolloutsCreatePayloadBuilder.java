package io.github.piotr_janczukowicz.gitlab.api.rollouts;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabRolloutsCreatePayloadBuilder {

    private String topic;
    private String type;
    private GitLabRolloutsCreateData data;
    private Map<String, Object> value;
    private List<GitLabRolloutsCreateChannelToken> channelTokens;

    private GitLabRolloutsCreatePayloadBuilder() {}

    public static GitLabRolloutsCreatePayloadBuilder builder() {
        return new GitLabRolloutsCreatePayloadBuilder();
    }

    public static GitLabRolloutsCreatePayloadBuilder builder(final GitLabRolloutsCreatePayload from) {
        return new GitLabRolloutsCreatePayloadBuilder()
                .topic(from.topic())
                .type(from.type())
                .data(from.data())
                .value(from.value())
                .channelTokens(from.channelTokens());
    }

    public GitLabRolloutsCreatePayloadBuilder topic(final String topic) {
        this.topic = topic;
        return this;
    }

    public GitLabRolloutsCreatePayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabRolloutsCreatePayloadBuilder data(final GitLabRolloutsCreateData data) {
        this.data = data;
        return this;
    }

    public GitLabRolloutsCreatePayloadBuilder value(final Map<String, Object> value) {
        this.value = value;
        return this;
    }

    public GitLabRolloutsCreatePayloadBuilder channelTokens(final List<GitLabRolloutsCreateChannelToken> channelTokens) {
        this.channelTokens = channelTokens;
        return this;
    }

    public GitLabRolloutsCreatePayload build() {
        return new GitLabRolloutsCreatePayload(topic, type, data, value, channelTokens);
    }
}
