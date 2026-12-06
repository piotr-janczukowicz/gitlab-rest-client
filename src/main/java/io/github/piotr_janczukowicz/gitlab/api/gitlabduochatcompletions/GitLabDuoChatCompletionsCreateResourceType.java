package io.github.piotr_janczukowicz.gitlab.api.gitlabduochatcompletions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDuoChatCompletionsCreateResourceType {
    ISSUE("issue"),
    EPIC("epic"),
    GROUP("group"),
    PROJECT("project"),
    MERGE_REQUEST("merge_request"),
    COMMIT("commit"),
    BUILD("build"),
    WORK_ITEM("work_item");

    private static final EnumUtils.ValueIndex<GitLabDuoChatCompletionsCreateResourceType> VALUE_INDEX = EnumUtils.index(
            GitLabDuoChatCompletionsCreateResourceType.class, GitLabDuoChatCompletionsCreateResourceType::value);

    private final String value;

    GitLabDuoChatCompletionsCreateResourceType(final String value) {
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
    public static GitLabDuoChatCompletionsCreateResourceType of(final String value) {
        return VALUE_INDEX.require(value, "duo chat completions create resource type");
    }
}
