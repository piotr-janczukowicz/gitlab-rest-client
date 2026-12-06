package io.github.piotr_janczukowicz.gitlab.api.projectwikis;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabWikiFormat;

@Generated
public final class GitLabProjectWikisCreatePayloadBuilder {

    private String title;
    private GitLabProjectWikisCreateFrontMatter frontMatter;
    private String content;
    private GitLabWikiFormat format;

    private GitLabProjectWikisCreatePayloadBuilder() {}

    public static GitLabProjectWikisCreatePayloadBuilder builder() {
        return new GitLabProjectWikisCreatePayloadBuilder();
    }

    public static GitLabProjectWikisCreatePayloadBuilder builder(final GitLabProjectWikisCreatePayload from) {
        return new GitLabProjectWikisCreatePayloadBuilder()
                .title(from.title())
                .frontMatter(from.frontMatter())
                .content(from.content())
                .format(from.format());
    }

    public GitLabProjectWikisCreatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabProjectWikisCreatePayloadBuilder frontMatter(final GitLabProjectWikisCreateFrontMatter frontMatter) {
        this.frontMatter = frontMatter;
        return this;
    }

    public GitLabProjectWikisCreatePayloadBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabProjectWikisCreatePayloadBuilder format(final GitLabWikiFormat format) {
        this.format = format;
        return this;
    }

    public GitLabProjectWikisCreatePayload build() {
        return new GitLabProjectWikisCreatePayload(title, frontMatter, content, format);
    }
}
