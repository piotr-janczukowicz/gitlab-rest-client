package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabWorkItemsFeaturesHealthStatusHealthStatus {
    ON_TRACK("on_track"),
    NEEDS_ATTENTION("needs_attention"),
    AT_RISK("at_risk"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabWorkItemsFeaturesHealthStatusHealthStatus> VALUE_INDEX =
            EnumUtils.index(
                    GitLabWorkItemsFeaturesHealthStatusHealthStatus.class,
                    GitLabWorkItemsFeaturesHealthStatusHealthStatus::value);

    private final String value;

    GitLabWorkItemsFeaturesHealthStatusHealthStatus(final String value) {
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
    public static GitLabWorkItemsFeaturesHealthStatusHealthStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
