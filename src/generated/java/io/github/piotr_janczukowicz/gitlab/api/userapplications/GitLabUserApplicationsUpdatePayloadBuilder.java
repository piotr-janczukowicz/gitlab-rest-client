package io.github.piotr_janczukowicz.gitlab.api.userapplications;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserApplicationsUpdatePayloadBuilder {

    private String name;
    private String scopes;

    private GitLabUserApplicationsUpdatePayloadBuilder() {}

    public static GitLabUserApplicationsUpdatePayloadBuilder builder() {
        return new GitLabUserApplicationsUpdatePayloadBuilder();
    }

    public static GitLabUserApplicationsUpdatePayloadBuilder builder(final GitLabUserApplicationsUpdatePayload from) {
        return new GitLabUserApplicationsUpdatePayloadBuilder()
                .name(from.name())
                .scopes(from.scopes());
    }

    public GitLabUserApplicationsUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabUserApplicationsUpdatePayloadBuilder scopes(final String scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabUserApplicationsUpdatePayload build() {
        return new GitLabUserApplicationsUpdatePayload(name, scopes);
    }
}
