package io.github.piotr_janczukowicz.gitlab.api.groupwikis;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabWikiFormat;

public final class GroupWikisCatalogFixtures {

    private GroupWikisCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupWikisCreateFrontMatter groupWikisCreateFrontMatter() {
        return GitLabGroupWikisCreateFrontMatterBuilder.builder().title("title").build();
    }

    public static GitLabGroupWikisCreatePayload groupWikisCreatePayload() {
        return GitLabGroupWikisCreatePayloadBuilder.builder()
                .title("title")
                .frontMatter(groupWikisCreateFrontMatter())
                .content("content")
                .format(GitLabWikiFormat.MARKDOWN)
                .build();
    }

    public static GitLabGroupWikisGetFilter groupWikisGetFilter() {
        return GitLabGroupWikisGetFilterBuilder.builder()
                .version("version")
                .renderHtml(true)
                .build();
    }

    public static GitLabGroupWikisListFilter groupWikisListFilter() {
        return GitLabGroupWikisListFilterBuilder.builder().withContent(true).build();
    }

    public static GitLabGroupWikisUpdateFrontMatter groupWikisUpdateFrontMatter() {
        return GitLabGroupWikisUpdateFrontMatterBuilder.builder().title("title").build();
    }

    public static GitLabGroupWikisUpdatePayload groupWikisUpdatePayload() {
        return GitLabGroupWikisUpdatePayloadBuilder.builder()
                .title("title")
                .frontMatter(groupWikisUpdateFrontMatter())
                .build();
    }
}
