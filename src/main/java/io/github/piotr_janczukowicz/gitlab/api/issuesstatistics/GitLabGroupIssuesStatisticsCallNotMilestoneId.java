package io.github.piotr_janczukowicz.gitlab.api.issuesstatistics;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupIssuesStatisticsCallNotMilestoneId {
    ANY("Any"),
    NONE("None"),
    UPCOMING("Upcoming"),
    STARTED("Started");

    private static final EnumUtils.ValueIndex<GitLabGroupIssuesStatisticsCallNotMilestoneId> VALUE_INDEX =
            EnumUtils.index(
                    GitLabGroupIssuesStatisticsCallNotMilestoneId.class,
                    GitLabGroupIssuesStatisticsCallNotMilestoneId::value);

    private final String value;

    GitLabGroupIssuesStatisticsCallNotMilestoneId(final String value) {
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
    public static GitLabGroupIssuesStatisticsCallNotMilestoneId of(final String value) {
        return VALUE_INDEX.require(value, "group issues statistics call not milestone id");
    }
}
