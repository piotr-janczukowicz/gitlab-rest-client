package io.github.piotr_janczukowicz.gitlab.api.branches;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectBranchesListFilterTest {

    @Test
    void toString_shouldMaskTheValue_whenPageTokenIsACredential() {
        final GitLabProjectBranchesListFilter value = GitLabProjectBranchesListFilterBuilder.builder(
                        GitLabProjectBranchesListFilterBuilder.builder()
                                .search("search")
                                .regex("regex")
                                .sort(GitLabProjectBranchesListSort.NAME_ASC)
                                .pageToken("page_token")
                                .build())
                .pageToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("pageToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.pageToken()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectBranchesListFilter filter = GitLabProjectBranchesListFilterBuilder.builder()
                .search("search")
                .regex("regex")
                .sort(GitLabProjectBranchesListSort.NAME_ASC)
                .pageToken("page_token")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("search", "search"),
                        Map.entry("regex", "regex"),
                        Map.entry("sort", "name_asc"),
                        Map.entry("page_token", "page_token"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectBranchesListFilter filter = GitLabProjectBranchesListFilterBuilder.builder()
                .search("search")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("search", "search"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectBranchesListFilter filter = GitLabProjectBranchesListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
