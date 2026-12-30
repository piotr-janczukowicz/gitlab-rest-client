package io.github.piotr_janczukowicz.gitlab.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOrganizationsCreatePayloadBuilder {

    private String name;
    private String path;
    private String description;
    private GitLabOrganizationsCreateVisibility visibility;

    private GitLabOrganizationsCreatePayloadBuilder() {}

    public static GitLabOrganizationsCreatePayloadBuilder builder() {
        return new GitLabOrganizationsCreatePayloadBuilder();
    }

    public static GitLabOrganizationsCreatePayloadBuilder builder(final GitLabOrganizationsCreatePayload from) {
        return new GitLabOrganizationsCreatePayloadBuilder()
                .name(from.name())
                .path(from.path())
                .description(from.description())
                .visibility(from.visibility());
    }

    public GitLabOrganizationsCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabOrganizationsCreatePayloadBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabOrganizationsCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabOrganizationsCreatePayloadBuilder visibility(final GitLabOrganizationsCreateVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabOrganizationsCreatePayload build() {
        return new GitLabOrganizationsCreatePayload(name, path, description, visibility);
    }
}
