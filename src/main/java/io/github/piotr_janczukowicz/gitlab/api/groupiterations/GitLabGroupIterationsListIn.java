package io.github.piotr_janczukowicz.gitlab.api.groupiterations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupIterationsListIn {
    TITLE("title"),
    CADENCE_TITLE("cadence_title");

    private static final EnumUtils.ValueIndex<GitLabGroupIterationsListIn> VALUE_INDEX =
            EnumUtils.index(GitLabGroupIterationsListIn.class, GitLabGroupIterationsListIn::value);

    private final String value;

    GitLabGroupIterationsListIn(final String value) {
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
    public static GitLabGroupIterationsListIn of(final String value) {
        return VALUE_INDEX.require(value, "group iterations list in");
    }
}
