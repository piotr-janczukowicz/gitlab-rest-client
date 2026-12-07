package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabWorkItemsFeaturesVerificationStatusVerificationStatus {
    SATISFIED("satisfied"),
    FAILED("failed"),
    UNVERIFIED("unverified"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabWorkItemsFeaturesVerificationStatusVerificationStatus> VALUE_INDEX =
            EnumUtils.index(
                    GitLabWorkItemsFeaturesVerificationStatusVerificationStatus.class,
                    GitLabWorkItemsFeaturesVerificationStatusVerificationStatus::value);

    private final String value;

    GitLabWorkItemsFeaturesVerificationStatusVerificationStatus(final String value) {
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
    public static GitLabWorkItemsFeaturesVerificationStatusVerificationStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
