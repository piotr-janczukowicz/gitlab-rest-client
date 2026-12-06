package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabActiveContextActivateConnectionPayloadBuilder {

    private long connectionId;

    private GitLabActiveContextActivateConnectionPayloadBuilder() {}

    public static GitLabActiveContextActivateConnectionPayloadBuilder builder() {
        return new GitLabActiveContextActivateConnectionPayloadBuilder();
    }

    public static GitLabActiveContextActivateConnectionPayloadBuilder builder(final GitLabActiveContextActivateConnectionPayload from) {
        return new GitLabActiveContextActivateConnectionPayloadBuilder()
                .connectionId(from.connectionId());
    }

    public GitLabActiveContextActivateConnectionPayloadBuilder connectionId(final long connectionId) {
        this.connectionId = connectionId;
        return this;
    }

    public GitLabActiveContextActivateConnectionPayload build() {
        return new GitLabActiveContextActivateConnectionPayload(connectionId);
    }
}
