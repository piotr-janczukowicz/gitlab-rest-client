package io.github.piotr_janczukowicz.gitlab.api.codereviewanalytics;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class CodeReviewAnalyticsCatalogFixtures {

    private CodeReviewAnalyticsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabAnalyticsCodeReviewMergeRequest analyticsCodeReviewMergeRequest() {
        return GitLabAnalyticsCodeReviewMergeRequestBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .projectId(3_000_000_000L)
                .title("Test MR 1580978354")
                .description("Repellendus impedit et vel velit dignissimos.")
                .state("closed")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .webUrl("http://local.gitlab.test:8181/root/merge-train-race-condition/-/merge_requests/59")
                .milestone(CommonCatalogFixtures.milestone())
                .author(CommonCatalogFixtures.userBasic())
                .approvedBy(List.of(CommonCatalogFixtures.userBasic()))
                .notesCount(1)
                .reviewTime(1)
                .diffStats(Map.of("key", "value"))
                .build();
    }

    public static GitLabCodeReviewAnalyticsListFilter codeReviewAnalyticsListFilter() {
        return GitLabCodeReviewAnalyticsListFilterBuilder.builder()
                .projectId(3_000_000_000L)
                .labelName(List.of("label_name"))
                .milestoneTitle("milestone_title")
                .notLabelName(List.of("not[label_name]"))
                .notMilestoneTitle("not[milestone_title]")
                .build();
    }
}
