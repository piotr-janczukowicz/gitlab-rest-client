package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTemplateListBuilder {

    private String key;
    private String name;

    private GitLabTemplateListBuilder() {}

    public static GitLabTemplateListBuilder builder() {
        return new GitLabTemplateListBuilder();
    }

    public static GitLabTemplateListBuilder builder(final GitLabTemplateList from) {
        return new GitLabTemplateListBuilder()
                .key(from.key())
                .name(from.name());
    }

    public GitLabTemplateListBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabTemplateListBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabTemplateList build() {
        return new GitLabTemplateList(key, name);
    }
}
