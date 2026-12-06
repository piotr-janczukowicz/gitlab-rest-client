package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApprovalRuleShortBuilder {

    private Long id;
    private String name;
    private String ruleType;

    private GitLabApprovalRuleShortBuilder() {}

    public static GitLabApprovalRuleShortBuilder builder() {
        return new GitLabApprovalRuleShortBuilder();
    }

    public static GitLabApprovalRuleShortBuilder builder(final GitLabApprovalRuleShort from) {
        return new GitLabApprovalRuleShortBuilder()
                .id(from.id())
                .name(from.name())
                .ruleType(from.ruleType());
    }

    public GitLabApprovalRuleShortBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabApprovalRuleShortBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabApprovalRuleShortBuilder ruleType(final String ruleType) {
        this.ruleType = ruleType;
        return this;
    }

    public GitLabApprovalRuleShort build() {
        return new GitLabApprovalRuleShort(id, name, ruleType);
    }
}
