package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectCreateMergeMethod {
    FF("ff"),
    REBASE_MERGE("rebase_merge"),
    MERGE("merge");

    private static final EnumUtils.ValueIndex<GitLabProjectCreateMergeMethod> VALUE_INDEX =
            EnumUtils.index(GitLabProjectCreateMergeMethod.class, GitLabProjectCreateMergeMethod::value);

    private final String value;

    GitLabProjectCreateMergeMethod(final String value) {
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
    public static GitLabProjectCreateMergeMethod of(final String value) {
        return VALUE_INDEX.require(value, "project create merge method");
    }
}
