package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectCreateUserSquashOption {
    NEVER("never"),
    ALWAYS("always"),
    DEFAULT_ON("default_on"),
    DEFAULT_OFF("default_off");

    private static final EnumUtils.ValueIndex<GitLabProjectCreateUserSquashOption> VALUE_INDEX =
            EnumUtils.index(GitLabProjectCreateUserSquashOption.class, GitLabProjectCreateUserSquashOption::value);

    private final String value;

    GitLabProjectCreateUserSquashOption(final String value) {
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
    public static GitLabProjectCreateUserSquashOption of(final String value) {
        return VALUE_INDEX.require(value, "project create user squash option");
    }
}
