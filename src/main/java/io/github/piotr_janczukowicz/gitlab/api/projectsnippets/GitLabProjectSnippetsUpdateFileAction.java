package io.github.piotr_janczukowicz.gitlab.api.projectsnippets;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectSnippetsUpdateFileAction {
    CREATE("create"),
    UPDATE("update"),
    DELETE("delete"),
    MOVE("move");

    private static final EnumUtils.ValueIndex<GitLabProjectSnippetsUpdateFileAction> VALUE_INDEX =
            EnumUtils.index(GitLabProjectSnippetsUpdateFileAction.class, GitLabProjectSnippetsUpdateFileAction::value);

    private final String value;

    GitLabProjectSnippetsUpdateFileAction(final String value) {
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
    public static GitLabProjectSnippetsUpdateFileAction of(final String value) {
        return VALUE_INDEX.require(value, "project snippets update file action");
    }
}
