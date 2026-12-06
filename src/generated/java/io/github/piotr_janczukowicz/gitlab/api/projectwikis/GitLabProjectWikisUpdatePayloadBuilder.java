package io.github.piotr_janczukowicz.gitlab.api.projectwikis;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabWikiFormat;

@Generated
public final class GitLabProjectWikisUpdatePayloadBuilder {

    private String title;
    private GitLabProjectWikisUpdateFrontMatter frontMatter;
    private String content;
    private GitLabWikiFormat format;

    private GitLabProjectWikisUpdatePayloadBuilder() {}

    public static GitLabProjectWikisUpdatePayloadBuilder builder() {
        return new GitLabProjectWikisUpdatePayloadBuilder();
    }

    public static GitLabProjectWikisUpdatePayloadBuilder builder(final GitLabProjectWikisUpdatePayload from) {
        return new GitLabProjectWikisUpdatePayloadBuilder()
                .title(from.title())
                .frontMatter(from.frontMatter())
                .content(from.content())
                .format(from.format());
    }

    public GitLabProjectWikisUpdatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabProjectWikisUpdatePayloadBuilder frontMatter(final GitLabProjectWikisUpdateFrontMatter frontMatter) {
        this.frontMatter = frontMatter;
        return this;
    }

    public GitLabProjectWikisUpdatePayloadBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabProjectWikisUpdatePayloadBuilder format(final GitLabWikiFormat format) {
        this.format = format;
        return this;
    }

    public GitLabProjectWikisUpdatePayload build() {
        return new GitLabProjectWikisUpdatePayload(title, frontMatter, content, format);
    }
}
