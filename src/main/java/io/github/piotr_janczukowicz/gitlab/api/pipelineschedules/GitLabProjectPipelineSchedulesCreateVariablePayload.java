package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVariableType;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPipelineSchedulesCreateVariablePayload(
        String key, String value, @Nullable GitLabVariableType variableType) {
    public GitLabProjectPipelineSchedulesCreateVariablePayload {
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
        return "GitLabProjectPipelineSchedulesCreateVariablePayload[key=" + key + ", value=<redacted>, variableType="
                + variableType + "]";
    }
}
