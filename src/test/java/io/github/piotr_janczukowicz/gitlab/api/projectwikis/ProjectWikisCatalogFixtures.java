package io.github.piotr_janczukowicz.gitlab.api.projectwikis;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabWikiFormat;

public final class ProjectWikisCatalogFixtures {

    private ProjectWikisCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectWikisCreateFrontMatter projectWikisCreateFrontMatter() {
        return GitLabProjectWikisCreateFrontMatterBuilder.builder()
                .title("title")
                .build();
    }

    public static GitLabProjectWikisCreatePayload projectWikisCreatePayload() {
        return GitLabProjectWikisCreatePayloadBuilder.builder()
                .title("title")
                .frontMatter(projectWikisCreateFrontMatter())
                .content("content")
                .format(GitLabWikiFormat.MARKDOWN)
                .build();
    }

    public static GitLabProjectWikisGetFilter projectWikisGetFilter() {
        return GitLabProjectWikisGetFilterBuilder.builder()
                .version("version")
                .renderHtml(true)
                .build();
    }

    public static GitLabProjectWikisListFilter projectWikisListFilter() {
        return GitLabProjectWikisListFilterBuilder.builder().withContent(true).build();
    }

    public static GitLabProjectWikisUpdateFrontMatter projectWikisUpdateFrontMatter() {
        return GitLabProjectWikisUpdateFrontMatterBuilder.builder()
                .title("title")
                .build();
    }

    public static GitLabProjectWikisUpdatePayload projectWikisUpdatePayload() {
        return GitLabProjectWikisUpdatePayloadBuilder.builder()
                .title("title")
                .frontMatter(projectWikisUpdateFrontMatter())
                .build();
    }
}
