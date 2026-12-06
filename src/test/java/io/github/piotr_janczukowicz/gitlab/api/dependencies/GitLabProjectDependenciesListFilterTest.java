package io.github.piotr_janczukowicz.gitlab.api.dependencies;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectDependenciesListFilterTest {

    @Test
    void constructor_shouldCopyPackageManager_whenSourceChanges() {
        final List<GitLabProjectDependenciesListPackageManager> source =
                new ArrayList<>(List.of(GitLabProjectDependenciesListPackageManager.BUNDLER));
        final GitLabProjectDependenciesListFilter value = GitLabProjectDependenciesListFilterBuilder.builder(
                        GitLabProjectDependenciesListFilterBuilder.builder()
                                .packageManager(List.of(GitLabProjectDependenciesListPackageManager.BUNDLER))
                                .build())
                .packageManager(source)
                .build();

        source.clear();

        assertThat(value.packageManager()).isEqualTo(List.of(GitLabProjectDependenciesListPackageManager.BUNDLER));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectDependenciesListFilter filter = GitLabProjectDependenciesListFilterBuilder.builder()
                .packageManager(List.of(GitLabProjectDependenciesListPackageManager.BUNDLER))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("package_manager", "bundler"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectDependenciesListFilter filter = GitLabProjectDependenciesListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
