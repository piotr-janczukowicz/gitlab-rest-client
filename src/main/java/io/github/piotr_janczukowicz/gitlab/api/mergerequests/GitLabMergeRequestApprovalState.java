package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMergeRequestApprovalState(
        @Nullable Boolean approvalRulesOverwritten,
        @Nullable List<GitLabMergeRequestApprovalStateRule> rules) {}
