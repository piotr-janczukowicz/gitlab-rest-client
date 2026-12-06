package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabWikiPageBuilder {

    private GitLabWikiFormat format;
    private String slug;
    private String title;
    private Long wikiPageMetaId;
    private String content;
    private String encoding;
    private Map<String, Object> frontMatter;

    private GitLabWikiPageBuilder() {}

    public static GitLabWikiPageBuilder builder() {
        return new GitLabWikiPageBuilder();
    }

    public static GitLabWikiPageBuilder builder(final GitLabWikiPage from) {
        return new GitLabWikiPageBuilder()
                .format(from.format())
                .slug(from.slug())
                .title(from.title())
                .wikiPageMetaId(from.wikiPageMetaId())
                .content(from.content())
                .encoding(from.encoding())
                .frontMatter(from.frontMatter());
    }

    public GitLabWikiPageBuilder format(final GitLabWikiFormat format) {
        this.format = format;
        return this;
    }

    public GitLabWikiPageBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitLabWikiPageBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWikiPageBuilder wikiPageMetaId(final Long wikiPageMetaId) {
        this.wikiPageMetaId = wikiPageMetaId;
        return this;
    }

    public GitLabWikiPageBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabWikiPageBuilder encoding(final String encoding) {
        this.encoding = encoding;
        return this;
    }

    public GitLabWikiPageBuilder frontMatter(final Map<String, Object> frontMatter) {
        this.frontMatter = frontMatter;
        return this;
    }

    public GitLabWikiPage build() {
        return new GitLabWikiPage(format, slug, title, wikiPageMetaId, content, encoding, frontMatter);
    }
}
