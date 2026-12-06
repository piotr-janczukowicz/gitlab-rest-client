package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsWorkdayServicePayloadBuilder {

    private String peopleReportUrl;
    private String workforceUnitsReportUrl;
    private String tokenUrl;
    private String clientId;
    private String clientSecret;
    private String refreshToken;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsWorkdayServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsWorkdayServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsWorkdayServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsWorkdayServicePayloadBuilder builder(final GitLabProjectIntegrationsWorkdayServicePayload from) {
        return new GitLabProjectIntegrationsWorkdayServicePayloadBuilder()
                .peopleReportUrl(from.peopleReportUrl())
                .workforceUnitsReportUrl(from.workforceUnitsReportUrl())
                .tokenUrl(from.tokenUrl())
                .clientId(from.clientId())
                .clientSecret(from.clientSecret())
                .refreshToken(from.refreshToken())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsWorkdayServicePayloadBuilder peopleReportUrl(final String peopleReportUrl) {
        this.peopleReportUrl = peopleReportUrl;
        return this;
    }

    public GitLabProjectIntegrationsWorkdayServicePayloadBuilder workforceUnitsReportUrl(final String workforceUnitsReportUrl) {
        this.workforceUnitsReportUrl = workforceUnitsReportUrl;
        return this;
    }

    public GitLabProjectIntegrationsWorkdayServicePayloadBuilder tokenUrl(final String tokenUrl) {
        this.tokenUrl = tokenUrl;
        return this;
    }

    public GitLabProjectIntegrationsWorkdayServicePayloadBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitLabProjectIntegrationsWorkdayServicePayloadBuilder clientSecret(final String clientSecret) {
        this.clientSecret = clientSecret;
        return this;
    }

    public GitLabProjectIntegrationsWorkdayServicePayloadBuilder refreshToken(final String refreshToken) {
        this.refreshToken = refreshToken;
        return this;
    }

    public GitLabProjectIntegrationsWorkdayServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsWorkdayServicePayload build() {
        return new GitLabProjectIntegrationsWorkdayServicePayload(peopleReportUrl, workforceUnitsReportUrl, tokenUrl, clientId, clientSecret, refreshToken, useInheritedSettings);
    }
}
