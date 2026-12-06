package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelGroupInheritanceType {
    N_0(0),
    N_1(1);

    private static final EnumUtils.ValueIndex<
                    GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelGroupInheritanceType>
            VALUE_INDEX = EnumUtils.index(
                    GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelGroupInheritanceType.class,
                    constant -> String.valueOf(constant.value));

    private final int value;

    GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelGroupInheritanceType(final int value) {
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
    public static GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelGroupInheritanceType of(final int value) {
        return VALUE_INDEX.require(
                String.valueOf(value), "group protected environment update deploy access level group inheritance type");
    }
}
