package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupWebhooksCreateCustomHeader(String key, String value) {
    public GitLabGroupWebhooksCreateCustomHeader {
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
        return "GitLabGroupWebhooksCreateCustomHeader[key=" + key + ", value=<redacted>]";
    }
}
