package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovalsettings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupMergeRequestApprovalSettingsUpdatePayload(
        @Nullable Boolean allowAuthorApproval,
        @Nullable Boolean allowCommitterApproval,
        @Nullable Boolean allowOverridesToApproverListPerMergeRequest,
        @Nullable Boolean retainApprovalsOnPush,
        @Nullable Boolean selectiveCodeOwnerRemovals,
        @Deprecated @Nullable Boolean requirePasswordToApprove,
        @Nullable Boolean requireReauthenticationToApprove) {
    public GitLabGroupMergeRequestApprovalSettingsUpdatePayload {
        if (allowAuthorApproval == null
                && allowCommitterApproval == null
                && allowOverridesToApproverListPerMergeRequest == null
                && retainApprovalsOnPush == null
                && selectiveCodeOwnerRemovals == null
                && requirePasswordToApprove == null
                && requireReauthenticationToApprove == null) {
            throw new IllegalArgumentException(
                    "at least one of allowAuthorApproval, allowCommitterApproval, allowOverridesToApproverListPerMergeRequest, retainApprovalsOnPush, selectiveCodeOwnerRemovals, requirePasswordToApprove or requireReauthenticationToApprove is required");
        }
    }
}
