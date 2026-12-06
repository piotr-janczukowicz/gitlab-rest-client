package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupTransferToOrganizationPayloadBuilder {

    private long organizationId;

    private GitLabGroupTransferToOrganizationPayloadBuilder() {}

    public static GitLabGroupTransferToOrganizationPayloadBuilder builder() {
        return new GitLabGroupTransferToOrganizationPayloadBuilder();
    }

    public static GitLabGroupTransferToOrganizationPayloadBuilder builder(final GitLabGroupTransferToOrganizationPayload from) {
        return new GitLabGroupTransferToOrganizationPayloadBuilder()
                .organizationId(from.organizationId());
    }

    public GitLabGroupTransferToOrganizationPayloadBuilder organizationId(final long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabGroupTransferToOrganizationPayload build() {
        return new GitLabGroupTransferToOrganizationPayload(organizationId);
    }
}
