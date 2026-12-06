package io.github.piotr_janczukowicz.gitlab.api.orbit;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabOrbitQueryResponseFormat {
    RAW("raw"),
    LLM("llm"),
    GQL("gql");

    private static final EnumUtils.ValueIndex<GitLabOrbitQueryResponseFormat> VALUE_INDEX =
            EnumUtils.index(GitLabOrbitQueryResponseFormat.class, GitLabOrbitQueryResponseFormat::value);

    private final String value;

    GitLabOrbitQueryResponseFormat(final String value) {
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
    public static GitLabOrbitQueryResponseFormat of(final String value) {
        return VALUE_INDEX.require(value, "orbit query response format");
    }
}
