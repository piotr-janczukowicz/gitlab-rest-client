package io.github.piotr_janczukowicz.gitlab.api.jobs;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceJobsRequestPayload(
        String token,
        @Nullable String systemId,
        @Nullable String lastUpdate,
        @Nullable GitLabInstanceJobsRequestInfo info,
        @Nullable GitLabInstanceJobsRequestSession session) {
    public GitLabInstanceJobsRequestPayload {
        requireNonNull(token, "token");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabInstanceJobsRequestPayload[token=<redacted>, systemId=" + systemId + ", lastUpdate=" + lastUpdate
                + ", info=" + info + ", session=" + session + "]";
    }
}
