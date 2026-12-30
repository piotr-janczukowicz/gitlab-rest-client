package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectUpdateDuoCodeReviewDefaultLevel {
    LITE("lite"),
    STANDARD("standard");

    private static final EnumUtils.ValueIndex<GitLabProjectUpdateDuoCodeReviewDefaultLevel> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectUpdateDuoCodeReviewDefaultLevel.class,
                    GitLabProjectUpdateDuoCodeReviewDefaultLevel::value);

    private final String value;

    GitLabProjectUpdateDuoCodeReviewDefaultLevel(final String value) {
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
    public static GitLabProjectUpdateDuoCodeReviewDefaultLevel of(final String value) {
        return VALUE_INDEX.require(value, "project update duo code review default level");
    }
}
