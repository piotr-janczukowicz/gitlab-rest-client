package io.github.piotr_janczukowicz.gitlab.api.codereviewanalytics;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCodeReviewAnalyticsListFilterTest {

    @Test
    void constructor_shouldCopyLabelName_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabCodeReviewAnalyticsListFilter value = GitLabCodeReviewAnalyticsListFilterBuilder.builder(
                        GitLabCodeReviewAnalyticsListFilterBuilder.builder()
                                .projectId(3_000_000_000L)
                                .labelName(List.of("label_name"))
                                .milestoneTitle("milestone_title")
                                .notLabelName(List.of("not[label_name]"))
                                .notMilestoneTitle("not[milestone_title]")
                                .build())
                .labelName(source)
                .build();

        source.clear();

        assertThat(value.labelName()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyNotLabelName_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabCodeReviewAnalyticsListFilter value = GitLabCodeReviewAnalyticsListFilterBuilder.builder(
                        GitLabCodeReviewAnalyticsListFilterBuilder.builder()
                                .projectId(3_000_000_000L)
                                .labelName(List.of("label_name"))
                                .milestoneTitle("milestone_title")
                                .notLabelName(List.of("not[label_name]"))
                                .notMilestoneTitle("not[milestone_title]")
                                .build())
                .notLabelName(source)
                .build();

        source.clear();

        assertThat(value.notLabelName()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toQueryValues_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabCodeReviewAnalyticsListFilter filter = GitLabCodeReviewAnalyticsListFilterBuilder.builder()
                .projectId(3_000_000_000L)
                .labelName(List.of("label_name"))
                .milestoneTitle("milestone_title")
                .notLabelName(List.of("not[label_name]"))
                .notMilestoneTitle("not[milestone_title]")
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query)
                .containsExactly(
                        Map.entry("project_id", List.of("3000000000")),
                        Map.entry("label_name", List.of("label_name")),
                        Map.entry("milestone_title", List.of("milestone_title")),
                        Map.entry("not[label_name][]", List.of("not[label_name]")),
                        Map.entry("not[milestone_title]", List.of("not[milestone_title]")));
    }

    @Test
    void toQueryValues_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabCodeReviewAnalyticsListFilter filter = GitLabCodeReviewAnalyticsListFilter.of(3_000_000_000L);

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsExactly(Map.entry("project_id", List.of("3000000000")));
    }
}
