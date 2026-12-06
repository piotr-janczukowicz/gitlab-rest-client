package io.github.piotr_janczukowicz.gitlab.api.commits;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectCommitsCreateCommentLineType {
    NEW("new"),
    OLD("old");

    private static final EnumUtils.ValueIndex<GitLabProjectCommitsCreateCommentLineType> VALUE_INDEX = EnumUtils.index(
            GitLabProjectCommitsCreateCommentLineType.class, GitLabProjectCommitsCreateCommentLineType::value);

    private final String value;

    GitLabProjectCommitsCreateCommentLineType(final String value) {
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
    public static GitLabProjectCommitsCreateCommentLineType of(final String value) {
        return VALUE_INDEX.require(value, "project commits create comment line type");
    }
}
