package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabRunnerType {
    INSTANCE_TYPE("instance_type"),
    GROUP_TYPE("group_type"),
    PROJECT_TYPE("project_type"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabRunnerType> VALUE_INDEX =
            EnumUtils.index(GitLabRunnerType.class, GitLabRunnerType::value);

    private final String value;

    GitLabRunnerType(final String value) {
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
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static GitLabRunnerType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
