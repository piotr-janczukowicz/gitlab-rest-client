package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabActiveContextDeactivateConnectionPayloadBuilder {

    private Long connectionId;

    private GitLabActiveContextDeactivateConnectionPayloadBuilder() {}

    public static GitLabActiveContextDeactivateConnectionPayloadBuilder builder() {
        return new GitLabActiveContextDeactivateConnectionPayloadBuilder();
    }

    public static GitLabActiveContextDeactivateConnectionPayloadBuilder builder(final GitLabActiveContextDeactivateConnectionPayload from) {
        return new GitLabActiveContextDeactivateConnectionPayloadBuilder()
                .connectionId(from.connectionId());
    }

    public GitLabActiveContextDeactivateConnectionPayloadBuilder connectionId(final Long connectionId) {
        this.connectionId = connectionId;
        return this;
    }

    public GitLabActiveContextDeactivateConnectionPayload build() {
        return new GitLabActiveContextDeactivateConnectionPayload(connectionId);
    }
}
