package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabSettingsUpdateLoggingFieldSchemaVersion {
    N_0(0),
    N_1(1);

    private static final EnumUtils.ValueIndex<GitLabSettingsUpdateLoggingFieldSchemaVersion> VALUE_INDEX =
            EnumUtils.index(
                    GitLabSettingsUpdateLoggingFieldSchemaVersion.class, constant -> String.valueOf(constant.value));

    private final int value;

    GitLabSettingsUpdateLoggingFieldSchemaVersion(final int value) {
        this.value = value;
    }

    @JsonValue
    public int value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static GitLabSettingsUpdateLoggingFieldSchemaVersion of(final int value) {
        return VALUE_INDEX.require(String.valueOf(value), "settings update logging field schema version");
    }
}
