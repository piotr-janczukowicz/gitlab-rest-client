package io.github.piotr_janczukowicz.gitlab.api.codesnippets;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabCodeSnippetsUpdateFileAction {
    CREATE("create"),
    UPDATE("update"),
    DELETE("delete"),
    MOVE("move");

    private static final EnumUtils.ValueIndex<GitLabCodeSnippetsUpdateFileAction> VALUE_INDEX =
            EnumUtils.index(GitLabCodeSnippetsUpdateFileAction.class, GitLabCodeSnippetsUpdateFileAction::value);

    private final String value;

    GitLabCodeSnippetsUpdateFileAction(final String value) {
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
    public static GitLabCodeSnippetsUpdateFileAction of(final String value) {
        return VALUE_INDEX.require(value, "code snippets update file action");
    }
}
