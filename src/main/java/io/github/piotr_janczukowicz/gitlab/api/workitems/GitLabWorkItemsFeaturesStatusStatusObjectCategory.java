package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabWorkItemsFeaturesStatusStatusObjectCategory {
    TRIAGE("triage"),
    TO_DO("to_do"),
    IN_PROGRESS("in_progress"),
    DONE("done"),
    CANCELED("canceled"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabWorkItemsFeaturesStatusStatusObjectCategory> VALUE_INDEX =
            EnumUtils.index(
                    GitLabWorkItemsFeaturesStatusStatusObjectCategory.class,
                    GitLabWorkItemsFeaturesStatusStatusObjectCategory::value);

    private final String value;

    GitLabWorkItemsFeaturesStatusStatusObjectCategory(final String value) {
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
    public static GitLabWorkItemsFeaturesStatusStatusObjectCategory of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
