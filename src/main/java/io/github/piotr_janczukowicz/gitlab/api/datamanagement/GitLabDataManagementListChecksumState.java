package io.github.piotr_janczukowicz.gitlab.api.datamanagement;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDataManagementListChecksumState {
    PENDING("pending"),
    STARTED("started"),
    SUCCEEDED("succeeded"),
    FAILED("failed"),
    DISABLED("disabled");

    private static final EnumUtils.ValueIndex<GitLabDataManagementListChecksumState> VALUE_INDEX =
            EnumUtils.index(GitLabDataManagementListChecksumState.class, GitLabDataManagementListChecksumState::value);

    private final String value;

    GitLabDataManagementListChecksumState(final String value) {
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
    public static GitLabDataManagementListChecksumState of(final String value) {
        return VALUE_INDEX.require(value, "data management list checksum state");
    }
}
