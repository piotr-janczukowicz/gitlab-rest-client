package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVariableType;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPipelinesCreateVariable(
        @Nullable String key,
        @Nullable String value,
        @Nullable GitLabVariableType variableType) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code value} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectPipelinesCreateVariable[key=" + key + ", value=<redacted>, variableType=" + variableType
                + "]";
    }
}
