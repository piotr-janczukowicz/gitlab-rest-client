package io.github.piotr_janczukowicz.gitlab.api.protectedpackages;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForPush {
    MAINTAINER("maintainer"),
    OWNER("owner"),
    ADMIN("admin");

    private static final EnumUtils.ValueIndex<GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForPush>
            VALUE_INDEX = EnumUtils.index(
                    GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForPush.class,
                    GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForPush::value);

    private final String value;

    GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForPush(final String value) {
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
    public static GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForPush of(final String value) {
        return VALUE_INDEX.require(value, "project protected packages update minimum access level for push");
    }
}
