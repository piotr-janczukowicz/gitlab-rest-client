package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectUpdateReviewerAssignmentStrategy {
    DISABLED("disabled"),
    CODE_OWNERS("code_owners");

    private static final EnumUtils.ValueIndex<GitLabProjectUpdateReviewerAssignmentStrategy> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectUpdateReviewerAssignmentStrategy.class,
                    GitLabProjectUpdateReviewerAssignmentStrategy::value);

    private final String value;

    GitLabProjectUpdateReviewerAssignmentStrategy(final String value) {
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
    public static GitLabProjectUpdateReviewerAssignmentStrategy of(final String value) {
        return VALUE_INDEX.require(value, "project update reviewer assignment strategy");
    }
}
