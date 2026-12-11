package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabApplicationBuilder {

    private Long id;
    private String applicationId;
    private String applicationName;
    private String callbackUrl;
    private Boolean confidential;
    private List<String> scopes;
    private List<GitLabGranularScope> granularScopes;
    private List<String> warnings;

    private GitLabApplicationBuilder() {}

    public static GitLabApplicationBuilder builder() {
        return new GitLabApplicationBuilder();
    }

    public static GitLabApplicationBuilder builder(final GitLabApplication from) {
        return new GitLabApplicationBuilder()
                .id(from.id())
                .applicationId(from.applicationId())
                .applicationName(from.applicationName())
                .callbackUrl(from.callbackUrl())
                .confidential(from.confidential())
                .scopes(from.scopes())
                .granularScopes(from.granularScopes())
                .warnings(from.warnings());
    }

    public GitLabApplicationBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabApplicationBuilder applicationId(final String applicationId) {
        this.applicationId = applicationId;
        return this;
    }

    public GitLabApplicationBuilder applicationName(final String applicationName) {
        this.applicationName = applicationName;
        return this;
    }

    public GitLabApplicationBuilder callbackUrl(final String callbackUrl) {
        this.callbackUrl = callbackUrl;
        return this;
    }

    public GitLabApplicationBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabApplicationBuilder scopes(final List<String> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabApplicationBuilder granularScopes(final List<GitLabGranularScope> granularScopes) {
        this.granularScopes = granularScopes;
        return this;
    }

    public GitLabApplicationBuilder warnings(final List<String> warnings) {
        this.warnings = warnings;
        return this;
    }

    public GitLabApplication build() {
        return new GitLabApplication(id, applicationId, applicationName, callbackUrl, confidential, scopes, granularScopes, warnings);
    }
}
