package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectLogBatchMlMlflowApiMlflowRunTag(String key, String value) {
    public GitLabProjectLogBatchMlMlflowApiMlflowRunTag {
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
        return "GitLabProjectLogBatchMlMlflowApiMlflowRunTag[key=" + key + ", value=<redacted>]";
    }
}
