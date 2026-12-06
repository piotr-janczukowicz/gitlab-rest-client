package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApplicationSettingExternalBuilder {

    private String externalPipelineValidationServiceTimeout;
    private String externalPipelineValidationServiceToken;
    private String externalPipelineValidationServiceUrl;
    private String externalAuthClientCert;
    private String externalAuthClientKey;
    private String externalAuthClientKeyPass;
    private String externalAuthorizationServiceDefaultLabel;
    private String externalAuthorizationServiceEnabled;
    private String externalAuthorizationServiceTimeout;
    private String externalAuthorizationServiceUrl;

    private GitLabApplicationSettingExternalBuilder() {}

    public static GitLabApplicationSettingExternalBuilder builder() {
        return new GitLabApplicationSettingExternalBuilder();
    }

    public static GitLabApplicationSettingExternalBuilder builder(final GitLabApplicationSettingExternal from) {
        return new GitLabApplicationSettingExternalBuilder()
                .externalPipelineValidationServiceTimeout(from.externalPipelineValidationServiceTimeout())
                .externalPipelineValidationServiceToken(from.externalPipelineValidationServiceToken())
                .externalPipelineValidationServiceUrl(from.externalPipelineValidationServiceUrl())
                .externalAuthClientCert(from.externalAuthClientCert())
                .externalAuthClientKey(from.externalAuthClientKey())
                .externalAuthClientKeyPass(from.externalAuthClientKeyPass())
                .externalAuthorizationServiceDefaultLabel(from.externalAuthorizationServiceDefaultLabel())
                .externalAuthorizationServiceEnabled(from.externalAuthorizationServiceEnabled())
                .externalAuthorizationServiceTimeout(from.externalAuthorizationServiceTimeout())
                .externalAuthorizationServiceUrl(from.externalAuthorizationServiceUrl());
    }

    public GitLabApplicationSettingExternalBuilder externalPipelineValidationServiceTimeout(final String externalPipelineValidationServiceTimeout) {
        this.externalPipelineValidationServiceTimeout = externalPipelineValidationServiceTimeout;
        return this;
    }

    public GitLabApplicationSettingExternalBuilder externalPipelineValidationServiceToken(final String externalPipelineValidationServiceToken) {
        this.externalPipelineValidationServiceToken = externalPipelineValidationServiceToken;
        return this;
    }

    public GitLabApplicationSettingExternalBuilder externalPipelineValidationServiceUrl(final String externalPipelineValidationServiceUrl) {
        this.externalPipelineValidationServiceUrl = externalPipelineValidationServiceUrl;
        return this;
    }

    public GitLabApplicationSettingExternalBuilder externalAuthClientCert(final String externalAuthClientCert) {
        this.externalAuthClientCert = externalAuthClientCert;
        return this;
    }

    public GitLabApplicationSettingExternalBuilder externalAuthClientKey(final String externalAuthClientKey) {
        this.externalAuthClientKey = externalAuthClientKey;
        return this;
    }

    public GitLabApplicationSettingExternalBuilder externalAuthClientKeyPass(final String externalAuthClientKeyPass) {
        this.externalAuthClientKeyPass = externalAuthClientKeyPass;
        return this;
    }

    public GitLabApplicationSettingExternalBuilder externalAuthorizationServiceDefaultLabel(final String externalAuthorizationServiceDefaultLabel) {
        this.externalAuthorizationServiceDefaultLabel = externalAuthorizationServiceDefaultLabel;
        return this;
    }

    public GitLabApplicationSettingExternalBuilder externalAuthorizationServiceEnabled(final String externalAuthorizationServiceEnabled) {
        this.externalAuthorizationServiceEnabled = externalAuthorizationServiceEnabled;
        return this;
    }

    public GitLabApplicationSettingExternalBuilder externalAuthorizationServiceTimeout(final String externalAuthorizationServiceTimeout) {
        this.externalAuthorizationServiceTimeout = externalAuthorizationServiceTimeout;
        return this;
    }

    public GitLabApplicationSettingExternalBuilder externalAuthorizationServiceUrl(final String externalAuthorizationServiceUrl) {
        this.externalAuthorizationServiceUrl = externalAuthorizationServiceUrl;
        return this;
    }

    public GitLabApplicationSettingExternal build() {
        return new GitLabApplicationSettingExternal(externalPipelineValidationServiceTimeout, externalPipelineValidationServiceToken, externalPipelineValidationServiceUrl, externalAuthClientCert, externalAuthClientKey, externalAuthClientKeyPass, externalAuthorizationServiceDefaultLabel, externalAuthorizationServiceEnabled, externalAuthorizationServiceTimeout, externalAuthorizationServiceUrl);
    }
}
