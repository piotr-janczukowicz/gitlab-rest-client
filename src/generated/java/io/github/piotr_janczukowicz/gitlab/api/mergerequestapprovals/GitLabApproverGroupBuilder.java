package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovals;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGroup;

@Generated
public final class GitLabApproverGroupBuilder {

    private GitLabGroup group;

    private GitLabApproverGroupBuilder() {}

    public static GitLabApproverGroupBuilder builder() {
        return new GitLabApproverGroupBuilder();
    }

    public static GitLabApproverGroupBuilder builder(final GitLabApproverGroup from) {
        return new GitLabApproverGroupBuilder()
                .group(from.group());
    }

    public GitLabApproverGroupBuilder group(final GitLabGroup group) {
        this.group = group;
        return this;
    }

    public GitLabApproverGroup build() {
        return new GitLabApproverGroup(group);
    }
}
