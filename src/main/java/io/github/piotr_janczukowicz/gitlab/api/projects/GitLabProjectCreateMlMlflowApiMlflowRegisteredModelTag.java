package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCreateMlMlflowApiMlflowRegisteredModelTag(
        String key, @Nullable String value) {
    public GitLabProjectCreateMlMlflowApiMlflowRegisteredModelTag {
        requireNonNull(key, "key");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code value} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectCreateMlMlflowApiMlflowRegisteredModelTag[key=" + key + ", value=<redacted>]";
    }
}
