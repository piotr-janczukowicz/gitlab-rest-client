package io.github.piotr_janczukowicz.gitlab.api.tags;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectTagsListFilterTest {

    @Test
    void toString_shouldMaskTheValue_whenPageTokenIsACredential() {
        final GitLabProjectTagsListFilter value = GitLabProjectTagsListFilterBuilder.builder(
                        GitLabProjectTagsListFilterBuilder.builder()
                                .sort(GitLabProjectTagsListSort.ASC)
                                .orderBy(GitLabProjectTagsListOrderBy.NAME)
                                .search("search")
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
        final GitLabProjectTagsListFilter filter = GitLabProjectTagsListFilterBuilder.builder()
                .sort(GitLabProjectTagsListSort.ASC)
                .orderBy(GitLabProjectTagsListOrderBy.NAME)
                .search("search")
                .pageToken("page_token")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("sort", "asc"),
                        Map.entry("order_by", "name"),
                        Map.entry("search", "search"),
                        Map.entry("page_token", "page_token"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectTagsListFilter filter = GitLabProjectTagsListFilterBuilder.builder()
                .sort(GitLabProjectTagsListSort.ASC)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("sort", "asc"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectTagsListFilter filter = GitLabProjectTagsListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
