package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsFeaturesFeatureFlagBuilder {

    private Long id;
    private String name;
    private Boolean active;
    private String path;
    private String reference;

    private GitLabWorkItemsFeaturesFeatureFlagBuilder() {}

    public static GitLabWorkItemsFeaturesFeatureFlagBuilder builder() {
        return new GitLabWorkItemsFeaturesFeatureFlagBuilder();
    }

    public static GitLabWorkItemsFeaturesFeatureFlagBuilder builder(final GitLabWorkItemsFeaturesFeatureFlag from) {
        return new GitLabWorkItemsFeaturesFeatureFlagBuilder()
                .id(from.id())
                .name(from.name())
                .active(from.active())
                .path(from.path())
                .reference(from.reference());
    }

    public GitLabWorkItemsFeaturesFeatureFlagBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemsFeaturesFeatureFlagBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWorkItemsFeaturesFeatureFlagBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabWorkItemsFeaturesFeatureFlagBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabWorkItemsFeaturesFeatureFlagBuilder reference(final String reference) {
        this.reference = reference;
        return this;
    }

    public GitLabWorkItemsFeaturesFeatureFlag build() {
        return new GitLabWorkItemsFeaturesFeatureFlag(id, name, active, path, reference);
    }
}
