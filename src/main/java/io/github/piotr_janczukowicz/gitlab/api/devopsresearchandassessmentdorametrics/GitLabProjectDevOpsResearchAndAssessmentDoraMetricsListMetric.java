package io.github.piotr_janczukowicz.gitlab.api.devopsresearchandassessmentdorametrics;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListMetric {
    DEPLOYMENT_FREQUENCY("deployment_frequency"),
    LEAD_TIME_FOR_CHANGES("lead_time_for_changes"),
    TIME_TO_RESTORE_SERVICE("time_to_restore_service"),
    CHANGE_FAILURE_RATE("change_failure_rate");

    private static final EnumUtils.ValueIndex<GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListMetric>
            VALUE_INDEX = EnumUtils.index(
                    GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListMetric.class,
                    GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListMetric::value);

    private final String value;

    GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListMetric(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListMetric of(final String value) {
        return VALUE_INDEX.require(value, "project dev ops research and assessment dora metrics list metric");
    }
}
