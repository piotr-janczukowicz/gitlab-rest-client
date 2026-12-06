package io.github.piotr_janczukowicz.gitlab.api.discussions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectCommitDiscussionCreatePositionType {
    TEXT("text"),
    IMAGE("image"),
    FILE("file");

    private static final EnumUtils.ValueIndex<GitLabProjectCommitDiscussionCreatePositionType> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectCommitDiscussionCreatePositionType.class,
                    GitLabProjectCommitDiscussionCreatePositionType::value);

    private final String value;

    GitLabProjectCommitDiscussionCreatePositionType(final String value) {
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
    public static GitLabProjectCommitDiscussionCreatePositionType of(final String value) {
        return VALUE_INDEX.require(value, "project commit discussion create position type");
    }
}
