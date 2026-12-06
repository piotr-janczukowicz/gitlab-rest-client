package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectApprovalSettings(
        @Nullable List<GitLabProjectApprovalSettingRule> rules,
        @Nullable Integer fallbackApprovalsRequired) {}
