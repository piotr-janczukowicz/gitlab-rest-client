package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabWorkItemsFeaturesStatusStatusObjectIconName {
    STATUS_NEUTRAL("status-neutral"),
    STATUS_WAITING("status-waiting"),
    STATUS_RUNNING("status-running"),
    STATUS_SUCCESS("status-success"),
    STATUS_CANCELLED("status-cancelled"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabWorkItemsFeaturesStatusStatusObjectIconName> VALUE_INDEX =
            EnumUtils.index(
                    GitLabWorkItemsFeaturesStatusStatusObjectIconName.class,
                    GitLabWorkItemsFeaturesStatusStatusObjectIconName::value);

    private final String value;

    GitLabWorkItemsFeaturesStatusStatusObjectIconName(final String value) {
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
    public static GitLabWorkItemsFeaturesStatusStatusObjectIconName of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
