package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsWorkdayPayloadBuilder {

    private String peopleReportUrl;
    private String workforceUnitsReportUrl;
    private String tokenUrl;
    private String clientId;
    private String clientSecret;
    private String refreshToken;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsWorkdayPayloadBuilder() {}

    public static GitLabGroupIntegrationsWorkdayPayloadBuilder builder() {
        return new GitLabGroupIntegrationsWorkdayPayloadBuilder();
    }

    public static GitLabGroupIntegrationsWorkdayPayloadBuilder builder(final GitLabGroupIntegrationsWorkdayPayload from) {
        return new GitLabGroupIntegrationsWorkdayPayloadBuilder()
                .peopleReportUrl(from.peopleReportUrl())
                .workforceUnitsReportUrl(from.workforceUnitsReportUrl())
                .tokenUrl(from.tokenUrl())
                .clientId(from.clientId())
                .clientSecret(from.clientSecret())
                .refreshToken(from.refreshToken())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsWorkdayPayloadBuilder peopleReportUrl(final String peopleReportUrl) {
        this.peopleReportUrl = peopleReportUrl;
        return this;
    }

    public GitLabGroupIntegrationsWorkdayPayloadBuilder workforceUnitsReportUrl(final String workforceUnitsReportUrl) {
        this.workforceUnitsReportUrl = workforceUnitsReportUrl;
        return this;
    }

    public GitLabGroupIntegrationsWorkdayPayloadBuilder tokenUrl(final String tokenUrl) {
        this.tokenUrl = tokenUrl;
        return this;
    }

    public GitLabGroupIntegrationsWorkdayPayloadBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitLabGroupIntegrationsWorkdayPayloadBuilder clientSecret(final String clientSecret) {
        this.clientSecret = clientSecret;
        return this;
    }

    public GitLabGroupIntegrationsWorkdayPayloadBuilder refreshToken(final String refreshToken) {
        this.refreshToken = refreshToken;
        return this;
    }

    public GitLabGroupIntegrationsWorkdayPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsWorkdayPayload build() {
        return new GitLabGroupIntegrationsWorkdayPayload(peopleReportUrl, workforceUnitsReportUrl, tokenUrl, clientId, clientSecret, refreshToken, useInheritedSettings);
    }
}
