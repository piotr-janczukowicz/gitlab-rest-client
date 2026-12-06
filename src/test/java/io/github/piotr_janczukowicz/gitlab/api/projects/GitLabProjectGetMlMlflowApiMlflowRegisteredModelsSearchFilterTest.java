package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilterTest {

    @Test
    void constructor_shouldCopyOrderBy_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilter value =
                GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilterBuilder.builder(
                                GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilterBuilder.builder()
                                        .filter("filter")
                                        .maxResults(1)
                                        .orderBy(List.of("text"))
                                        .pageToken("page_token")
                                        .build())
                        .orderBy(source)
                        .build();

        source.clear();

        assertThat(value.orderBy()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toString_shouldMaskTheValue_whenPageTokenIsACredential() {
        final GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilter value =
                GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilterBuilder.builder(
                                GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilterBuilder.builder()
                                        .filter("filter")
                                        .maxResults(1)
                                        .orderBy(List.of("text"))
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
        final GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilter filter =
                GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilterBuilder.builder()
                        .filter("filter")
                        .maxResults(1)
                        .orderBy(List.of("text"))
                        .pageToken("page_token")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("filter", "filter"),
                        Map.entry("max_results", "1"),
                        Map.entry("order_by", "text"),
                        Map.entry("page_token", "page_token"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilter filter =
                GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilterBuilder.builder()
                        .filter("filter")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("filter", "filter"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilter filter =
                GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenOrderByHasTwo() {
        final GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilter filter =
                GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilterBuilder.builder(
                                GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilter.empty())
                        .orderBy(List.of("a", "b"))
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("order_by", "a,b");
    }
}
