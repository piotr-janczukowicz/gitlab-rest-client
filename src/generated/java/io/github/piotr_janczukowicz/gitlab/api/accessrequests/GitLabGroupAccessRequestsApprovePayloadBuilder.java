package io.github.piotr_janczukowicz.gitlab.api.accessrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;

@Generated
public final class GitLabGroupAccessRequestsApprovePayloadBuilder {

    private GitLabAccessLevel accessLevel;

    private GitLabGroupAccessRequestsApprovePayloadBuilder() {}

    public static GitLabGroupAccessRequestsApprovePayloadBuilder builder() {
        return new GitLabGroupAccessRequestsApprovePayloadBuilder();
    }

    public static GitLabGroupAccessRequestsApprovePayloadBuilder builder(final GitLabGroupAccessRequestsApprovePayload from) {
        return new GitLabGroupAccessRequestsApprovePayloadBuilder()
                .accessLevel(from.accessLevel());
    }

    public GitLabGroupAccessRequestsApprovePayloadBuilder accessLevel(final GitLabAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabGroupAccessRequestsApprovePayload build() {
        return new GitLabGroupAccessRequestsApprovePayload(accessLevel);
    }
}
