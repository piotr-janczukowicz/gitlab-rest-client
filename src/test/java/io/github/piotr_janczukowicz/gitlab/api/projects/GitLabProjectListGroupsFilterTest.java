package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectListGroupsFilterTest {

    @Test
    void constructor_shouldCopySkipGroups_whenSourceChanges() {
        final List<Integer> source = new ArrayList<>(List.of(1));
        final GitLabProjectListGroupsFilter value = GitLabProjectListGroupsFilterBuilder.builder(
                        GitLabProjectListGroupsFilterBuilder.builder()
                                .search("search")
                                .skipGroups(List.of(1))
                                .withShared(true)
                                .sharedVisibleOnly(true)
                                .sharedMinAccessLevel(GitLabProjectListGroupsSharedMinAccessLevel.GUEST)
                                .build())
                .skipGroups(source)
                .build();

        source.clear();

        assertThat(value.skipGroups()).isEqualTo(List.of(1));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectListGroupsFilter filter = GitLabProjectListGroupsFilterBuilder.builder()
                .search("search")
                .skipGroups(List.of(1))
                .withShared(true)
                .sharedVisibleOnly(true)
                .sharedMinAccessLevel(GitLabProjectListGroupsSharedMinAccessLevel.GUEST)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("search", "search"),
                        Map.entry("skip_groups", "1"),
                        Map.entry("with_shared", "true"),
                        Map.entry("shared_visible_only", "true"),
                        Map.entry("shared_min_access_level", "10"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectListGroupsFilter filter =
                GitLabProjectListGroupsFilterBuilder.builder().search("search").build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("search", "search"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectListGroupsFilter filter = GitLabProjectListGroupsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenSkipGroupsHasTwo() {
        final GitLabProjectListGroupsFilter filter = GitLabProjectListGroupsFilterBuilder.builder(
                        GitLabProjectListGroupsFilter.empty())
                .skipGroups(List.of(1, 2))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("skip_groups", "1,2");
    }
}
