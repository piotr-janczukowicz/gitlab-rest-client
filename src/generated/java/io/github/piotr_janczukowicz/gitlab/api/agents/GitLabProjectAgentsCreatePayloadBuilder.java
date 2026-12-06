package io.github.piotr_janczukowicz.gitlab.api.agents;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectAgentsCreatePayloadBuilder {

    private String name;

    private GitLabProjectAgentsCreatePayloadBuilder() {}

    public static GitLabProjectAgentsCreatePayloadBuilder builder() {
        return new GitLabProjectAgentsCreatePayloadBuilder();
    }

    public static GitLabProjectAgentsCreatePayloadBuilder builder(final GitLabProjectAgentsCreatePayload from) {
        return new GitLabProjectAgentsCreatePayloadBuilder()
                .name(from.name());
    }

    public GitLabProjectAgentsCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectAgentsCreatePayload build() {
        return new GitLabProjectAgentsCreatePayload(name);
    }
}
