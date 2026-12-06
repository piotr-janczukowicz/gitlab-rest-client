package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPipelineRefTriggerPayload(
        String token,

        @Nullable Map<String, Object> variables,
        @Nullable Map<String, Object> inputs) {
    public GitLabProjectPipelineRefTriggerPayload {
        requireNonNull(token, "token");
        variables = MapUtils.deepCopy(variables);
        inputs = MapUtils.deepCopy(inputs);
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectPipelineRefTriggerPayload[token=<redacted>, variables=" + variables + ", inputs=" + inputs
                + "]";
    }
}
