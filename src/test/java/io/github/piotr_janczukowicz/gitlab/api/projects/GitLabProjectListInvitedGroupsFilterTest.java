package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectListInvitedGroupsFilterTest {

    @Test
    void constructor_shouldCopyRelation_whenSourceChanges() {
        final List<GitLabProjectListInvitedGroupsRelation> source =
                new ArrayList<>(List.of(GitLabProjectListInvitedGroupsRelation.DIRECT));
        final GitLabProjectListInvitedGroupsFilter value = GitLabProjectListInvitedGroupsFilterBuilder.builder(
                        GitLabProjectListInvitedGroupsFilterBuilder.builder()
                                .relation(List.of(GitLabProjectListInvitedGroupsRelation.DIRECT))
                                .search("search")
                                .minAccessLevel(GitLabProjectListInvitedGroupsMinAccessLevel.GUEST)
                                .withCustomAttributes(true)
                                .customAttributes(Map.of("key", "value"))
                                .build())
                .relation(source)
                .build();

        source.clear();

        assertThat(value.relation()).isEqualTo(List.of(GitLabProjectListInvitedGroupsRelation.DIRECT));
    }

    @Test
    void constructor_shouldLeaveCustomAttributesNull_whenCustomAttributesIsNull() {
        final GitLabProjectListInvitedGroupsFilter value = GitLabProjectListInvitedGroupsFilterBuilder.builder(
                        GitLabProjectListInvitedGroupsFilterBuilder.builder()
                                .relation(List.of(GitLabProjectListInvitedGroupsRelation.DIRECT))
                                .search("search")
                                .minAccessLevel(GitLabProjectListInvitedGroupsMinAccessLevel.GUEST)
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

        final GitLabProjectListInvitedGroupsFilter value = GitLabProjectListInvitedGroupsFilterBuilder.builder(
                        GitLabProjectListInvitedGroupsFilterBuilder.builder()
                                .relation(List.of(GitLabProjectListInvitedGroupsRelation.DIRECT))
                                .search("search")
                                .minAccessLevel(GitLabProjectListInvitedGroupsMinAccessLevel.GUEST)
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
        final GitLabProjectListInvitedGroupsFilter value = GitLabProjectListInvitedGroupsFilterBuilder.builder(
                        GitLabProjectListInvitedGroupsFilterBuilder.builder()
                                .relation(List.of(GitLabProjectListInvitedGroupsRelation.DIRECT))
                                .search("search")
                                .minAccessLevel(GitLabProjectListInvitedGroupsMinAccessLevel.GUEST)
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
        final GitLabProjectListInvitedGroupsFilter filter = GitLabProjectListInvitedGroupsFilterBuilder.builder()
                .relation(List.of(GitLabProjectListInvitedGroupsRelation.DIRECT))
                .search("search")
                .minAccessLevel(GitLabProjectListInvitedGroupsMinAccessLevel.GUEST)
                .withCustomAttributes(true)
                .customAttributes(Map.of("key", "value"))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("relation", "direct"),
                        Map.entry("search", "search"),
                        Map.entry("min_access_level", "10"),
                        Map.entry("with_custom_attributes", "true"),
                        Map.entry("custom_attributes[key]", "value"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectListInvitedGroupsFilter filter = GitLabProjectListInvitedGroupsFilterBuilder.builder()
                .relation(List.of(GitLabProjectListInvitedGroupsRelation.DIRECT))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("relation", "direct"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectListInvitedGroupsFilter filter = GitLabProjectListInvitedGroupsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
