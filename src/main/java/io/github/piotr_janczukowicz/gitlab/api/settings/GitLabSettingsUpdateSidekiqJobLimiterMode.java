package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabSettingsUpdateSidekiqJobLimiterMode {
    TRACK("track"),
    COMPRESS("compress");

    private static final EnumUtils.ValueIndex<GitLabSettingsUpdateSidekiqJobLimiterMode> VALUE_INDEX = EnumUtils.index(
            GitLabSettingsUpdateSidekiqJobLimiterMode.class, GitLabSettingsUpdateSidekiqJobLimiterMode::value);

    private final String value;

    GitLabSettingsUpdateSidekiqJobLimiterMode(final String value) {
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
    public static GitLabSettingsUpdateSidekiqJobLimiterMode of(final String value) {
        return VALUE_INDEX.require(value, "settings update sidekiq job limiter mode");
    }
}
