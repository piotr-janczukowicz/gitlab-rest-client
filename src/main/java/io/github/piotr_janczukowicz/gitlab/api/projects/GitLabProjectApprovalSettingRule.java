package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGroup;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProtectedBranch;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectApprovalSettingRule(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String ruleType,
        @Nullable Integer approvalsRequired,
        @Nullable List<GitLabUserBasic> users,
        @Nullable List<GitLabGroup> groups,
        @Nullable Boolean containsHiddenGroups,
        @Nullable String reportType,
        @Nullable List<GitLabProtectedBranch> protectedBranches,
        @Nullable Boolean appliesToAllProtectedBranches,
        @Nullable Double coverageMinimumThreshold,
        @Nullable List<GitLabUserBasic> approvers,
        @Nullable List<String> scanners,
        @Nullable Integer vulnerabilitiesAllowed,
        @Nullable List<String> severityLevels,
        @Nullable List<String> vulnerabilityStates) {}
