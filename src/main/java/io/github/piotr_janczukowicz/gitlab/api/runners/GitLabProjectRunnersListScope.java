package io.github.piotr_janczukowicz.gitlab.api.runners;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectRunnersListScope {
    SPECIFIC("specific"),
    SHARED("shared"),
    INSTANCE_TYPE("instance_type"),
    GROUP_TYPE("group_type"),
    PROJECT_TYPE("project_type"),
    ACTIVE("active"),
    PAUSED("paused"),
    ONLINE("online"),
    OFFLINE("offline"),
    NEVER_CONTACTED("never_contacted"),
    STALE("stale");

    private static final EnumUtils.ValueIndex<GitLabProjectRunnersListScope> VALUE_INDEX =
            EnumUtils.index(GitLabProjectRunnersListScope.class, GitLabProjectRunnersListScope::value);

    private final String value;

    GitLabProjectRunnersListScope(final String value) {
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
    public static GitLabProjectRunnersListScope of(final String value) {
        return VALUE_INDEX.require(value, "project runners list scope");
    }
}
