package io.github.piotr_janczukowicz.gitlab.api.commits;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectCommitsCreateCommitsActionAction {
    CREATE("create"),
    DELETE("delete"),
    MOVE("move"),
    UPDATE("update"),
    CHMOD("chmod");

    private static final EnumUtils.ValueIndex<GitLabProjectCommitsCreateCommitsActionAction> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectCommitsCreateCommitsActionAction.class,
                    GitLabProjectCommitsCreateCommitsActionAction::value);

    private final String value;

    GitLabProjectCommitsCreateCommitsActionAction(final String value) {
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
    public static GitLabProjectCommitsCreateCommitsActionAction of(final String value) {
        return VALUE_INDEX.require(value, "project commits create commits action action");
    }
}
