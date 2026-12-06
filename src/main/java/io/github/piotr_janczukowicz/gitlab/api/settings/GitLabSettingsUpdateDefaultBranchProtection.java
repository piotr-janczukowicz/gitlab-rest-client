package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Deprecated
public enum GitLabSettingsUpdateDefaultBranchProtection {
    N_0(0),
    N_3(3),
    N_1(1),
    N_2(2),
    N_4(4);

    private static final EnumUtils.ValueIndex<GitLabSettingsUpdateDefaultBranchProtection> VALUE_INDEX =
            EnumUtils.index(
                    GitLabSettingsUpdateDefaultBranchProtection.class, constant -> String.valueOf(constant.value));

    private final int value;

    GitLabSettingsUpdateDefaultBranchProtection(final int value) {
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
    public static GitLabSettingsUpdateDefaultBranchProtection of(final int value) {
        return VALUE_INDEX.require(String.valueOf(value), "settings update default branch protection");
    }
}
