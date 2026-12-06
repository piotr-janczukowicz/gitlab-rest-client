package io.github.piotr_janczukowicz.gitlab.api.projectwikis;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWikisUpdateFrontMatterBuilder {

    private String title;

    private GitLabProjectWikisUpdateFrontMatterBuilder() {}

    public static GitLabProjectWikisUpdateFrontMatterBuilder builder() {
        return new GitLabProjectWikisUpdateFrontMatterBuilder();
    }

    public static GitLabProjectWikisUpdateFrontMatterBuilder builder(final GitLabProjectWikisUpdateFrontMatter from) {
        return new GitLabProjectWikisUpdateFrontMatterBuilder()
                .title(from.title());
    }

    public GitLabProjectWikisUpdateFrontMatterBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabProjectWikisUpdateFrontMatter build() {
        return new GitLabProjectWikisUpdateFrontMatter(title);
    }
}
