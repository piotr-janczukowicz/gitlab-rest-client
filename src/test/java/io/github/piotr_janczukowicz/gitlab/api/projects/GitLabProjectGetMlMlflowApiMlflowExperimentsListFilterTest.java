package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectGetMlMlflowApiMlflowExperimentsListFilterTest {

    @Test
    void toString_shouldMaskTheValue_whenPageTokenIsACredential() {
        final GitLabProjectGetMlMlflowApiMlflowExperimentsListFilter value =
                GitLabProjectGetMlMlflowApiMlflowExperimentsListFilterBuilder.builder(
                                GitLabProjectGetMlMlflowApiMlflowExperimentsListFilterBuilder.builder()
                                        .maxResults(1)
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
        final GitLabProjectGetMlMlflowApiMlflowExperimentsListFilter filter =
                GitLabProjectGetMlMlflowApiMlflowExperimentsListFilterBuilder.builder()
                        .maxResults(1)
                        .pageToken("page_token")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("max_results", "1"), Map.entry("page_token", "page_token"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectGetMlMlflowApiMlflowExperimentsListFilter filter =
                GitLabProjectGetMlMlflowApiMlflowExperimentsListFilterBuilder.builder()
                        .maxResults(1)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("max_results", "1"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectGetMlMlflowApiMlflowExperimentsListFilter filter =
                GitLabProjectGetMlMlflowApiMlflowExperimentsListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
