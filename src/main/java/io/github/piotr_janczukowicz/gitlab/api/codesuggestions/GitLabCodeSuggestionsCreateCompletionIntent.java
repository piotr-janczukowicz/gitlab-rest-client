package io.github.piotr_janczukowicz.gitlab.api.codesuggestions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabCodeSuggestionsCreateCompletionIntent {
    COMPLETION("completion"),
    GENERATION("generation");

    private static final EnumUtils.ValueIndex<GitLabCodeSuggestionsCreateCompletionIntent> VALUE_INDEX =
            EnumUtils.index(
                    GitLabCodeSuggestionsCreateCompletionIntent.class,
                    GitLabCodeSuggestionsCreateCompletionIntent::value);

    private final String value;

    GitLabCodeSuggestionsCreateCompletionIntent(final String value) {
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
    public static GitLabCodeSuggestionsCreateCompletionIntent of(final String value) {
        return VALUE_INDEX.require(value, "code suggestions create completion intent");
    }
}
