package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsWorkdayPayloadBuilder {

    private String peopleReportUrl;
    private String workforceUnitsReportUrl;
    private String tokenUrl;
    private String clientId;
    private String clientSecret;
    private String refreshToken;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsWorkdayPayloadBuilder() {}

    public static GitLabProjectIntegrationsWorkdayPayloadBuilder builder() {
        return new GitLabProjectIntegrationsWorkdayPayloadBuilder();
    }

    public static GitLabProjectIntegrationsWorkdayPayloadBuilder builder(final GitLabProjectIntegrationsWorkdayPayload from) {
        return new GitLabProjectIntegrationsWorkdayPayloadBuilder()
                .peopleReportUrl(from.peopleReportUrl())
                .workforceUnitsReportUrl(from.workforceUnitsReportUrl())
                .tokenUrl(from.tokenUrl())
                .clientId(from.clientId())
                .clientSecret(from.clientSecret())
                .refreshToken(from.refreshToken())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsWorkdayPayloadBuilder peopleReportUrl(final String peopleReportUrl) {
        this.peopleReportUrl = peopleReportUrl;
        return this;
    }

    public GitLabProjectIntegrationsWorkdayPayloadBuilder workforceUnitsReportUrl(final String workforceUnitsReportUrl) {
        this.workforceUnitsReportUrl = workforceUnitsReportUrl;
        return this;
    }

    public GitLabProjectIntegrationsWorkdayPayloadBuilder tokenUrl(final String tokenUrl) {
        this.tokenUrl = tokenUrl;
        return this;
    }

    public GitLabProjectIntegrationsWorkdayPayloadBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitLabProjectIntegrationsWorkdayPayloadBuilder clientSecret(final String clientSecret) {
        this.clientSecret = clientSecret;
        return this;
    }

    public GitLabProjectIntegrationsWorkdayPayloadBuilder refreshToken(final String refreshToken) {
        this.refreshToken = refreshToken;
        return this;
    }

    public GitLabProjectIntegrationsWorkdayPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsWorkdayPayload build() {
        return new GitLabProjectIntegrationsWorkdayPayload(peopleReportUrl, workforceUnitsReportUrl, tokenUrl, clientId, clientSecret, refreshToken, useInheritedSettings);
    }
}
