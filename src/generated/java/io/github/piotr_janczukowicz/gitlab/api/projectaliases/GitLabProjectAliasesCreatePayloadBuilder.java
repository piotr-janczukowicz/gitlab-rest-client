package io.github.piotr_janczukowicz.gitlab.api.projectaliases;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectAliasesCreatePayloadBuilder {

    private String projectId;
    private String name;

    private GitLabProjectAliasesCreatePayloadBuilder() {}

    public static GitLabProjectAliasesCreatePayloadBuilder builder() {
        return new GitLabProjectAliasesCreatePayloadBuilder();
    }

    public static GitLabProjectAliasesCreatePayloadBuilder builder(final GitLabProjectAliasesCreatePayload from) {
        return new GitLabProjectAliasesCreatePayloadBuilder()
                .projectId(from.projectId())
                .name(from.name());
    }

    public GitLabProjectAliasesCreatePayloadBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabProjectAliasesCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectAliasesCreatePayload build() {
        return new GitLabProjectAliasesCreatePayload(projectId, name);
    }
}
