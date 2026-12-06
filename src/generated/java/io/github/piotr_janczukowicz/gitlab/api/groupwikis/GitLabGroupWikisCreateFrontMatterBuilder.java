package io.github.piotr_janczukowicz.gitlab.api.groupwikis;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWikisCreateFrontMatterBuilder {

    private String title;

    private GitLabGroupWikisCreateFrontMatterBuilder() {}

    public static GitLabGroupWikisCreateFrontMatterBuilder builder() {
        return new GitLabGroupWikisCreateFrontMatterBuilder();
    }

    public static GitLabGroupWikisCreateFrontMatterBuilder builder(final GitLabGroupWikisCreateFrontMatter from) {
        return new GitLabGroupWikisCreateFrontMatterBuilder()
                .title(from.title());
    }

    public GitLabGroupWikisCreateFrontMatterBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabGroupWikisCreateFrontMatter build() {
        return new GitLabGroupWikisCreateFrontMatter(title);
    }
}
