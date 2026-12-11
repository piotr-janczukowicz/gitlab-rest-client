package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabApplicationWithSecretBuilder {

    private Long id;
    private String applicationId;
    private String applicationName;
    private String callbackUrl;
    private Boolean confidential;
    private List<String> scopes;
    private List<GitLabGranularScope> granularScopes;
    private List<String> warnings;
    private String secret;

    private GitLabApplicationWithSecretBuilder() {}

    public static GitLabApplicationWithSecretBuilder builder() {
        return new GitLabApplicationWithSecretBuilder();
    }

    public static GitLabApplicationWithSecretBuilder builder(final GitLabApplicationWithSecret from) {
        return new GitLabApplicationWithSecretBuilder()
                .id(from.id())
                .applicationId(from.applicationId())
                .applicationName(from.applicationName())
                .callbackUrl(from.callbackUrl())
                .confidential(from.confidential())
                .scopes(from.scopes())
                .granularScopes(from.granularScopes())
                .warnings(from.warnings())
                .secret(from.secret());
    }

    public GitLabApplicationWithSecretBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabApplicationWithSecretBuilder applicationId(final String applicationId) {
        this.applicationId = applicationId;
        return this;
    }

    public GitLabApplicationWithSecretBuilder applicationName(final String applicationName) {
        this.applicationName = applicationName;
        return this;
    }

    public GitLabApplicationWithSecretBuilder callbackUrl(final String callbackUrl) {
        this.callbackUrl = callbackUrl;
        return this;
    }

    public GitLabApplicationWithSecretBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabApplicationWithSecretBuilder scopes(final List<String> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabApplicationWithSecretBuilder granularScopes(final List<GitLabGranularScope> granularScopes) {
        this.granularScopes = granularScopes;
        return this;
    }

    public GitLabApplicationWithSecretBuilder warnings(final List<String> warnings) {
        this.warnings = warnings;
        return this;
    }

    public GitLabApplicationWithSecretBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public GitLabApplicationWithSecret build() {
        return new GitLabApplicationWithSecret(id, applicationId, applicationName, callbackUrl, confidential, scopes, granularScopes, warnings, secret);
    }
}
