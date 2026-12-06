package io.github.piotr_janczukowicz.gitlab.api.vscode;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabVsCodeCreateV1ResourceBySettingsContextHashResourceName {
    SETTINGS("settings"),
    EXTENSIONS("extensions"),
    GLOBAL_STATE("globalState"),
    MACHINES("machines"),
    KEYBINDINGS("keybindings"),
    SNIPPETS("snippets"),
    TASKS("tasks"),
    PROFILES("profiles");

    private static final EnumUtils.ValueIndex<GitLabVsCodeCreateV1ResourceBySettingsContextHashResourceName>
            VALUE_INDEX = EnumUtils.index(
                    GitLabVsCodeCreateV1ResourceBySettingsContextHashResourceName.class,
                    GitLabVsCodeCreateV1ResourceBySettingsContextHashResourceName::value);

    private final String value;

    GitLabVsCodeCreateV1ResourceBySettingsContextHashResourceName(final String value) {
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
    public static GitLabVsCodeCreateV1ResourceBySettingsContextHashResourceName of(final String value) {
        return VALUE_INDEX.require(value, "vs code create v1 resource by settings context hash resource name");
    }
}
