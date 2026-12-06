package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabSettingsUpdateWhatsNewVariant {
    ALL_TIERS("all_tiers"),
    CURRENT_TIER("current_tier"),
    DISABLED("disabled");

    private static final EnumUtils.ValueIndex<GitLabSettingsUpdateWhatsNewVariant> VALUE_INDEX =
            EnumUtils.index(GitLabSettingsUpdateWhatsNewVariant.class, GitLabSettingsUpdateWhatsNewVariant::value);

    private final String value;

    GitLabSettingsUpdateWhatsNewVariant(final String value) {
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
    public static GitLabSettingsUpdateWhatsNewVariant of(final String value) {
        return VALUE_INDEX.require(value, "settings update whats new variant");
    }
}
