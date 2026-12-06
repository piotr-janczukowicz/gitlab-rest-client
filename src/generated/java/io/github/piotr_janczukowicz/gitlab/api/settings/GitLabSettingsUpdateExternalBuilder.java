package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdateExternalBuilder {

    private String externalAuthClientCert;
    private String externalAuthClientKey;
    private String externalAuthClientKeyPass;
    private String externalAuthorizationServiceDefaultLabel;
    private String externalAuthorizationServiceEnabled;
    private String externalAuthorizationServiceTimeout;
    private String externalAuthorizationServiceUrl;
    private String externalPipelineValidationServiceTimeout;
    private String externalPipelineValidationServiceToken;
    private String externalPipelineValidationServiceUrl;

    private GitLabSettingsUpdateExternalBuilder() {}

    public static GitLabSettingsUpdateExternalBuilder builder() {
        return new GitLabSettingsUpdateExternalBuilder();
    }

    public static GitLabSettingsUpdateExternalBuilder builder(final GitLabSettingsUpdateExternal from) {
        return new GitLabSettingsUpdateExternalBuilder()
                .externalAuthClientCert(from.externalAuthClientCert())
                .externalAuthClientKey(from.externalAuthClientKey())
                .externalAuthClientKeyPass(from.externalAuthClientKeyPass())
                .externalAuthorizationServiceDefaultLabel(from.externalAuthorizationServiceDefaultLabel())
                .externalAuthorizationServiceEnabled(from.externalAuthorizationServiceEnabled())
                .externalAuthorizationServiceTimeout(from.externalAuthorizationServiceTimeout())
                .externalAuthorizationServiceUrl(from.externalAuthorizationServiceUrl())
                .externalPipelineValidationServiceTimeout(from.externalPipelineValidationServiceTimeout())
                .externalPipelineValidationServiceToken(from.externalPipelineValidationServiceToken())
                .externalPipelineValidationServiceUrl(from.externalPipelineValidationServiceUrl());
    }

    public GitLabSettingsUpdateExternalBuilder externalAuthClientCert(final String externalAuthClientCert) {
        this.externalAuthClientCert = externalAuthClientCert;
        return this;
    }

    public GitLabSettingsUpdateExternalBuilder externalAuthClientKey(final String externalAuthClientKey) {
        this.externalAuthClientKey = externalAuthClientKey;
        return this;
    }

    public GitLabSettingsUpdateExternalBuilder externalAuthClientKeyPass(final String externalAuthClientKeyPass) {
        this.externalAuthClientKeyPass = externalAuthClientKeyPass;
        return this;
    }

    public GitLabSettingsUpdateExternalBuilder externalAuthorizationServiceDefaultLabel(final String externalAuthorizationServiceDefaultLabel) {
        this.externalAuthorizationServiceDefaultLabel = externalAuthorizationServiceDefaultLabel;
        return this;
    }

    public GitLabSettingsUpdateExternalBuilder externalAuthorizationServiceEnabled(final String externalAuthorizationServiceEnabled) {
        this.externalAuthorizationServiceEnabled = externalAuthorizationServiceEnabled;
        return this;
    }

    public GitLabSettingsUpdateExternalBuilder externalAuthorizationServiceTimeout(final String externalAuthorizationServiceTimeout) {
        this.externalAuthorizationServiceTimeout = externalAuthorizationServiceTimeout;
        return this;
    }

    public GitLabSettingsUpdateExternalBuilder externalAuthorizationServiceUrl(final String externalAuthorizationServiceUrl) {
        this.externalAuthorizationServiceUrl = externalAuthorizationServiceUrl;
        return this;
    }

    public GitLabSettingsUpdateExternalBuilder externalPipelineValidationServiceTimeout(final String externalPipelineValidationServiceTimeout) {
        this.externalPipelineValidationServiceTimeout = externalPipelineValidationServiceTimeout;
        return this;
    }

    public GitLabSettingsUpdateExternalBuilder externalPipelineValidationServiceToken(final String externalPipelineValidationServiceToken) {
        this.externalPipelineValidationServiceToken = externalPipelineValidationServiceToken;
        return this;
    }

    public GitLabSettingsUpdateExternalBuilder externalPipelineValidationServiceUrl(final String externalPipelineValidationServiceUrl) {
        this.externalPipelineValidationServiceUrl = externalPipelineValidationServiceUrl;
        return this;
    }

    public GitLabSettingsUpdateExternal build() {
        return new GitLabSettingsUpdateExternal(externalAuthClientCert, externalAuthClientKey, externalAuthClientKeyPass, externalAuthorizationServiceDefaultLabel, externalAuthorizationServiceEnabled, externalAuthorizationServiceTimeout, externalAuthorizationServiceUrl, externalPipelineValidationServiceTimeout, externalPipelineValidationServiceToken, externalPipelineValidationServiceUrl);
    }
}
