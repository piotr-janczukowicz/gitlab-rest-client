package io.github.piotr_janczukowicz.gitlab.api.users;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabUsersUpdatePreferenceEmojiSkinTone {
    DEFAULT("default"),
    LIGHT("light"),
    MEDIUM_LIGHT("medium_light"),
    MEDIUM("medium"),
    MEDIUM_DARK("medium_dark"),
    DARK("dark");

    private static final EnumUtils.ValueIndex<GitLabUsersUpdatePreferenceEmojiSkinTone> VALUE_INDEX = EnumUtils.index(
            GitLabUsersUpdatePreferenceEmojiSkinTone.class, GitLabUsersUpdatePreferenceEmojiSkinTone::value);

    private final String value;

    GitLabUsersUpdatePreferenceEmojiSkinTone(final String value) {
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
    public static GitLabUsersUpdatePreferenceEmojiSkinTone of(final String value) {
        return VALUE_INDEX.require(value, "users update preference emoji skin tone");
    }
}
