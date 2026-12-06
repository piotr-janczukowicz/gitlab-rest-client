package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabAiSettingsMinimumAccessLevelExecute {
    GUEST("guest"),
    PLANNER("planner"),
    REPORTER("reporter"),
    SECURITY_MANAGER("security_manager"),
    DEVELOPER("developer"),
    MAINTAINER("maintainer"),
    OWNER("owner"),
    ADMIN("admin"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabAiSettingsMinimumAccessLevelExecute> VALUE_INDEX = EnumUtils.index(
            GitLabAiSettingsMinimumAccessLevelExecute.class, GitLabAiSettingsMinimumAccessLevelExecute::value);

    private final String value;

    GitLabAiSettingsMinimumAccessLevelExecute(final String value) {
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
    public static GitLabAiSettingsMinimumAccessLevelExecute of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
