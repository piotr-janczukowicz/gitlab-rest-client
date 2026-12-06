package io.github.piotr_janczukowicz.gitlab.api.accesstokens;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabResourceAccessTokenWithTokenResourceType {
    PROJECT("project"),
    GROUP("group"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabResourceAccessTokenWithTokenResourceType> VALUE_INDEX =
            EnumUtils.index(
                    GitLabResourceAccessTokenWithTokenResourceType.class,
                    GitLabResourceAccessTokenWithTokenResourceType::value);

    private final String value;

    GitLabResourceAccessTokenWithTokenResourceType(final String value) {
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
    public static GitLabResourceAccessTokenWithTokenResourceType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
