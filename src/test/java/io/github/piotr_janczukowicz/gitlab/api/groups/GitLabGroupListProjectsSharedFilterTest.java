package io.github.piotr_janczukowicz.gitlab.api.groups;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupListProjectsSharedFilterTest {

    @Test
    void constructor_shouldLeaveCustomAttributesNull_whenCustomAttributesIsNull() {
        final GitLabGroupListProjectsSharedFilter value = GitLabGroupListProjectsSharedFilterBuilder.builder(
                        GitLabGroupListProjectsSharedFilterBuilder.builder()
                                .archived(true)
                                .visibility(GitLabVisibility.PRIVATE)
                                .search("search")
                                .orderBy(GitLabGroupListProjectsSharedOrderBy.ID)
                                .sort(GitLabGroupListProjectsSharedSort.ASC)
                                .simple(true)
                                .starred(true)
                                .withIssuesEnabled(true)
                                .withMergeRequestsEnabled(true)
                                .minAccessLevel(GitLabGroupListProjectsSharedMinAccessLevel.GUEST)
                                .withCustomAttributes(true)
                                .customAttributes(Map.of("key", "value"))
                                .build())
                .customAttributes(null)
                .build();

        assertThat(value.customAttributes()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenCustomAttributesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabGroupListProjectsSharedFilter value = GitLabGroupListProjectsSharedFilterBuilder.builder(
                        GitLabGroupListProjectsSharedFilterBuilder.builder()
                                .archived(true)
                                .visibility(GitLabVisibility.PRIVATE)
                                .search("search")
                                .orderBy(GitLabGroupListProjectsSharedOrderBy.ID)
                                .sort(GitLabGroupListProjectsSharedSort.ASC)
                                .simple(true)
                                .starred(true)
                                .withIssuesEnabled(true)
                                .withMergeRequestsEnabled(true)
                                .minAccessLevel(GitLabGroupListProjectsSharedMinAccessLevel.GUEST)
                                .withCustomAttributes(true)
                                .customAttributes(Map.of("key", "value"))
                                .build())
                .customAttributes(values)
                .build();

        assertThat(value.customAttributes()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyCustomAttributes_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabGroupListProjectsSharedFilter value = GitLabGroupListProjectsSharedFilterBuilder.builder(
                        GitLabGroupListProjectsSharedFilterBuilder.builder()
                                .archived(true)
                                .visibility(GitLabVisibility.PRIVATE)
                                .search("search")
                                .orderBy(GitLabGroupListProjectsSharedOrderBy.ID)
                                .sort(GitLabGroupListProjectsSharedSort.ASC)
                                .simple(true)
                                .starred(true)
                                .withIssuesEnabled(true)
                                .withMergeRequestsEnabled(true)
                                .minAccessLevel(GitLabGroupListProjectsSharedMinAccessLevel.GUEST)
                                .withCustomAttributes(true)
                                .customAttributes(Map.of("key", "value"))
                                .build())
                .customAttributes(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.customAttributes()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabGroupListProjectsSharedFilter filter = GitLabGroupListProjectsSharedFilterBuilder.builder()
                .archived(true)
                .visibility(GitLabVisibility.PRIVATE)
                .search("search")
                .orderBy(GitLabGroupListProjectsSharedOrderBy.ID)
                .sort(GitLabGroupListProjectsSharedSort.ASC)
                .simple(true)
                .starred(true)
                .withIssuesEnabled(true)
                .withMergeRequestsEnabled(true)
                .minAccessLevel(GitLabGroupListProjectsSharedMinAccessLevel.GUEST)
                .withCustomAttributes(true)
                .customAttributes(Map.of("key", "value"))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("archived", "true"),
                        Map.entry("visibility", "private"),
                        Map.entry("search", "search"),
                        Map.entry("order_by", "id"),
                        Map.entry("sort", "asc"),
                        Map.entry("simple", "true"),
                        Map.entry("starred", "true"),
                        Map.entry("with_issues_enabled", "true"),
                        Map.entry("with_merge_requests_enabled", "true"),
                        Map.entry("min_access_level", "10"),
                        Map.entry("with_custom_attributes", "true"),
                        Map.entry("custom_attributes[key]", "value"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabGroupListProjectsSharedFilter filter = GitLabGroupListProjectsSharedFilterBuilder.builder()
                .archived(true)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("archived", "true"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabGroupListProjectsSharedFilter filter = GitLabGroupListProjectsSharedFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
