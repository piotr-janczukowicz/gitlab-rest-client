package io.github.piotr_janczukowicz.gitlab.api.rubygems;

import java.util.List;

public final class RubyGemsCatalogFixtures {

    private RubyGemsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectRubyGemsGetApiV1DependenciesFilter projectRubyGemsGetApiV1DependenciesFilter() {
        return GitLabProjectRubyGemsGetApiV1DependenciesFilterBuilder.builder()
                .gems(List.of("gem"))
                .build();
    }
}
