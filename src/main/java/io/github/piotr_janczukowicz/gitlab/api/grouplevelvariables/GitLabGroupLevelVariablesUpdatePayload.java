package io.github.piotr_janczukowicz.gitlab.api.grouplevelvariables;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVariableType;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupLevelVariablesUpdatePayload(
        @Nullable String value,
        @JsonProperty("protected") @Nullable Boolean isProtected,
        @Nullable Boolean masked,
        @Nullable Boolean raw,
        @Nullable GitLabVariableType variableType,
        @Nullable String environmentScope,
        @Nullable String description) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code value} redacted
     */
    @Override
    public String toString() {
        return "GitLabGroupLevelVariablesUpdatePayload[value=<redacted>, isProtected=" + isProtected + ", masked="
                + masked + ", raw=" + raw + ", variableType=" + variableType + ", environmentScope=" + environmentScope
                + ", description=" + description + "]";
    }
}
