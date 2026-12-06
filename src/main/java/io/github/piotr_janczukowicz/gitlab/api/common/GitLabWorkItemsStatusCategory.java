package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabWorkItemsStatusCategory {
    TRIAGE("triage"),
    TO_DO("to_do"),
    IN_PROGRESS("in_progress"),
    DONE("done"),
    CANCELED("canceled"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabWorkItemsStatusCategory> VALUE_INDEX =
            EnumUtils.index(GitLabWorkItemsStatusCategory.class, GitLabWorkItemsStatusCategory::value);

    private final String value;

    GitLabWorkItemsStatusCategory(final String value) {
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
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static GitLabWorkItemsStatusCategory of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
