package io.github.piotr_janczukowicz.gitlab.api.commits;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectCommitsListFilterTest {

    @Test
    void toString_shouldMaskTheValue_whenPageTokenIsACredential() {
        final GitLabProjectCommitsListFilter value = GitLabProjectCommitsListFilterBuilder.builder(
                        GitLabProjectCommitsListFilterBuilder.builder()
                                .refName("ref_name")
                                .since(Instant.parse("2026-01-01T00:00:00Z"))
                                .until(Instant.parse("2026-01-01T00:00:00Z"))
                                .path("path")
                                .follow(true)
                                .author("author")
                                .all(true)
                                .withStats(true)
                                .firstParent(true)
                                .order(GitLabProjectCommitsListOrder.DEFAULT)
                                .trailers(true)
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
        final GitLabProjectCommitsListFilter filter = GitLabProjectCommitsListFilterBuilder.builder()
                .refName("ref_name")
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .until(Instant.parse("2026-01-01T00:00:00Z"))
                .path("path")
                .follow(true)
                .author("author")
                .all(true)
                .withStats(true)
                .firstParent(true)
                .order(GitLabProjectCommitsListOrder.DEFAULT)
                .trailers(true)
                .pageToken("page_token")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("ref_name", "ref_name"),
                        Map.entry("since", "2026-01-01T00:00:00Z"),
                        Map.entry("until", "2026-01-01T00:00:00Z"),
                        Map.entry("path", "path"),
                        Map.entry("follow", "true"),
                        Map.entry("author", "author"),
                        Map.entry("all", "true"),
                        Map.entry("with_stats", "true"),
                        Map.entry("first_parent", "true"),
                        Map.entry("order", "default"),
                        Map.entry("trailers", "true"),
                        Map.entry("page_token", "page_token"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectCommitsListFilter filter = GitLabProjectCommitsListFilterBuilder.builder()
                .refName("ref_name")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("ref_name", "ref_name"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectCommitsListFilter filter = GitLabProjectCommitsListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
