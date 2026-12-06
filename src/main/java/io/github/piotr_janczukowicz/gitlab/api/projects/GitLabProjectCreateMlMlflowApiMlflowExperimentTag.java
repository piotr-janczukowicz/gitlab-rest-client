package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCreateMlMlflowApiMlflowExperimentTag(
        String key, @Nullable String value) {
    public GitLabProjectCreateMlMlflowApiMlflowExperimentTag {
        requireNonNull(key, "key");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code value} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectCreateMlMlflowApiMlflowExperimentTag[key=" + key + ", value=<redacted>]";
    }
}
