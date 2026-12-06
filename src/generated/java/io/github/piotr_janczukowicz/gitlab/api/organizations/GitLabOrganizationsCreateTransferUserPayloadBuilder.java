package io.github.piotr_janczukowicz.gitlab.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabOrganizationsCreateTransferUserPayloadBuilder {

    private List<Long> userIds;

    private GitLabOrganizationsCreateTransferUserPayloadBuilder() {}

    public static GitLabOrganizationsCreateTransferUserPayloadBuilder builder() {
        return new GitLabOrganizationsCreateTransferUserPayloadBuilder();
    }

    public static GitLabOrganizationsCreateTransferUserPayloadBuilder builder(final GitLabOrganizationsCreateTransferUserPayload from) {
        return new GitLabOrganizationsCreateTransferUserPayloadBuilder()
                .userIds(from.userIds());
    }

    public GitLabOrganizationsCreateTransferUserPayloadBuilder userIds(final List<Long> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabOrganizationsCreateTransferUserPayload build() {
        return new GitLabOrganizationsCreateTransferUserPayload(userIds);
    }
}
