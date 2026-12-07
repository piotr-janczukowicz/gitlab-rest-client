package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsTypeBuilder {

    private Long id;
    private String name;
    private String iconName;

    private GitLabWorkItemsTypeBuilder() {}

    public static GitLabWorkItemsTypeBuilder builder() {
        return new GitLabWorkItemsTypeBuilder();
    }

    public static GitLabWorkItemsTypeBuilder builder(final GitLabWorkItemsType from) {
        return new GitLabWorkItemsTypeBuilder()
                .id(from.id())
                .name(from.name())
                .iconName(from.iconName());
    }

    public GitLabWorkItemsTypeBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemsTypeBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWorkItemsTypeBuilder iconName(final String iconName) {
        this.iconName = iconName;
        return this;
    }

    public GitLabWorkItemsType build() {
        return new GitLabWorkItemsType(id, name, iconName);
    }
}
