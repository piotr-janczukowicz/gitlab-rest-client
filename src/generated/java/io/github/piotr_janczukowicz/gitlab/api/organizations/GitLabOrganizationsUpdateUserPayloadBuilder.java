package io.github.piotr_janczukowicz.gitlab.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOrganizationsUpdateUserPayloadBuilder {

    private GitLabOrganizationsUpdateUserAccessLevel accessLevel;

    private GitLabOrganizationsUpdateUserPayloadBuilder() {}

    public static GitLabOrganizationsUpdateUserPayloadBuilder builder() {
        return new GitLabOrganizationsUpdateUserPayloadBuilder();
    }

    public static GitLabOrganizationsUpdateUserPayloadBuilder builder(final GitLabOrganizationsUpdateUserPayload from) {
        return new GitLabOrganizationsUpdateUserPayloadBuilder()
                .accessLevel(from.accessLevel());
    }

    public GitLabOrganizationsUpdateUserPayloadBuilder accessLevel(final GitLabOrganizationsUpdateUserAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabOrganizationsUpdateUserPayload build() {
        return new GitLabOrganizationsUpdateUserPayload(accessLevel);
    }
}
