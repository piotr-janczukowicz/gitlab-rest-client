package io.github.piotr_janczukowicz.gitlab.api.devopsresearchandassessmentdorametrics;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListInterval {
    ALL("all"),
    MONTHLY("monthly"),
    DAILY("daily");

    private static final EnumUtils.ValueIndex<GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListInterval>
            VALUE_INDEX = EnumUtils.index(
                    GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListInterval.class,
                    GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListInterval::value);

    private final String value;

    GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListInterval(final String value) {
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
    public static GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListInterval of(final String value) {
        return VALUE_INDEX.require(value, "project dev ops research and assessment dora metrics list interval");
    }
}
