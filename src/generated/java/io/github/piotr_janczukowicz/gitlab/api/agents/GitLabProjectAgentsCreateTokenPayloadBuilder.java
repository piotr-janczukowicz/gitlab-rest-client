package io.github.piotr_janczukowicz.gitlab.api.agents;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectAgentsCreateTokenPayloadBuilder {

    private String name;
    private String description;

    private GitLabProjectAgentsCreateTokenPayloadBuilder() {}

    public static GitLabProjectAgentsCreateTokenPayloadBuilder builder() {
        return new GitLabProjectAgentsCreateTokenPayloadBuilder();
    }

    public static GitLabProjectAgentsCreateTokenPayloadBuilder builder(final GitLabProjectAgentsCreateTokenPayload from) {
        return new GitLabProjectAgentsCreateTokenPayloadBuilder()
                .name(from.name())
                .description(from.description());
    }

    public GitLabProjectAgentsCreateTokenPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectAgentsCreateTokenPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectAgentsCreateTokenPayload build() {
        return new GitLabProjectAgentsCreateTokenPayload(name, description);
    }
}
