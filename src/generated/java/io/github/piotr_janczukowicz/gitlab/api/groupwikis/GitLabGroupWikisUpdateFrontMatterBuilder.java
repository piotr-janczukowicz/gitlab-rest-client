package io.github.piotr_janczukowicz.gitlab.api.groupwikis;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWikisUpdateFrontMatterBuilder {

    private String title;

    private GitLabGroupWikisUpdateFrontMatterBuilder() {}

    public static GitLabGroupWikisUpdateFrontMatterBuilder builder() {
        return new GitLabGroupWikisUpdateFrontMatterBuilder();
    }

    public static GitLabGroupWikisUpdateFrontMatterBuilder builder(final GitLabGroupWikisUpdateFrontMatter from) {
        return new GitLabGroupWikisUpdateFrontMatterBuilder()
                .title(from.title());
    }

    public GitLabGroupWikisUpdateFrontMatterBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabGroupWikisUpdateFrontMatter build() {
        return new GitLabGroupWikisUpdateFrontMatter(title);
    }
}
