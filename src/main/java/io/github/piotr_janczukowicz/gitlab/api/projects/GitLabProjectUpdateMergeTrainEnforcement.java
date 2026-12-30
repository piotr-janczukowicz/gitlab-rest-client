package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectUpdateMergeTrainEnforcement {
    ALLOW_BYPASS("allow_bypass"),
    ENFORCE_FOR_ALL_USERS("enforce_for_all_users"),
    ENFORCE_WITH_OWNER_OVERRIDE("enforce_with_owner_override");

    private static final EnumUtils.ValueIndex<GitLabProjectUpdateMergeTrainEnforcement> VALUE_INDEX = EnumUtils.index(
            GitLabProjectUpdateMergeTrainEnforcement.class, GitLabProjectUpdateMergeTrainEnforcement::value);

    private final String value;

    GitLabProjectUpdateMergeTrainEnforcement(final String value) {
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
    public static GitLabProjectUpdateMergeTrainEnforcement of(final String value) {
        return VALUE_INDEX.require(value, "project update merge train enforcement");
    }
}
