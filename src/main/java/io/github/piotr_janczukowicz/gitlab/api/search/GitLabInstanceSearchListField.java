package io.github.piotr_janczukowicz.gitlab.api.search;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabInstanceSearchListField {
    TITLE("title");

    private static final EnumUtils.ValueIndex<GitLabInstanceSearchListField> VALUE_INDEX =
            EnumUtils.index(GitLabInstanceSearchListField.class, GitLabInstanceSearchListField::value);

    private final String value;

    GitLabInstanceSearchListField(final String value) {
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
    public static GitLabInstanceSearchListField of(final String value) {
        return VALUE_INDEX.require(value, "instance search list field");
    }
}
