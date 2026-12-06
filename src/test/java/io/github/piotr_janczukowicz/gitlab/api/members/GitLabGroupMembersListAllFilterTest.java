package io.github.piotr_janczukowicz.gitlab.api.members;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupMembersListAllFilterTest {

    @Test
    void constructor_shouldCopyUserIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabGroupMembersListAllFilter value = GitLabGroupMembersListAllFilterBuilder.builder(
                        GitLabGroupMembersListAllFilterBuilder.builder()
                                .query("query")
                                .userIds(List.of(3_000_000_000L))
                                .showSeatInfo(true)
                                .state(GitLabGroupMembersListAllState.AWAITING)
                                .build())
                .userIds(source)
                .build();

        source.clear();

        assertThat(value.userIds()).isEqualTo(List.of(1L));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabGroupMembersListAllFilter filter = GitLabGroupMembersListAllFilterBuilder.builder()
                .query("query")
                .userIds(List.of(3_000_000_000L))
                .showSeatInfo(true)
                .state(GitLabGroupMembersListAllState.AWAITING)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("query", "query"),
                        Map.entry("user_ids", "3000000000"),
                        Map.entry("show_seat_info", "true"),
                        Map.entry("state", "awaiting"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabGroupMembersListAllFilter filter =
                GitLabGroupMembersListAllFilterBuilder.builder().query("query").build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("query", "query"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabGroupMembersListAllFilter filter = GitLabGroupMembersListAllFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenUserIdsHasTwo() {
        final GitLabGroupMembersListAllFilter filter = GitLabGroupMembersListAllFilterBuilder.builder(
                        GitLabGroupMembersListAllFilter.empty())
                .userIds(List.of(1L, 2L))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("user_ids", "1,2");
    }
}
