package io.github.piotr_janczukowicz.gitlab.api.groups;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupListProjectsFilterTest {

    @Test
    void constructor_shouldLeaveCustomAttributesNull_whenCustomAttributesIsNull() {
        final GitLabGroupListProjectsFilter value = GitLabGroupListProjectsFilterBuilder.builder(
                        GitLabGroupListProjectsFilterBuilder.builder()
                                .active(true)
                                .archived(true)
                                .visibility(GitLabVisibility.PRIVATE)
                                .search("search")
                                .orderBy(GitLabGroupListProjectsOrderBy.ID)
                                .sort(GitLabGroupListProjectsSort.ASC)
                                .simple(true)
                                .owned(true)
                                .starred(true)
                                .withIssuesEnabled(true)
                                .withMergeRequestsEnabled(true)
                                .withShared(true)
                                .includeSubgroups(true)
                                .includeAncestorGroups(true)
                                .minAccessLevel(GitLabGroupListProjectsMinAccessLevel.GUEST)
                                .idAfter(1)
                                .idBefore(1)
                                .withCustomAttributes(true)
                                .customAttributes(Map.of("key", "value"))
                                .withSecurityReports(true)
                                .build())
                .customAttributes(null)
                .build();

        assertThat(value.customAttributes()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenCustomAttributesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabGroupListProjectsFilter value = GitLabGroupListProjectsFilterBuilder.builder(
                        GitLabGroupListProjectsFilterBuilder.builder()
                                .active(true)
                                .archived(true)
                                .visibility(GitLabVisibility.PRIVATE)
                                .search("search")
                                .orderBy(GitLabGroupListProjectsOrderBy.ID)
                                .sort(GitLabGroupListProjectsSort.ASC)
                                .simple(true)
                                .owned(true)
                                .starred(true)
                                .withIssuesEnabled(true)
                                .withMergeRequestsEnabled(true)
                                .withShared(true)
                                .includeSubgroups(true)
                                .includeAncestorGroups(true)
                                .minAccessLevel(GitLabGroupListProjectsMinAccessLevel.GUEST)
                                .idAfter(1)
                                .idBefore(1)
                                .withCustomAttributes(true)
                                .customAttributes(Map.of("key", "value"))
                                .withSecurityReports(true)
                                .build())
                .customAttributes(values)
                .build();

        assertThat(value.customAttributes()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyCustomAttributes_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabGroupListProjectsFilter value = GitLabGroupListProjectsFilterBuilder.builder(
                        GitLabGroupListProjectsFilterBuilder.builder()
                                .active(true)
                                .archived(true)
                                .visibility(GitLabVisibility.PRIVATE)
                                .search("search")
                                .orderBy(GitLabGroupListProjectsOrderBy.ID)
                                .sort(GitLabGroupListProjectsSort.ASC)
                                .simple(true)
                                .owned(true)
                                .starred(true)
                                .withIssuesEnabled(true)
                                .withMergeRequestsEnabled(true)
                                .withShared(true)
                                .includeSubgroups(true)
                                .includeAncestorGroups(true)
                                .minAccessLevel(GitLabGroupListProjectsMinAccessLevel.GUEST)
                                .idAfter(1)
                                .idBefore(1)
                                .withCustomAttributes(true)
                                .customAttributes(Map.of("key", "value"))
                                .withSecurityReports(true)
                                .build())
                .customAttributes(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.customAttributes()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabGroupListProjectsFilter filter = GitLabGroupListProjectsFilterBuilder.builder()
                .active(true)
                .archived(true)
                .visibility(GitLabVisibility.PRIVATE)
                .search("search")
                .orderBy(GitLabGroupListProjectsOrderBy.ID)
                .sort(GitLabGroupListProjectsSort.ASC)
                .simple(true)
                .owned(true)
                .starred(true)
                .withIssuesEnabled(true)
                .withMergeRequestsEnabled(true)
                .withShared(true)
                .includeSubgroups(true)
                .includeAncestorGroups(true)
                .minAccessLevel(GitLabGroupListProjectsMinAccessLevel.GUEST)
                .idAfter(1)
                .idBefore(1)
                .withCustomAttributes(true)
                .customAttributes(Map.of("key", "value"))
                .withSecurityReports(true)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("active", "true"),
                        Map.entry("archived", "true"),
                        Map.entry("visibility", "private"),
                        Map.entry("search", "search"),
                        Map.entry("order_by", "id"),
                        Map.entry("sort", "asc"),
                        Map.entry("simple", "true"),
                        Map.entry("owned", "true"),
                        Map.entry("starred", "true"),
                        Map.entry("with_issues_enabled", "true"),
                        Map.entry("with_merge_requests_enabled", "true"),
                        Map.entry("with_shared", "true"),
                        Map.entry("include_subgroups", "true"),
                        Map.entry("include_ancestor_groups", "true"),
                        Map.entry("min_access_level", "10"),
                        Map.entry("id_after", "1"),
                        Map.entry("id_before", "1"),
                        Map.entry("with_custom_attributes", "true"),
                        Map.entry("custom_attributes[key]", "value"),
                        Map.entry("with_security_reports", "true"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabGroupListProjectsFilter filter =
                GitLabGroupListProjectsFilterBuilder.builder().active(true).build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("active", "true"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabGroupListProjectsFilter filter = GitLabGroupListProjectsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
