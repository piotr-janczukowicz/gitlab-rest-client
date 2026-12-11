package io.github.piotr_janczukowicz.gitlab.api.userapplications;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUserApplicationsUpdatePayloadBuilder {

    private String name;
    private String scopes;
    private List<GitLabUserApplicationsUpdateGranularScope> granularScopes;

    private GitLabUserApplicationsUpdatePayloadBuilder() {}

    public static GitLabUserApplicationsUpdatePayloadBuilder builder() {
        return new GitLabUserApplicationsUpdatePayloadBuilder();
    }

    public static GitLabUserApplicationsUpdatePayloadBuilder builder(final GitLabUserApplicationsUpdatePayload from) {
        return new GitLabUserApplicationsUpdatePayloadBuilder()
                .name(from.name())
                .scopes(from.scopes())
                .granularScopes(from.granularScopes());
    }

    public GitLabUserApplicationsUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabUserApplicationsUpdatePayloadBuilder scopes(final String scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabUserApplicationsUpdatePayloadBuilder granularScopes(final List<GitLabUserApplicationsUpdateGranularScope> granularScopes) {
        this.granularScopes = granularScopes;
        return this;
    }

    public GitLabUserApplicationsUpdatePayload build() {
        return new GitLabUserApplicationsUpdatePayload(name, scopes, granularScopes);
    }
}
