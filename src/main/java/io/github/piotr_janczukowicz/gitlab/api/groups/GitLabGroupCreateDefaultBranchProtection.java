package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Deprecated
public enum GitLabGroupCreateDefaultBranchProtection {
    N_0(0),
    N_3(3),
    N_1(1),
    N_2(2),
    N_4(4);

    private static final EnumUtils.ValueIndex<GitLabGroupCreateDefaultBranchProtection> VALUE_INDEX =
            EnumUtils.index(GitLabGroupCreateDefaultBranchProtection.class, constant -> String.valueOf(constant.value));

    private final int value;

    GitLabGroupCreateDefaultBranchProtection(final int value) {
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
    public static GitLabGroupCreateDefaultBranchProtection of(final int value) {
        return VALUE_INDEX.require(String.valueOf(value), "group create default branch protection");
    }
}
