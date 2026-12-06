package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectMergeRequestsApprovePayload(
        @Nullable String sha,
        @Nullable Boolean publishReview,
        @Nullable String approvalPassword) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code approvalPassword} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectMergeRequestsApprovePayload[sha=" + sha + ", publishReview=" + publishReview
                + ", approvalPassword=<redacted>]";
    }
}
