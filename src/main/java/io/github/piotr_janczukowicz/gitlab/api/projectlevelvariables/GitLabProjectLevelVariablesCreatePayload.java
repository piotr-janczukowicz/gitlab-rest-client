package io.github.piotr_janczukowicz.gitlab.api.projectlevelvariables;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVariableType;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectLevelVariablesCreatePayload(
        String key,
        String value,
        @JsonProperty("protected") @Nullable Boolean isProtected,
        @Nullable Boolean masked,
        @Nullable Boolean maskedAndHidden,
        @Nullable Boolean raw,
        @Nullable GitLabVariableType variableType,
        @Nullable String environmentScope,
        @Nullable String description) {
    public GitLabProjectLevelVariablesCreatePayload {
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
        return "GitLabProjectLevelVariablesCreatePayload[key=" + key + ", value=<redacted>, isProtected=" + isProtected
                + ", masked=" + masked + ", maskedAndHidden=" + maskedAndHidden + ", raw=" + raw + ", variableType="
                + variableType + ", environmentScope=" + environmentScope + ", description=" + description + "]";
    }
}
