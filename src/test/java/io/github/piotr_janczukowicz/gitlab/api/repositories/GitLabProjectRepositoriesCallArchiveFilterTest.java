package io.github.piotr_janczukowicz.gitlab.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectRepositoriesCallArchiveFilterTest {

    @Test
    void constructor_shouldCopyExcludePaths_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectRepositoriesCallArchiveFilter value =
                GitLabProjectRepositoriesCallArchiveFilterBuilder.builder(
                                GitLabProjectRepositoriesCallArchiveFilterBuilder.builder()
                                        .sha("sha")
                                        .refType(GitLabProjectRepositoriesCallArchiveRefType.HEADS)
                                        .format("format")
                                        .path("path")
                                        .includeLfsBlobs(true)
                                        .excludePaths(List.of("exclude_path"))
                                        .build())
                        .excludePaths(source)
                        .build();

        source.clear();

        assertThat(value.excludePaths()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectRepositoriesCallArchiveFilter filter =
                GitLabProjectRepositoriesCallArchiveFilterBuilder.builder()
                        .sha("sha")
                        .refType(GitLabProjectRepositoriesCallArchiveRefType.HEADS)
                        .format("format")
                        .path("path")
                        .includeLfsBlobs(true)
                        .excludePaths(List.of("exclude_path"))
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("sha", "sha"),
                        Map.entry("ref_type", "heads"),
                        Map.entry("format", "format"),
                        Map.entry("path", "path"),
                        Map.entry("include_lfs_blobs", "true"),
                        Map.entry("exclude_paths", "exclude_path"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectRepositoriesCallArchiveFilter filter =
                GitLabProjectRepositoriesCallArchiveFilterBuilder.builder()
                        .sha("sha")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("sha", "sha"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectRepositoriesCallArchiveFilter filter = GitLabProjectRepositoriesCallArchiveFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenExcludePathsHasTwo() {
        final GitLabProjectRepositoriesCallArchiveFilter filter =
                GitLabProjectRepositoriesCallArchiveFilterBuilder.builder(
                                GitLabProjectRepositoriesCallArchiveFilter.empty())
                        .excludePaths(List.of("a", "b"))
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("exclude_paths", "a,b");
    }
}
