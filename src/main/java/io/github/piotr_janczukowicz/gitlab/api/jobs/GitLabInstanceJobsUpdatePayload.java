package io.github.piotr_janczukowicz.gitlab.api.jobs;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceJobsUpdatePayload(
        String token,
        @Nullable String state,
        @Nullable String checksum,
        @Nullable String failureReason,
        @Nullable GitLabInstanceJobsUpdateOutput output,
        @Nullable Integer exitCode,
        @Nullable String runtimeEnvironmentKey) {
    public GitLabInstanceJobsUpdatePayload {
        requireNonNull(token, "token");
        requireMaxLength(runtimeEnvironmentKey, 512, "runtimeEnvironmentKey");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabInstanceJobsUpdatePayload[token=<redacted>, state=" + state + ", checksum=" + checksum
                + ", failureReason=" + failureReason + ", output=" + output + ", exitCode=" + exitCode
                + ", runtimeEnvironmentKey=" + runtimeEnvironmentKey + "]";
    }
}
