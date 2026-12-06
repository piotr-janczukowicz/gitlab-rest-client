package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabReleaseLinkType {
    OTHER("other"),
    RUNBOOK("runbook"),
    IMAGE("image"),
    PACKAGE("package"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabReleaseLinkType> VALUE_INDEX =
            EnumUtils.index(GitLabReleaseLinkType.class, GitLabReleaseLinkType::value);

    private final String value;

    GitLabReleaseLinkType(final String value) {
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
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static GitLabReleaseLinkType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
