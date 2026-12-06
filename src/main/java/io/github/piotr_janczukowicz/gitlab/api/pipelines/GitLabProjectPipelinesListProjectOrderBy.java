package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectPipelinesListProjectOrderBy {
    ID("id"),
    STATUS("status"),
    REF("ref"),
    UPDATED_AT("updated_at"),
    USER_ID("user_id");

    private static final EnumUtils.ValueIndex<GitLabProjectPipelinesListProjectOrderBy> VALUE_INDEX = EnumUtils.index(
            GitLabProjectPipelinesListProjectOrderBy.class, GitLabProjectPipelinesListProjectOrderBy::value);

    private final String value;

    GitLabProjectPipelinesListProjectOrderBy(final String value) {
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
    public static GitLabProjectPipelinesListProjectOrderBy of(final String value) {
        return VALUE_INDEX.require(value, "project pipelines list project order by");
    }
}
