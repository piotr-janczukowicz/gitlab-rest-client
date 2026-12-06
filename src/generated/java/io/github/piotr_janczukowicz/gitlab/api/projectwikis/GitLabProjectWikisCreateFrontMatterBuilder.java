package io.github.piotr_janczukowicz.gitlab.api.projectwikis;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWikisCreateFrontMatterBuilder {

    private String title;

    private GitLabProjectWikisCreateFrontMatterBuilder() {}

    public static GitLabProjectWikisCreateFrontMatterBuilder builder() {
        return new GitLabProjectWikisCreateFrontMatterBuilder();
    }

    public static GitLabProjectWikisCreateFrontMatterBuilder builder(final GitLabProjectWikisCreateFrontMatter from) {
        return new GitLabProjectWikisCreateFrontMatterBuilder()
                .title(from.title());
    }

    public GitLabProjectWikisCreateFrontMatterBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabProjectWikisCreateFrontMatter build() {
        return new GitLabProjectWikisCreateFrontMatter(title);
    }
}
