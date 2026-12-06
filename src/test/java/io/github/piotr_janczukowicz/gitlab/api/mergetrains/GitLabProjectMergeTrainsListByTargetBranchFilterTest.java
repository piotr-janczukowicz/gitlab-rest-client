package io.github.piotr_janczukowicz.gitlab.api.mergetrains;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectMergeTrainsListByTargetBranchFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectMergeTrainsListByTargetBranchFilter filter =
                GitLabProjectMergeTrainsListByTargetBranchFilterBuilder.builder()
                        .scope(GitLabProjectMergeTrainsListByTargetBranchScope.ACTIVE)
                        .sort(GitLabProjectMergeTrainsListByTargetBranchSort.ASC)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("scope", "active"), Map.entry("sort", "asc"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectMergeTrainsListByTargetBranchFilter filter =
                GitLabProjectMergeTrainsListByTargetBranchFilterBuilder.builder()
                        .scope(GitLabProjectMergeTrainsListByTargetBranchScope.ACTIVE)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("scope", "active"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectMergeTrainsListByTargetBranchFilter filter =
                GitLabProjectMergeTrainsListByTargetBranchFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
