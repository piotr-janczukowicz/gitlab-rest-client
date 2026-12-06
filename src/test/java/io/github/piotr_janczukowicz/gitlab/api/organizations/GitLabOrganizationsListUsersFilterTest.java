package io.github.piotr_janczukowicz.gitlab.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrganizationsListUsersFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabOrganizationsListUsersFilter filter = GitLabOrganizationsListUsersFilterBuilder.builder()
                .cursor("cursor")
                .orderBy(GitLabOrganizationsListUsersOrderBy.USER_ID)
                .sort(GitLabOrganizationsListUsersSort.ASC)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("cursor", "cursor"), Map.entry("order_by", "user_id"), Map.entry("sort", "asc"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabOrganizationsListUsersFilter filter = GitLabOrganizationsListUsersFilterBuilder.builder()
                .cursor("cursor")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("cursor", "cursor"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabOrganizationsListUsersFilter filter = GitLabOrganizationsListUsersFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
