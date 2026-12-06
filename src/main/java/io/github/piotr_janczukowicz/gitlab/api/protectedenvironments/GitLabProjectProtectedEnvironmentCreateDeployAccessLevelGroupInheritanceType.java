package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceType {
    N_0(0),
    N_1(1);

    private static final EnumUtils.ValueIndex<
                    GitLabProjectProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceType>
            VALUE_INDEX = EnumUtils.index(
                    GitLabProjectProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceType.class,
                    constant -> String.valueOf(constant.value));

    private final int value;

    GitLabProjectProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceType(final int value) {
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
    public static GitLabProjectProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceType of(final int value) {
        return VALUE_INDEX.require(
                String.valueOf(value),
                "project protected environment create deploy access level group inheritance type");
    }
}
