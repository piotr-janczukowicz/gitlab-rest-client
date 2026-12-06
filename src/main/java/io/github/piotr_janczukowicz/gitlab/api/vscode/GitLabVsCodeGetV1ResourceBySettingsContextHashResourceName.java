package io.github.piotr_janczukowicz.gitlab.api.vscode;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabVsCodeGetV1ResourceBySettingsContextHashResourceName {
    SETTINGS("settings"),
    EXTENSIONS("extensions"),
    GLOBAL_STATE("globalState"),
    MACHINES("machines"),
    KEYBINDINGS("keybindings"),
    SNIPPETS("snippets"),
    TASKS("tasks"),
    PROFILES("profiles");

    private static final EnumUtils.ValueIndex<GitLabVsCodeGetV1ResourceBySettingsContextHashResourceName> VALUE_INDEX =
            EnumUtils.index(
                    GitLabVsCodeGetV1ResourceBySettingsContextHashResourceName.class,
                    GitLabVsCodeGetV1ResourceBySettingsContextHashResourceName::value);

    private final String value;

    GitLabVsCodeGetV1ResourceBySettingsContextHashResourceName(final String value) {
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
    public static GitLabVsCodeGetV1ResourceBySettingsContextHashResourceName of(final String value) {
        return VALUE_INDEX.require(value, "vs code get v1 resource by settings context hash resource name");
    }
}
