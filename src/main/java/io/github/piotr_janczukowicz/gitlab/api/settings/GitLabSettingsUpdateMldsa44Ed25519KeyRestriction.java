package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabSettingsUpdateMldsa44Ed25519KeyRestriction {
    N_0(0),
    N_512(512),
    MINUS_ONE(-1);

    private static final EnumUtils.ValueIndex<GitLabSettingsUpdateMldsa44Ed25519KeyRestriction> VALUE_INDEX =
            EnumUtils.index(
                    GitLabSettingsUpdateMldsa44Ed25519KeyRestriction.class, constant -> String.valueOf(constant.value));

    private final int value;

    GitLabSettingsUpdateMldsa44Ed25519KeyRestriction(final int value) {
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
    public static GitLabSettingsUpdateMldsa44Ed25519KeyRestriction of(final int value) {
        return VALUE_INDEX.require(String.valueOf(value), "settings update mldsa44 ed25519 key restriction");
    }
}
