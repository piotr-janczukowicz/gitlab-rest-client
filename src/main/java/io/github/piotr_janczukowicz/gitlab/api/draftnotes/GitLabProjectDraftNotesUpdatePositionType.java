package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectDraftNotesUpdatePositionType {
    TEXT("text"),
    IMAGE("image"),
    FILE("file");

    private static final EnumUtils.ValueIndex<GitLabProjectDraftNotesUpdatePositionType> VALUE_INDEX = EnumUtils.index(
            GitLabProjectDraftNotesUpdatePositionType.class, GitLabProjectDraftNotesUpdatePositionType::value);

    private final String value;

    GitLabProjectDraftNotesUpdatePositionType(final String value) {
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
    public static GitLabProjectDraftNotesUpdatePositionType of(final String value) {
        return VALUE_INDEX.require(value, "project draft notes update position type");
    }
}
