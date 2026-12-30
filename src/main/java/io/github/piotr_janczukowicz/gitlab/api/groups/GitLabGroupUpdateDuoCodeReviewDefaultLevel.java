package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupUpdateDuoCodeReviewDefaultLevel {
    LITE("lite"),
    STANDARD("standard");

    private static final EnumUtils.ValueIndex<GitLabGroupUpdateDuoCodeReviewDefaultLevel> VALUE_INDEX = EnumUtils.index(
            GitLabGroupUpdateDuoCodeReviewDefaultLevel.class, GitLabGroupUpdateDuoCodeReviewDefaultLevel::value);

    private final String value;

    GitLabGroupUpdateDuoCodeReviewDefaultLevel(final String value) {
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
    public static GitLabGroupUpdateDuoCodeReviewDefaultLevel of(final String value) {
        return VALUE_INDEX.require(value, "group update duo code review default level");
    }
}
