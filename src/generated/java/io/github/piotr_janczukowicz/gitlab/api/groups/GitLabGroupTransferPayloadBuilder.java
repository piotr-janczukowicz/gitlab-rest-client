package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupTransferPayloadBuilder {

    private Long groupId;

    private GitLabGroupTransferPayloadBuilder() {}

    public static GitLabGroupTransferPayloadBuilder builder() {
        return new GitLabGroupTransferPayloadBuilder();
    }

    public static GitLabGroupTransferPayloadBuilder builder(final GitLabGroupTransferPayload from) {
        return new GitLabGroupTransferPayloadBuilder()
                .groupId(from.groupId());
    }

    public GitLabGroupTransferPayloadBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabGroupTransferPayload build() {
        return new GitLabGroupTransferPayload(groupId);
    }
}
