package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayload(
        String experimentId, String key, String value) {
    public GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayload {
        requireNonNull(experimentId, "experimentId");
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
        return "GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayload[experimentId=" + experimentId + ", key="
                + key + ", value=<redacted>]";
    }
}
