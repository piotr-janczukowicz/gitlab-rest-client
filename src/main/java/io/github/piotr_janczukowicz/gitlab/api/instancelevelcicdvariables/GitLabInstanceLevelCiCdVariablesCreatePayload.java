package io.github.piotr_janczukowicz.gitlab.api.instancelevelcicdvariables;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVariableType;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceLevelCiCdVariablesCreatePayload(
        String key,
        @Nullable String description,
        String value,
        @JsonProperty("protected") @Nullable Boolean isProtected,
        @Nullable Boolean masked,
        @Nullable Boolean raw,
        @Nullable GitLabVariableType variableType) {
    public GitLabInstanceLevelCiCdVariablesCreatePayload {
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
        return "GitLabInstanceLevelCiCdVariablesCreatePayload[key=" + key + ", description=" + description
                + ", value=<redacted>, isProtected=" + isProtected + ", masked=" + masked + ", raw=" + raw
                + ", variableType=" + variableType + "]";
    }
}
