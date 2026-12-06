package io.github.piotr_janczukowicz.gitlab.api.projectwikis;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWikisListFilterBuilder {

    private Boolean withContent;

    private GitLabProjectWikisListFilterBuilder() {}

    public static GitLabProjectWikisListFilterBuilder builder() {
        return new GitLabProjectWikisListFilterBuilder();
    }

    public static GitLabProjectWikisListFilterBuilder builder(final GitLabProjectWikisListFilter from) {
        return new GitLabProjectWikisListFilterBuilder()
                .withContent(from.withContent());
    }

    public GitLabProjectWikisListFilterBuilder withContent(final Boolean withContent) {
        this.withContent = withContent;
        return this;
    }

    public GitLabProjectWikisListFilter build() {
        return new GitLabProjectWikisListFilter(withContent);
    }
}
