package io.github.piotr_janczukowicz.gitlab.api.projectforks;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;

@Generated
public final class GitLabProjectForksCreatePayloadBuilder {

    private String namespace;
    private Long namespaceId;
    private String namespacePath;
    private String path;
    private String name;
    private String description;
    private GitLabVisibility visibility;
    private Boolean mrDefaultTargetSelf;
    private String branches;

    private GitLabProjectForksCreatePayloadBuilder() {}

    public static GitLabProjectForksCreatePayloadBuilder builder() {
        return new GitLabProjectForksCreatePayloadBuilder();
    }

    public static GitLabProjectForksCreatePayloadBuilder builder(final GitLabProjectForksCreatePayload from) {
        return new GitLabProjectForksCreatePayloadBuilder()
                .namespace(from.namespace())
                .namespaceId(from.namespaceId())
                .namespacePath(from.namespacePath())
                .path(from.path())
                .name(from.name())
                .description(from.description())
                .visibility(from.visibility())
                .mrDefaultTargetSelf(from.mrDefaultTargetSelf())
                .branches(from.branches());
    }

    public GitLabProjectForksCreatePayloadBuilder namespace(final String namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitLabProjectForksCreatePayloadBuilder namespaceId(final Long namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabProjectForksCreatePayloadBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabProjectForksCreatePayloadBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabProjectForksCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectForksCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectForksCreatePayloadBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabProjectForksCreatePayloadBuilder mrDefaultTargetSelf(final Boolean mrDefaultTargetSelf) {
        this.mrDefaultTargetSelf = mrDefaultTargetSelf;
        return this;
    }

    public GitLabProjectForksCreatePayloadBuilder branches(final String branches) {
        this.branches = branches;
        return this;
    }

    public GitLabProjectForksCreatePayload build() {
        return new GitLabProjectForksCreatePayload(namespace, namespaceId, namespacePath, path, name, description, visibility, mrDefaultTargetSelf, branches);
    }
}
