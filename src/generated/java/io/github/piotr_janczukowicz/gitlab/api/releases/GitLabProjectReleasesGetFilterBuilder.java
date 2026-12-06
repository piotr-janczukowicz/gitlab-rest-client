package io.github.piotr_janczukowicz.gitlab.api.releases;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectReleasesGetFilterBuilder {

    private Boolean includeHtmlDescription;

    private GitLabProjectReleasesGetFilterBuilder() {}

    public static GitLabProjectReleasesGetFilterBuilder builder() {
        return new GitLabProjectReleasesGetFilterBuilder();
    }

    public static GitLabProjectReleasesGetFilterBuilder builder(final GitLabProjectReleasesGetFilter from) {
        return new GitLabProjectReleasesGetFilterBuilder()
                .includeHtmlDescription(from.includeHtmlDescription());
    }

    public GitLabProjectReleasesGetFilterBuilder includeHtmlDescription(final Boolean includeHtmlDescription) {
        this.includeHtmlDescription = includeHtmlDescription;
        return this;
    }

    public GitLabProjectReleasesGetFilter build() {
        return new GitLabProjectReleasesGetFilter(includeHtmlDescription);
    }
}
