package io.github.piotr_janczukowicz.gitlab.api.codesuggestions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabCodeSuggestionsCreateCompletionGenerationType {
    COMMENT("comment"),
    EMPTY_FUNCTION("empty_function"),
    SMALL_FILE("small_file");

    private static final EnumUtils.ValueIndex<GitLabCodeSuggestionsCreateCompletionGenerationType> VALUE_INDEX =
            EnumUtils.index(
                    GitLabCodeSuggestionsCreateCompletionGenerationType.class,
                    GitLabCodeSuggestionsCreateCompletionGenerationType::value);

    private final String value;

    GitLabCodeSuggestionsCreateCompletionGenerationType(final String value) {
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
    public static GitLabCodeSuggestionsCreateCompletionGenerationType of(final String value) {
        return VALUE_INDEX.require(value, "code suggestions create completion generation type");
    }
}
