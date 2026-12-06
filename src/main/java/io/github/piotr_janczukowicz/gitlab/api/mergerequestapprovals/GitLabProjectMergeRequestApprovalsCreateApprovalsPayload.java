package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovals;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectMergeRequestApprovalsCreateApprovalsPayload(
        @Deprecated @Nullable Integer approvalsBeforeMerge,
        @Nullable Boolean resetApprovalsOnPush,
        @Nullable Boolean selectiveCodeOwnerRemovals,
        @Nullable Boolean disableOverridingApproversPerMergeRequest,
        @Nullable Boolean mergeRequestsAuthorApproval,
        @Nullable Boolean mergeRequestsDisableCommittersApproval,
        @Deprecated @Nullable Boolean requirePasswordToApprove,
        @Nullable Boolean requireReauthenticationToApprove) {
    public GitLabProjectMergeRequestApprovalsCreateApprovalsPayload {
        if (approvalsBeforeMerge == null
                && resetApprovalsOnPush == null
                && selectiveCodeOwnerRemovals == null
                && disableOverridingApproversPerMergeRequest == null
                && mergeRequestsAuthorApproval == null
                && mergeRequestsDisableCommittersApproval == null
                && requirePasswordToApprove == null
                && requireReauthenticationToApprove == null) {
            throw new IllegalArgumentException(
                    "at least one of approvalsBeforeMerge, resetApprovalsOnPush, selectiveCodeOwnerRemovals, disableOverridingApproversPerMergeRequest, mergeRequestsAuthorApproval, mergeRequestsDisableCommittersApproval, requirePasswordToApprove or requireReauthenticationToApprove is required");
        }
    }
}
