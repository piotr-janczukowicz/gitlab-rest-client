package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabWorkItemsFeaturesColorTextColor {
    N_1_F1_E24("#1F1E24"),
    FFFFFF("#FFFFFF"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabWorkItemsFeaturesColorTextColor> VALUE_INDEX =
            EnumUtils.index(GitLabWorkItemsFeaturesColorTextColor.class, GitLabWorkItemsFeaturesColorTextColor::value);

    private final String value;

    GitLabWorkItemsFeaturesColorTextColor(final String value) {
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
    public static GitLabWorkItemsFeaturesColorTextColor of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
