package io.github.piotr_janczukowicz.gitlab.api.applications;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabApplicationsCreatePayloadBuilder {

    private String name;
    private String redirectUri;
    private String scopes;
    private Boolean confidential;
    private List<GitLabApplicationsCreateGranularScope> granularScopes;

    private GitLabApplicationsCreatePayloadBuilder() {}

    public static GitLabApplicationsCreatePayloadBuilder builder() {
        return new GitLabApplicationsCreatePayloadBuilder();
    }

    public static GitLabApplicationsCreatePayloadBuilder builder(final GitLabApplicationsCreatePayload from) {
        return new GitLabApplicationsCreatePayloadBuilder()
                .name(from.name())
                .redirectUri(from.redirectUri())
                .scopes(from.scopes())
                .confidential(from.confidential())
                .granularScopes(from.granularScopes());
    }

    public GitLabApplicationsCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabApplicationsCreatePayloadBuilder redirectUri(final String redirectUri) {
        this.redirectUri = redirectUri;
        return this;
    }

    public GitLabApplicationsCreatePayloadBuilder scopes(final String scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabApplicationsCreatePayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabApplicationsCreatePayloadBuilder granularScopes(final List<GitLabApplicationsCreateGranularScope> granularScopes) {
        this.granularScopes = granularScopes;
        return this;
    }

    public GitLabApplicationsCreatePayload build() {
        return new GitLabApplicationsCreatePayload(name, redirectUri, scopes, confidential, granularScopes);
    }
}
