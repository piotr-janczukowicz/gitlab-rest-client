package io.github.piotr_janczukowicz.gitlab.api.orbit;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabOrbitCreateQueryResponseFormat {
    RAW("raw"),
    LLM("llm"),
    GQL("gql");

    private static final EnumUtils.ValueIndex<GitLabOrbitCreateQueryResponseFormat> VALUE_INDEX =
            EnumUtils.index(GitLabOrbitCreateQueryResponseFormat.class, GitLabOrbitCreateQueryResponseFormat::value);

    private final String value;

    GitLabOrbitCreateQueryResponseFormat(final String value) {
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
    public static GitLabOrbitCreateQueryResponseFormat of(final String value) {
        return VALUE_INDEX.require(value, "orbit create query response format");
    }
}
