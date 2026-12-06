package io.github.piotr_janczukowicz.gitlab.api.runners;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabInstanceRunnersUpdateAccessLevel {
    NOT_PROTECTED("not_protected"),
    REF_PROTECTED("ref_protected");

    private static final EnumUtils.ValueIndex<GitLabInstanceRunnersUpdateAccessLevel> VALUE_INDEX = EnumUtils.index(
            GitLabInstanceRunnersUpdateAccessLevel.class, GitLabInstanceRunnersUpdateAccessLevel::value);

    private final String value;

    GitLabInstanceRunnersUpdateAccessLevel(final String value) {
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
    public static GitLabInstanceRunnersUpdateAccessLevel of(final String value) {
        return VALUE_INDEX.require(value, "instance runners update access level");
    }
}
