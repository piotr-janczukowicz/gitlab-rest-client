package io.github.piotr_janczukowicz.gitlab.api.users;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabUserPreferencesEmojiSkinTone {
    DEFAULT("default"),
    LIGHT("light"),
    MEDIUM_LIGHT("medium_light"),
    MEDIUM("medium"),
    MEDIUM_DARK("medium_dark"),
    DARK("dark"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabUserPreferencesEmojiSkinTone> VALUE_INDEX =
            EnumUtils.index(GitLabUserPreferencesEmojiSkinTone.class, GitLabUserPreferencesEmojiSkinTone::value);

    private final String value;

    GitLabUserPreferencesEmojiSkinTone(final String value) {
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
    public static GitLabUserPreferencesEmojiSkinTone of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
