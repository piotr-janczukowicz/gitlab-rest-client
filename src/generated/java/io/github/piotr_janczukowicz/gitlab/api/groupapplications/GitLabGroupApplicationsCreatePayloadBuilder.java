package io.github.piotr_janczukowicz.gitlab.api.groupapplications;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupApplicationsCreatePayloadBuilder {

    private String name;
    private String redirectUri;
    private String scopes;
    private Boolean confidential;
    private List<GitLabGroupApplicationsCreateGranularScope> granularScopes;

    private GitLabGroupApplicationsCreatePayloadBuilder() {}

    public static GitLabGroupApplicationsCreatePayloadBuilder builder() {
        return new GitLabGroupApplicationsCreatePayloadBuilder();
    }

    public static GitLabGroupApplicationsCreatePayloadBuilder builder(final GitLabGroupApplicationsCreatePayload from) {
        return new GitLabGroupApplicationsCreatePayloadBuilder()
                .name(from.name())
                .redirectUri(from.redirectUri())
                .scopes(from.scopes())
                .confidential(from.confidential())
                .granularScopes(from.granularScopes());
    }

    public GitLabGroupApplicationsCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupApplicationsCreatePayloadBuilder redirectUri(final String redirectUri) {
        this.redirectUri = redirectUri;
        return this;
    }

    public GitLabGroupApplicationsCreatePayloadBuilder scopes(final String scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabGroupApplicationsCreatePayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabGroupApplicationsCreatePayloadBuilder granularScopes(final List<GitLabGroupApplicationsCreateGranularScope> granularScopes) {
        this.granularScopes = granularScopes;
        return this;
    }

    public GitLabGroupApplicationsCreatePayload build() {
        return new GitLabGroupApplicationsCreatePayload(name, redirectUri, scopes, confidential, granularScopes);
    }
}
