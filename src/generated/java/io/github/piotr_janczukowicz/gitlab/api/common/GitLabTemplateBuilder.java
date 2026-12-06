package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTemplateBuilder {

    private String name;
    private String content;

    private GitLabTemplateBuilder() {}

    public static GitLabTemplateBuilder builder() {
        return new GitLabTemplateBuilder();
    }

    public static GitLabTemplateBuilder builder(final GitLabTemplate from) {
        return new GitLabTemplateBuilder()
                .name(from.name())
                .content(from.content());
    }

    public GitLabTemplateBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabTemplateBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabTemplate build() {
        return new GitLabTemplate(name, content);
    }
}
