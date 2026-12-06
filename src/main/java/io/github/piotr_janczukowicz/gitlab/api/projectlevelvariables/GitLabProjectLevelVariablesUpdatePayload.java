package io.github.piotr_janczukowicz.gitlab.api.projectlevelvariables;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVariableType;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectLevelVariablesUpdatePayload(
        @Nullable String value,
        @JsonProperty("protected") @Nullable Boolean isProtected,
        @Nullable Boolean masked,
        @Nullable String environmentScope,
        @Nullable Boolean raw,
        @Nullable GitLabVariableType variableType,
        @Nullable GitLabProjectLevelVariablesUpdateFilter filter,
        @Nullable String description) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code value} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectLevelVariablesUpdatePayload[value=<redacted>, isProtected=" + isProtected + ", masked="
                + masked + ", environmentScope=" + environmentScope + ", raw=" + raw + ", variableType=" + variableType
                + ", filter=" + filter + ", description=" + description + "]";
    }
}
