package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectCreateSquashOption {
    NEVER("never"),
    ALWAYS("always"),
    DEFAULT_ON("default_on"),
    DEFAULT_OFF("default_off");

    private static final EnumUtils.ValueIndex<GitLabProjectCreateSquashOption> VALUE_INDEX =
            EnumUtils.index(GitLabProjectCreateSquashOption.class, GitLabProjectCreateSquashOption::value);

    private final String value;

    GitLabProjectCreateSquashOption(final String value) {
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
    public static GitLabProjectCreateSquashOption of(final String value) {
        return VALUE_INDEX.require(value, "project create squash option");
    }
}
