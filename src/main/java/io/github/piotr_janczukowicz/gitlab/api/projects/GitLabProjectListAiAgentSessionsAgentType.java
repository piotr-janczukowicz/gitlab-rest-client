package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectListAiAgentSessionsAgentType {
    CLAUDE_CODE("claude-code"),
    OPENCODE("opencode"),
    CURSOR("cursor"),
    CODEX("codex");

    private static final EnumUtils.ValueIndex<GitLabProjectListAiAgentSessionsAgentType> VALUE_INDEX = EnumUtils.index(
            GitLabProjectListAiAgentSessionsAgentType.class, GitLabProjectListAiAgentSessionsAgentType::value);

    private final String value;

    GitLabProjectListAiAgentSessionsAgentType(final String value) {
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
    public static GitLabProjectListAiAgentSessionsAgentType of(final String value) {
        return VALUE_INDEX.require(value, "project list ai agent sessions agent type");
    }
}
