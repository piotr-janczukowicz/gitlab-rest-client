package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGroup;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestApprovalRuleSourceRule;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMergeRequestApprovalStateRule(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String ruleType,
        @Nullable List<GitLabUserBasic> eligibleApprovers,
        @Nullable Integer approvalsRequired,
        @Nullable List<GitLabUserBasic> users,
        @Nullable List<GitLabGroup> groups,
        @Nullable Boolean containsHiddenGroups,
        @Nullable String reportType,
        @Nullable String section,
        @Nullable GitLabMergeRequestApprovalRuleSourceRule sourceRule,
        @Nullable Boolean overridden,
        @Nullable Boolean codeOwner,
        @Nullable List<GitLabUserBasic> approvedBy,
        @Nullable Boolean approved) {}
