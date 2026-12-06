package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectCreateAiAgentSessionSyncType {
    HOOK("hook"),
    FALLBACK("fallback"),
    MANUAL("manual");

    private static final EnumUtils.ValueIndex<GitLabProjectCreateAiAgentSessionSyncType> VALUE_INDEX = EnumUtils.index(
            GitLabProjectCreateAiAgentSessionSyncType.class, GitLabProjectCreateAiAgentSessionSyncType::value);

    private final String value;

    GitLabProjectCreateAiAgentSessionSyncType(final String value) {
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
    public static GitLabProjectCreateAiAgentSessionSyncType of(final String value) {
        return VALUE_INDEX.require(value, "project create ai agent session sync type");
    }
}
