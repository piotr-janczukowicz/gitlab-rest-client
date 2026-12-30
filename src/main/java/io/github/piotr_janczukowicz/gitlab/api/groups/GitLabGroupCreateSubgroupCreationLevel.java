package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupCreateSubgroupCreationLevel {
    OWNER("owner"),
    MAINTAINER("maintainer");

    private static final EnumUtils.ValueIndex<GitLabGroupCreateSubgroupCreationLevel> VALUE_INDEX = EnumUtils.index(
            GitLabGroupCreateSubgroupCreationLevel.class, GitLabGroupCreateSubgroupCreationLevel::value);

    private final String value;

    GitLabGroupCreateSubgroupCreationLevel(final String value) {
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
    public static GitLabGroupCreateSubgroupCreationLevel of(final String value) {
        return VALUE_INDEX.require(value, "group create subgroup creation level");
    }
}
