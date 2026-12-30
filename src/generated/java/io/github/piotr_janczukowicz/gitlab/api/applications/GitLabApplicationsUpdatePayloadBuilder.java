package io.github.piotr_janczukowicz.gitlab.api.applications;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabApplicationsUpdatePayloadBuilder {

    private String name;
    private String scopes;
    private List<GitLabApplicationsUpdateGranularScope> granularScopes;

    private GitLabApplicationsUpdatePayloadBuilder() {}

    public static GitLabApplicationsUpdatePayloadBuilder builder() {
        return new GitLabApplicationsUpdatePayloadBuilder();
    }

    public static GitLabApplicationsUpdatePayloadBuilder builder(final GitLabApplicationsUpdatePayload from) {
        return new GitLabApplicationsUpdatePayloadBuilder()
                .name(from.name())
                .scopes(from.scopes())
                .granularScopes(from.granularScopes());
    }

    public GitLabApplicationsUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabApplicationsUpdatePayloadBuilder scopes(final String scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabApplicationsUpdatePayloadBuilder granularScopes(final List<GitLabApplicationsUpdateGranularScope> granularScopes) {
        this.granularScopes = granularScopes;
        return this;
    }

    public GitLabApplicationsUpdatePayload build() {
        return new GitLabApplicationsUpdatePayload(name, scopes, granularScopes);
    }
}
