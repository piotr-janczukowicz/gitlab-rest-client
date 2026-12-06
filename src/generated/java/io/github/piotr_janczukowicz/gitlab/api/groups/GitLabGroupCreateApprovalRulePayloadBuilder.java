package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupCreateApprovalRulePayloadBuilder {

    private String name;
    private int approvalsRequired;
    private String ruleType;
    private List<Long> userIds;
    private List<Long> groupIds;

    private GitLabGroupCreateApprovalRulePayloadBuilder() {}

    public static GitLabGroupCreateApprovalRulePayloadBuilder builder() {
        return new GitLabGroupCreateApprovalRulePayloadBuilder();
    }

    public static GitLabGroupCreateApprovalRulePayloadBuilder builder(final GitLabGroupCreateApprovalRulePayload from) {
        return new GitLabGroupCreateApprovalRulePayloadBuilder()
                .name(from.name())
                .approvalsRequired(from.approvalsRequired())
                .ruleType(from.ruleType())
                .userIds(from.userIds())
                .groupIds(from.groupIds());
    }

    public GitLabGroupCreateApprovalRulePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupCreateApprovalRulePayloadBuilder approvalsRequired(final int approvalsRequired) {
        this.approvalsRequired = approvalsRequired;
        return this;
    }

    public GitLabGroupCreateApprovalRulePayloadBuilder ruleType(final String ruleType) {
        this.ruleType = ruleType;
        return this;
    }

    public GitLabGroupCreateApprovalRulePayloadBuilder userIds(final List<Long> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabGroupCreateApprovalRulePayloadBuilder groupIds(final List<Long> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabGroupCreateApprovalRulePayload build() {
        return new GitLabGroupCreateApprovalRulePayload(name, approvalsRequired, ruleType, userIds, groupIds);
    }
}
