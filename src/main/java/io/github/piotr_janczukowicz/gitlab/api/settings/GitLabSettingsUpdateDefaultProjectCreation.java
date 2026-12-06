package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabSettingsUpdateDefaultProjectCreation {
    N_0(0),
    N_3(3),
    N_4(4),
    N_1(1),
    N_2(2);

    private static final EnumUtils.ValueIndex<GitLabSettingsUpdateDefaultProjectCreation> VALUE_INDEX = EnumUtils.index(
            GitLabSettingsUpdateDefaultProjectCreation.class, constant -> String.valueOf(constant.value));

    private final int value;

    GitLabSettingsUpdateDefaultProjectCreation(final int value) {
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
    public static GitLabSettingsUpdateDefaultProjectCreation of(final int value) {
        return VALUE_INDEX.require(String.valueOf(value), "settings update default project creation");
    }
}
