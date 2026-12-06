package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupUpdateApprovalRulePayloadBuilder {

    private String name;
    private Integer approvalsRequired;
    private String ruleType;
    private List<Long> userIds;
    private List<Long> groupIds;

    private GitLabGroupUpdateApprovalRulePayloadBuilder() {}

    public static GitLabGroupUpdateApprovalRulePayloadBuilder builder() {
        return new GitLabGroupUpdateApprovalRulePayloadBuilder();
    }

    public static GitLabGroupUpdateApprovalRulePayloadBuilder builder(final GitLabGroupUpdateApprovalRulePayload from) {
        return new GitLabGroupUpdateApprovalRulePayloadBuilder()
                .name(from.name())
                .approvalsRequired(from.approvalsRequired())
                .ruleType(from.ruleType())
                .userIds(from.userIds())
                .groupIds(from.groupIds());
    }

    public GitLabGroupUpdateApprovalRulePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupUpdateApprovalRulePayloadBuilder approvalsRequired(final Integer approvalsRequired) {
        this.approvalsRequired = approvalsRequired;
        return this;
    }

    public GitLabGroupUpdateApprovalRulePayloadBuilder ruleType(final String ruleType) {
        this.ruleType = ruleType;
        return this;
    }

    public GitLabGroupUpdateApprovalRulePayloadBuilder userIds(final List<Long> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabGroupUpdateApprovalRulePayloadBuilder groupIds(final List<Long> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabGroupUpdateApprovalRulePayload build() {
        return new GitLabGroupUpdateApprovalRulePayload(name, approvalsRequired, ruleType, userIds, groupIds);
    }
}
