package io.github.piotr_janczukowicz.gitlab.api.runners;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceRunnersListFilterTest {

    @Test
    void constructor_shouldCopyTagList_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabInstanceRunnersListFilter value = GitLabInstanceRunnersListFilterBuilder.builder(
                        GitLabInstanceRunnersListFilterBuilder.builder()
                                .scope(GitLabInstanceRunnersListScope.SPECIFIC)
                                .type(GitLabInstanceRunnersListType.INSTANCE_TYPE)
                                .paused(true)
                                .status(GitLabInstanceRunnersListStatus.ACTIVE)
                                .tagList(List.of("tag_list"))
                                .versionPrefix("1.2")
                                .build())
                .tagList(source)
                .build();

        source.clear();

        assertThat(value.tagList()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabInstanceRunnersListFilter filter = GitLabInstanceRunnersListFilterBuilder.builder()
                .scope(GitLabInstanceRunnersListScope.SPECIFIC)
                .type(GitLabInstanceRunnersListType.INSTANCE_TYPE)
                .paused(true)
                .status(GitLabInstanceRunnersListStatus.ACTIVE)
                .tagList(List.of("tag_list"))
                .versionPrefix("1.2")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("scope", "specific"),
                        Map.entry("type", "instance_type"),
                        Map.entry("paused", "true"),
                        Map.entry("status", "active"),
                        Map.entry("tag_list", "tag_list"),
                        Map.entry("version_prefix", "1.2"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabInstanceRunnersListFilter filter = GitLabInstanceRunnersListFilterBuilder.builder()
                .scope(GitLabInstanceRunnersListScope.SPECIFIC)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("scope", "specific"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabInstanceRunnersListFilter filter = GitLabInstanceRunnersListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenTagListHasTwo() {
        final GitLabInstanceRunnersListFilter filter = GitLabInstanceRunnersListFilterBuilder.builder(
                        GitLabInstanceRunnersListFilter.empty())
                .tagList(List.of("a", "b"))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("tag_list", "a,b");
    }
}
