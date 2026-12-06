package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovals;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabApprovalRuleShort;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabApprovals;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Deprecated
public record GitLabApprovalState(
        @Nullable Long id,
        @Nullable Long iid,
        @Nullable Long projectId,
        @Nullable String title,
        @Nullable String description,
        @Nullable String state,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable String mergeStatus,
        @Nullable Boolean approved,
        @Nullable Integer approvalsRequired,
        @Nullable Integer approvalsLeft,
        @Deprecated @Nullable Boolean requirePasswordToApprove,
        @Nullable List<GitLabApprovals> approvedBy,
        @Nullable List<GitLabUserBasic> suggestedApprovers,

        @Deprecated @Nullable List<Map<String, Object>> approvers,
        @Deprecated @Nullable List<Map<String, Object>> approverGroups,
        @Nullable Boolean userHasApproved,
        @Nullable Boolean userCanApprove,
        @Nullable List<GitLabApprovalRuleShort> approvalRulesLeft,
        @Nullable Boolean hasApprovalRules,
        @Nullable Boolean mergeRequestApproversAvailable,
        @Nullable Boolean multipleApprovalRulesAvailable,
        @Nullable List<GitLabApprovalRuleShort> invalidApproversRules) {}
