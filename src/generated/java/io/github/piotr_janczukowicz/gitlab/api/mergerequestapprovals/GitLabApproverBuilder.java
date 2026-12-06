package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovals;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;

@Generated
public final class GitLabApproverBuilder {

    private GitLabUserBasic user;

    private GitLabApproverBuilder() {}

    public static GitLabApproverBuilder builder() {
        return new GitLabApproverBuilder();
    }

    public static GitLabApproverBuilder builder(final GitLabApprover from) {
        return new GitLabApproverBuilder()
                .user(from.user());
    }

    public GitLabApproverBuilder user(final GitLabUserBasic user) {
        this.user = user;
        return this;
    }

    public GitLabApprover build() {
        return new GitLabApprover(user);
    }
}
