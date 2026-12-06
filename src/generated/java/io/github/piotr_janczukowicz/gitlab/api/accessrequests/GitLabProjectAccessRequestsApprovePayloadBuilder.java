package io.github.piotr_janczukowicz.gitlab.api.accessrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;

@Generated
public final class GitLabProjectAccessRequestsApprovePayloadBuilder {

    private GitLabAccessLevel accessLevel;

    private GitLabProjectAccessRequestsApprovePayloadBuilder() {}

    public static GitLabProjectAccessRequestsApprovePayloadBuilder builder() {
        return new GitLabProjectAccessRequestsApprovePayloadBuilder();
    }

    public static GitLabProjectAccessRequestsApprovePayloadBuilder builder(final GitLabProjectAccessRequestsApprovePayload from) {
        return new GitLabProjectAccessRequestsApprovePayloadBuilder()
                .accessLevel(from.accessLevel());
    }

    public GitLabProjectAccessRequestsApprovePayloadBuilder accessLevel(final GitLabAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabProjectAccessRequestsApprovePayload build() {
        return new GitLabProjectAccessRequestsApprovePayload(accessLevel);
    }
}
