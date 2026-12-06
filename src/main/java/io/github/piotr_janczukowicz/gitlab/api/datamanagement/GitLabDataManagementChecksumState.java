package io.github.piotr_janczukowicz.gitlab.api.datamanagement;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDataManagementChecksumState {
    STARTED("started"),
    SUCCEEDED("succeeded"),
    FAILED("failed"),
    DISABLED("disabled");

    private static final EnumUtils.ValueIndex<GitLabDataManagementChecksumState> VALUE_INDEX =
            EnumUtils.index(GitLabDataManagementChecksumState.class, GitLabDataManagementChecksumState::value);

    private final String value;

    GitLabDataManagementChecksumState(final String value) {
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
    public static GitLabDataManagementChecksumState of(final String value) {
        return VALUE_INDEX.require(value, "data management checksum state");
    }
}
