package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectListUsersFilterTest {

    @Test
    void constructor_shouldCopySkipUsers_whenSourceChanges() {
        final List<Integer> source = new ArrayList<>(List.of(1));
        final GitLabProjectListUsersFilter value = GitLabProjectListUsersFilterBuilder.builder(
                        GitLabProjectListUsersFilterBuilder.builder()
                                .search("search")
                                .skipUsers(List.of(1))
                                .build())
                .skipUsers(source)
                .build();

        source.clear();

        assertThat(value.skipUsers()).isEqualTo(List.of(1));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectListUsersFilter filter = GitLabProjectListUsersFilterBuilder.builder()
                .search("search")
                .skipUsers(List.of(1))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("search", "search"), Map.entry("skip_users", "1"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectListUsersFilter filter =
                GitLabProjectListUsersFilterBuilder.builder().search("search").build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("search", "search"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectListUsersFilter filter = GitLabProjectListUsersFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenSkipUsersHasTwo() {
        final GitLabProjectListUsersFilter filter = GitLabProjectListUsersFilterBuilder.builder(
                        GitLabProjectListUsersFilter.empty())
                .skipUsers(List.of(1, 2))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("skip_users", "1,2");
    }
}
