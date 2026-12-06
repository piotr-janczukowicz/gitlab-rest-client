package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiVariable(
        @Nullable GitLabVariableType variableType,
        @Nullable String key,
        @Nullable String value,
        @Nullable Boolean hidden,
        @JsonProperty("protected") @Nullable Boolean isProtected,
        @Nullable Boolean masked,
        @Nullable Boolean raw,
        @Nullable String environmentScope,
        @Nullable String description) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code value} redacted
     */
    @Override
    public String toString() {
        return "GitLabCiVariable[variableType=" + variableType + ", key=" + key + ", value=<redacted>, hidden=" + hidden
                + ", isProtected=" + isProtected + ", masked=" + masked + ", raw=" + raw + ", environmentScope="
                + environmentScope + ", description=" + description + "]";
    }
}
