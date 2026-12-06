package io.github.piotr_janczukowicz.gitlab.api.groupwikis;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWikisListFilterBuilder {

    private Boolean withContent;

    private GitLabGroupWikisListFilterBuilder() {}

    public static GitLabGroupWikisListFilterBuilder builder() {
        return new GitLabGroupWikisListFilterBuilder();
    }

    public static GitLabGroupWikisListFilterBuilder builder(final GitLabGroupWikisListFilter from) {
        return new GitLabGroupWikisListFilterBuilder()
                .withContent(from.withContent());
    }

    public GitLabGroupWikisListFilterBuilder withContent(final Boolean withContent) {
        this.withContent = withContent;
        return this;
    }

    public GitLabGroupWikisListFilter build() {
        return new GitLabGroupWikisListFilter(withContent);
    }
}
