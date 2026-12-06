package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovals;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayloadBuilder {

    private String name;
    private Integer approvalsRequired;
    private List<Long> userIds;
    private List<Long> groupIds;
    private List<String> usernames;
    private Boolean removeHiddenGroups;

    private GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayloadBuilder() {}

    public static GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayloadBuilder builder() {
        return new GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayloadBuilder();
    }

    public static GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayloadBuilder builder(final GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayload from) {
        return new GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayloadBuilder()
                .name(from.name())
                .approvalsRequired(from.approvalsRequired())
                .userIds(from.userIds())
                .groupIds(from.groupIds())
                .usernames(from.usernames())
                .removeHiddenGroups(from.removeHiddenGroups());
    }

    public GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayloadBuilder approvalsRequired(final Integer approvalsRequired) {
        this.approvalsRequired = approvalsRequired;
        return this;
    }

    public GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayloadBuilder userIds(final List<Long> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayloadBuilder groupIds(final List<Long> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayloadBuilder usernames(final List<String> usernames) {
        this.usernames = usernames;
        return this;
    }

    public GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayloadBuilder removeHiddenGroups(final Boolean removeHiddenGroups) {
        this.removeHiddenGroups = removeHiddenGroups;
        return this;
    }

    public GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayload build() {
        return new GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayload(name, approvalsRequired, userIds, groupIds, usernames, removeHiddenGroups);
    }
}
