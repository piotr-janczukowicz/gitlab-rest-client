package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovals;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Deprecated
public record GitLabProjectMergeRequestApprovalsCreateRequestsApprovalsPayload(int approvalsRequired) {}
