package io.github.piotr_janczukowicz.gitlab.api.groupapplications;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupApplicationsUpdatePayloadBuilder {

    private String name;
    private String scopes;
    private List<GitLabGroupApplicationsUpdateGranularScope> granularScopes;

    private GitLabGroupApplicationsUpdatePayloadBuilder() {}

    public static GitLabGroupApplicationsUpdatePayloadBuilder builder() {
        return new GitLabGroupApplicationsUpdatePayloadBuilder();
    }

    public static GitLabGroupApplicationsUpdatePayloadBuilder builder(final GitLabGroupApplicationsUpdatePayload from) {
        return new GitLabGroupApplicationsUpdatePayloadBuilder()
                .name(from.name())
                .scopes(from.scopes())
                .granularScopes(from.granularScopes());
    }

    public GitLabGroupApplicationsUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupApplicationsUpdatePayloadBuilder scopes(final String scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabGroupApplicationsUpdatePayloadBuilder granularScopes(final List<GitLabGroupApplicationsUpdateGranularScope> granularScopes) {
        this.granularScopes = granularScopes;
        return this;
    }

    public GitLabGroupApplicationsUpdatePayload build() {
        return new GitLabGroupApplicationsUpdatePayload(name, scopes, granularScopes);
    }
}
