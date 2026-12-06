package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovalsettings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMergeRequestApprovalSetting(
        @Nullable Boolean allowAuthorApproval,
        @Nullable Boolean allowCommitterApproval,
        @Nullable Boolean allowOverridesToApproverListPerMergeRequest,
        @Nullable Boolean retainApprovalsOnPush,
        @Nullable Boolean selectiveCodeOwnerRemovals,
        @Nullable Boolean requirePasswordToApprove,
        @Nullable Boolean requireReauthenticationToApprove) {}
