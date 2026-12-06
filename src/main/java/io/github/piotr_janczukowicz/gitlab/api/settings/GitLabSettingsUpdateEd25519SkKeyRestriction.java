package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabSettingsUpdateEd25519SkKeyRestriction {
    N_0(0),
    N_256(256),
    MINUS_ONE(-1);

    private static final EnumUtils.ValueIndex<GitLabSettingsUpdateEd25519SkKeyRestriction> VALUE_INDEX =
            EnumUtils.index(
                    GitLabSettingsUpdateEd25519SkKeyRestriction.class, constant -> String.valueOf(constant.value));

    private final int value;

    GitLabSettingsUpdateEd25519SkKeyRestriction(final int value) {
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
    public static GitLabSettingsUpdateEd25519SkKeyRestriction of(final int value) {
        return VALUE_INDEX.require(String.valueOf(value), "settings update ed25519 sk key restriction");
    }
}
