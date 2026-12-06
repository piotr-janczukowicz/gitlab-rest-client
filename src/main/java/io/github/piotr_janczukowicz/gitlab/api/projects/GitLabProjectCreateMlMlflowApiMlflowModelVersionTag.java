package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCreateMlMlflowApiMlflowModelVersionTag(
        String key, @Nullable String value) {
    public GitLabProjectCreateMlMlflowApiMlflowModelVersionTag {
        requireNonNull(key, "key");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code value} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectCreateMlMlflowApiMlflowModelVersionTag[key=" + key + ", value=<redacted>]";
    }
}
