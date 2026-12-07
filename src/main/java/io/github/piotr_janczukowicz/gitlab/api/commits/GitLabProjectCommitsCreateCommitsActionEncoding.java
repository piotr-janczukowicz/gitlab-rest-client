package io.github.piotr_janczukowicz.gitlab.api.commits;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectCommitsCreateCommitsActionEncoding {
    TEXT("text"),
    BASE64("base64");

    private static final EnumUtils.ValueIndex<GitLabProjectCommitsCreateCommitsActionEncoding> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectCommitsCreateCommitsActionEncoding.class,
                    GitLabProjectCommitsCreateCommitsActionEncoding::value);

    private final String value;

    GitLabProjectCommitsCreateCommitsActionEncoding(final String value) {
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
    public static GitLabProjectCommitsCreateCommitsActionEncoding of(final String value) {
        return VALUE_INDEX.require(value, "project commits create commits action encoding");
    }
}
