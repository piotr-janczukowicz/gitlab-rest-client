package io.github.piotr_janczukowicz.gitlab.api.jobs;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiJobRequestCredentials(
        @Nullable String type,
        @Nullable String url,
        @Nullable String username,
        @Nullable String password) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code password} redacted
     */
    @Override
    public String toString() {
        return "GitLabCiJobRequestCredentials[type=" + type + ", url=" + url + ", username=" + username
                + ", password=<redacted>]";
    }
}
