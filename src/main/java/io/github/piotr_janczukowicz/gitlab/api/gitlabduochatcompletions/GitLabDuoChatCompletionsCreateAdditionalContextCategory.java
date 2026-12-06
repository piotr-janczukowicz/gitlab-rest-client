package io.github.piotr_janczukowicz.gitlab.api.gitlabduochatcompletions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDuoChatCompletionsCreateAdditionalContextCategory {
    FILE("file"),
    SNIPPET("snippet"),
    MERGE_REQUEST("merge_request"),
    ISSUE("issue"),
    DEPENDENCY("dependency"),
    LOCAL_GIT("local_git"),
    TERMINAL("terminal"),
    USER_RULE("user_rule"),
    REPOSITORY("repository"),
    DIRECTORY("directory"),
    AGENT_USER_ENVIRONMENT("agent_user_environment"),
    ATTACHMENTS("attachments");

    private static final EnumUtils.ValueIndex<GitLabDuoChatCompletionsCreateAdditionalContextCategory> VALUE_INDEX =
            EnumUtils.index(
                    GitLabDuoChatCompletionsCreateAdditionalContextCategory.class,
                    GitLabDuoChatCompletionsCreateAdditionalContextCategory::value);

    private final String value;

    GitLabDuoChatCompletionsCreateAdditionalContextCategory(final String value) {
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
    public static GitLabDuoChatCompletionsCreateAdditionalContextCategory of(final String value) {
        return VALUE_INDEX.require(value, "duo chat completions create additional context category");
    }
}
