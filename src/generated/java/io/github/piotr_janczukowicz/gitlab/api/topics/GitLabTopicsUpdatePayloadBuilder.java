package io.github.piotr_janczukowicz.gitlab.api.topics;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTopicsUpdatePayloadBuilder {

    private String name;
    private String title;
    private String description;

    private GitLabTopicsUpdatePayloadBuilder() {}

    public static GitLabTopicsUpdatePayloadBuilder builder() {
        return new GitLabTopicsUpdatePayloadBuilder();
    }

    public static GitLabTopicsUpdatePayloadBuilder builder(final GitLabTopicsUpdatePayload from) {
        return new GitLabTopicsUpdatePayloadBuilder()
                .name(from.name())
                .title(from.title())
                .description(from.description());
    }

    public GitLabTopicsUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabTopicsUpdatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabTopicsUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabTopicsUpdatePayload build() {
        return new GitLabTopicsUpdatePayload(name, title, description);
    }
}
