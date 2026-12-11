package io.github.piotr_janczukowicz.gitlab.api.userapplications;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUserApplicationsCreatePayloadBuilder {

    private String name;
    private String redirectUri;
    private String scopes;
    private Boolean confidential;
    private List<GitLabUserApplicationsCreateGranularScope> granularScopes;

    private GitLabUserApplicationsCreatePayloadBuilder() {}

    public static GitLabUserApplicationsCreatePayloadBuilder builder() {
        return new GitLabUserApplicationsCreatePayloadBuilder();
    }

    public static GitLabUserApplicationsCreatePayloadBuilder builder(final GitLabUserApplicationsCreatePayload from) {
        return new GitLabUserApplicationsCreatePayloadBuilder()
                .name(from.name())
                .redirectUri(from.redirectUri())
                .scopes(from.scopes())
                .confidential(from.confidential())
                .granularScopes(from.granularScopes());
    }

    public GitLabUserApplicationsCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabUserApplicationsCreatePayloadBuilder redirectUri(final String redirectUri) {
        this.redirectUri = redirectUri;
        return this;
    }

    public GitLabUserApplicationsCreatePayloadBuilder scopes(final String scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabUserApplicationsCreatePayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabUserApplicationsCreatePayloadBuilder granularScopes(final List<GitLabUserApplicationsCreateGranularScope> granularScopes) {
        this.granularScopes = granularScopes;
        return this;
    }

    public GitLabUserApplicationsCreatePayload build() {
        return new GitLabUserApplicationsCreatePayload(name, redirectUri, scopes, confidential, granularScopes);
    }
}
