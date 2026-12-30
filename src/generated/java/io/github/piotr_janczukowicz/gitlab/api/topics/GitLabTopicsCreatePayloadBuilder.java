package io.github.piotr_janczukowicz.gitlab.api.topics;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTopicsCreatePayloadBuilder {

    private String name;
    private String title;
    private String description;
    private Long organizationId;

    private GitLabTopicsCreatePayloadBuilder() {}

    public static GitLabTopicsCreatePayloadBuilder builder() {
        return new GitLabTopicsCreatePayloadBuilder();
    }

    public static GitLabTopicsCreatePayloadBuilder builder(final GitLabTopicsCreatePayload from) {
        return new GitLabTopicsCreatePayloadBuilder()
                .name(from.name())
                .title(from.title())
                .description(from.description())
                .organizationId(from.organizationId());
    }

    public GitLabTopicsCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabTopicsCreatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabTopicsCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabTopicsCreatePayloadBuilder organizationId(final Long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabTopicsCreatePayload build() {
        return new GitLabTopicsCreatePayload(name, title, description, organizationId);
    }
}
