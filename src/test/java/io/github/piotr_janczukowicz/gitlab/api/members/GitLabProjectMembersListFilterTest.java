package io.github.piotr_janczukowicz.gitlab.api.members;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectMembersListFilterTest {

    @Test
    void constructor_shouldCopyUserIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectMembersListFilter value = GitLabProjectMembersListFilterBuilder.builder(
                        GitLabProjectMembersListFilterBuilder.builder()
                                .query("query")
                                .userIds(List.of(3_000_000_000L))
                                .skipUsers(List.of(1))
                                .showSeatInfo(true)
                                .withSamlIdentity(true)
                                .build())
                .userIds(source)
                .build();

        source.clear();

        assertThat(value.userIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopySkipUsers_whenSourceChanges() {
        final List<Integer> source = new ArrayList<>(List.of(1));
        final GitLabProjectMembersListFilter value = GitLabProjectMembersListFilterBuilder.builder(
                        GitLabProjectMembersListFilterBuilder.builder()
                                .query("query")
                                .userIds(List.of(3_000_000_000L))
                                .skipUsers(List.of(1))
                                .showSeatInfo(true)
                                .withSamlIdentity(true)
                                .build())
                .skipUsers(source)
                .build();

        source.clear();

        assertThat(value.skipUsers()).isEqualTo(List.of(1));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectMembersListFilter filter = GitLabProjectMembersListFilterBuilder.builder()
                .query("query")
                .userIds(List.of(3_000_000_000L))
                .skipUsers(List.of(1))
                .showSeatInfo(true)
                .withSamlIdentity(true)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("query", "query"),
                        Map.entry("user_ids", "3000000000"),
                        Map.entry("skip_users", "1"),
                        Map.entry("show_seat_info", "true"),
                        Map.entry("with_saml_identity", "true"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectMembersListFilter filter =
                GitLabProjectMembersListFilterBuilder.builder().query("query").build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("query", "query"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectMembersListFilter filter = GitLabProjectMembersListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenUserIdsHasTwo() {
        final GitLabProjectMembersListFilter filter = GitLabProjectMembersListFilterBuilder.builder(
                        GitLabProjectMembersListFilter.empty())
                .userIds(List.of(1L, 2L))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("user_ids", "1,2");
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenSkipUsersHasTwo() {
        final GitLabProjectMembersListFilter filter = GitLabProjectMembersListFilterBuilder.builder(
                        GitLabProjectMembersListFilter.empty())
                .skipUsers(List.of(1, 2))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("skip_users", "1,2");
    }
}
