package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectUpdateAutoDevopsDeployStrategy {
    CONTINUOUS("continuous"),
    MANUAL("manual"),
    TIMED_INCREMENTAL("timed_incremental");

    private static final EnumUtils.ValueIndex<GitLabProjectUpdateAutoDevopsDeployStrategy> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectUpdateAutoDevopsDeployStrategy.class,
                    GitLabProjectUpdateAutoDevopsDeployStrategy::value);

    private final String value;

    GitLabProjectUpdateAutoDevopsDeployStrategy(final String value) {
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
    public static GitLabProjectUpdateAutoDevopsDeployStrategy of(final String value) {
        return VALUE_INDEX.require(value, "project update auto devops deploy strategy");
    }
}
