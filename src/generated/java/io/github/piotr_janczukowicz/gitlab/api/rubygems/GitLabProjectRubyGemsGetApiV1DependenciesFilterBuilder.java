package io.github.piotr_janczukowicz.gitlab.api.rubygems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectRubyGemsGetApiV1DependenciesFilterBuilder {

    private List<String> gems;

    private GitLabProjectRubyGemsGetApiV1DependenciesFilterBuilder() {}

    public static GitLabProjectRubyGemsGetApiV1DependenciesFilterBuilder builder() {
        return new GitLabProjectRubyGemsGetApiV1DependenciesFilterBuilder();
    }

    public static GitLabProjectRubyGemsGetApiV1DependenciesFilterBuilder builder(final GitLabProjectRubyGemsGetApiV1DependenciesFilter from) {
        return new GitLabProjectRubyGemsGetApiV1DependenciesFilterBuilder()
                .gems(from.gems());
    }

    public GitLabProjectRubyGemsGetApiV1DependenciesFilterBuilder gems(final List<String> gems) {
        this.gems = gems;
        return this;
    }

    public GitLabProjectRubyGemsGetApiV1DependenciesFilter build() {
        return new GitLabProjectRubyGemsGetApiV1DependenciesFilter(gems);
    }
}
