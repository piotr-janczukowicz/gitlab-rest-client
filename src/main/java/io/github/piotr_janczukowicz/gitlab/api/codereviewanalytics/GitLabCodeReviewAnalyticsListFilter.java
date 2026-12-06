package io.github.piotr_janczukowicz.gitlab.api.codereviewanalytics;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCodeReviewAnalyticsListFilter(
        long projectId,
        @Nullable List<String> labelName,
        @Nullable String milestoneTitle,
        @JsonProperty("not[label_name]") @Nullable List<String> notLabelName,
        @JsonProperty("not[milestone_title]") @Nullable String notMilestoneTitle) {
    public GitLabCodeReviewAnalyticsListFilter {
        labelName = ListUtils.copy(labelName);
        notLabelName = ListUtils.copy(notLabelName);
    }

    public static GitLabCodeReviewAnalyticsListFilter of(final long projectId) {
        return GitLabCodeReviewAnalyticsListFilterBuilder.builder()
                .projectId(projectId)
                .build();
    }

    public Map<String, List<String>> toQueryValues() {
        return QueryParameters.builder()
                .value("project_id", projectId)
                .list("label_name", labelName)
                .text("milestone_title", milestoneTitle)
                .repeated("not[label_name][]", notLabelName)
                .text("not[milestone_title]", notMilestoneTitle)
                .buildValues();
    }
}
