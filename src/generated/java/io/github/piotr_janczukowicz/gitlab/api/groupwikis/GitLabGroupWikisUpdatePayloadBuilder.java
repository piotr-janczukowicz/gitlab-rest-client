package io.github.piotr_janczukowicz.gitlab.api.groupwikis;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabWikiFormat;

@Generated
public final class GitLabGroupWikisUpdatePayloadBuilder {

    private String title;
    private GitLabGroupWikisUpdateFrontMatter frontMatter;
    private String content;
    private GitLabWikiFormat format;

    private GitLabGroupWikisUpdatePayloadBuilder() {}

    public static GitLabGroupWikisUpdatePayloadBuilder builder() {
        return new GitLabGroupWikisUpdatePayloadBuilder();
    }

    public static GitLabGroupWikisUpdatePayloadBuilder builder(final GitLabGroupWikisUpdatePayload from) {
        return new GitLabGroupWikisUpdatePayloadBuilder()
                .title(from.title())
                .frontMatter(from.frontMatter())
                .content(from.content())
                .format(from.format());
    }

    public GitLabGroupWikisUpdatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabGroupWikisUpdatePayloadBuilder frontMatter(final GitLabGroupWikisUpdateFrontMatter frontMatter) {
        this.frontMatter = frontMatter;
        return this;
    }

    public GitLabGroupWikisUpdatePayloadBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabGroupWikisUpdatePayloadBuilder format(final GitLabWikiFormat format) {
        this.format = format;
        return this;
    }

    public GitLabGroupWikisUpdatePayload build() {
        return new GitLabGroupWikisUpdatePayload(title, frontMatter, content, format);
    }
}
