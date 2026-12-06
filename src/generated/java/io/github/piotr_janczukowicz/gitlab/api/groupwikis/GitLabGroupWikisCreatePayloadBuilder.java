package io.github.piotr_janczukowicz.gitlab.api.groupwikis;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabWikiFormat;

@Generated
public final class GitLabGroupWikisCreatePayloadBuilder {

    private String title;
    private GitLabGroupWikisCreateFrontMatter frontMatter;
    private String content;
    private GitLabWikiFormat format;

    private GitLabGroupWikisCreatePayloadBuilder() {}

    public static GitLabGroupWikisCreatePayloadBuilder builder() {
        return new GitLabGroupWikisCreatePayloadBuilder();
    }

    public static GitLabGroupWikisCreatePayloadBuilder builder(final GitLabGroupWikisCreatePayload from) {
        return new GitLabGroupWikisCreatePayloadBuilder()
                .title(from.title())
                .frontMatter(from.frontMatter())
                .content(from.content())
                .format(from.format());
    }

    public GitLabGroupWikisCreatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabGroupWikisCreatePayloadBuilder frontMatter(final GitLabGroupWikisCreateFrontMatter frontMatter) {
        this.frontMatter = frontMatter;
        return this;
    }

    public GitLabGroupWikisCreatePayloadBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabGroupWikisCreatePayloadBuilder format(final GitLabWikiFormat format) {
        this.format = format;
        return this;
    }

    public GitLabGroupWikisCreatePayload build() {
        return new GitLabGroupWikisCreatePayload(title, frontMatter, content, format);
    }
}
