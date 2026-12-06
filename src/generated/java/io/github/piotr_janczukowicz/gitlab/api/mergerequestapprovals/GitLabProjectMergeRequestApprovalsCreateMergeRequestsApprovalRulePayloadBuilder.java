package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovals;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayloadBuilder {

    private String name;
    private int approvalsRequired;
    private Long approvalProjectRuleId;
    private List<Long> userIds;
    private List<Long> groupIds;
    private List<String> usernames;

    private GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayloadBuilder() {}

    public static GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayloadBuilder builder() {
        return new GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayloadBuilder();
    }

    public static GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayloadBuilder builder(final GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayload from) {
        return new GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayloadBuilder()
                .name(from.name())
                .approvalsRequired(from.approvalsRequired())
                .approvalProjectRuleId(from.approvalProjectRuleId())
                .userIds(from.userIds())
                .groupIds(from.groupIds())
                .usernames(from.usernames());
    }

    public GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayloadBuilder approvalsRequired(final int approvalsRequired) {
        this.approvalsRequired = approvalsRequired;
        return this;
    }

    public GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayloadBuilder approvalProjectRuleId(final Long approvalProjectRuleId) {
        this.approvalProjectRuleId = approvalProjectRuleId;
        return this;
    }

    public GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayloadBuilder userIds(final List<Long> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayloadBuilder groupIds(final List<Long> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayloadBuilder usernames(final List<String> usernames) {
        this.usernames = usernames;
        return this;
    }

    public GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayload build() {
        return new GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayload(name, approvalsRequired, approvalProjectRuleId, userIds, groupIds, usernames);
    }
}
