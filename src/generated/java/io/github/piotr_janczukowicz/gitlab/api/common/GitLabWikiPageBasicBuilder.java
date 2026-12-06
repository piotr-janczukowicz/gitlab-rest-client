package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWikiPageBasicBuilder {

    private GitLabWikiFormat format;
    private String slug;
    private String title;
    private Long wikiPageMetaId;

    private GitLabWikiPageBasicBuilder() {}

    public static GitLabWikiPageBasicBuilder builder() {
        return new GitLabWikiPageBasicBuilder();
    }

    public static GitLabWikiPageBasicBuilder builder(final GitLabWikiPageBasic from) {
        return new GitLabWikiPageBasicBuilder()
                .format(from.format())
                .slug(from.slug())
                .title(from.title())
                .wikiPageMetaId(from.wikiPageMetaId());
    }

    public GitLabWikiPageBasicBuilder format(final GitLabWikiFormat format) {
        this.format = format;
        return this;
    }

    public GitLabWikiPageBasicBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitLabWikiPageBasicBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWikiPageBasicBuilder wikiPageMetaId(final Long wikiPageMetaId) {
        this.wikiPageMetaId = wikiPageMetaId;
        return this;
    }

    public GitLabWikiPageBasic build() {
        return new GitLabWikiPageBasic(format, slug, title, wikiPageMetaId);
    }
}
