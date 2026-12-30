package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupUpdateSubgroupCreationLevel {
    OWNER("owner"),
    MAINTAINER("maintainer");

    private static final EnumUtils.ValueIndex<GitLabGroupUpdateSubgroupCreationLevel> VALUE_INDEX = EnumUtils.index(
            GitLabGroupUpdateSubgroupCreationLevel.class, GitLabGroupUpdateSubgroupCreationLevel::value);

    private final String value;

    GitLabGroupUpdateSubgroupCreationLevel(final String value) {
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
    public static GitLabGroupUpdateSubgroupCreationLevel of(final String value) {
        return VALUE_INDEX.require(value, "group update subgroup creation level");
    }
}
