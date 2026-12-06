package io.github.piotr_janczukowicz.gitlab.api.iterations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectIterationsListIn {
    TITLE("title"),
    CADENCE_TITLE("cadence_title");

    private static final EnumUtils.ValueIndex<GitLabProjectIterationsListIn> VALUE_INDEX =
            EnumUtils.index(GitLabProjectIterationsListIn.class, GitLabProjectIterationsListIn::value);

    private final String value;

    GitLabProjectIterationsListIn(final String value) {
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
    public static GitLabProjectIterationsListIn of(final String value) {
        return VALUE_INDEX.require(value, "project iterations list in");
    }
}
