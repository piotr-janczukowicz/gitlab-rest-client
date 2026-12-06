package io.github.piotr_janczukowicz.gitlab.api.grouplevelvariables;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVariableType;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupLevelVariablesCreatePayload(
        String key,
        String value,
        @JsonProperty("protected") @Nullable Boolean isProtected,
        @Nullable Boolean maskedAndHidden,
        @Nullable Boolean masked,
        @Nullable Boolean raw,
        @Nullable GitLabVariableType variableType,
        @Nullable String environmentScope,
        @Nullable String description) {
    public GitLabGroupLevelVariablesCreatePayload {
        requireNonNull(key, "key");
        requireNonNull(value, "value");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code value} redacted
     */
    @Override
    public String toString() {
        return "GitLabGroupLevelVariablesCreatePayload[key=" + key + ", value=<redacted>, isProtected=" + isProtected
                + ", maskedAndHidden=" + maskedAndHidden + ", masked=" + masked + ", raw=" + raw + ", variableType="
                + variableType + ", environmentScope=" + environmentScope + ", description=" + description + "]";
    }
}
