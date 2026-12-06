package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabSettingsUpdateRsaKeyRestriction {
    N_0(0),
    N_1024(1024),
    N_2048(2048),
    N_3072(3072),
    N_4096(4096),
    MINUS_ONE(-1);

    private static final EnumUtils.ValueIndex<GitLabSettingsUpdateRsaKeyRestriction> VALUE_INDEX =
            EnumUtils.index(GitLabSettingsUpdateRsaKeyRestriction.class, constant -> String.valueOf(constant.value));

    private final int value;

    GitLabSettingsUpdateRsaKeyRestriction(final int value) {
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
    public static GitLabSettingsUpdateRsaKeyRestriction of(final int value) {
        return VALUE_INDEX.require(String.valueOf(value), "settings update rsa key restriction");
    }
}
