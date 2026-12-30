package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdateThrottleBuilder {

    private Boolean throttleAuthenticatedApiEnabled;
    private Integer throttleAuthenticatedApiPeriodInSeconds;
    private Integer throttleAuthenticatedApiRequestsPerPeriod;
    private Boolean throttleAuthenticatedDeprecatedApiEnabled;
    private Integer throttleAuthenticatedDeprecatedApiPeriodInSeconds;
    private Integer throttleAuthenticatedDeprecatedApiRequestsPerPeriod;
    private Boolean throttleAuthenticatedFilesApiEnabled;
    private Integer throttleAuthenticatedFilesApiPeriodInSeconds;
    private Integer throttleAuthenticatedFilesApiRequestsPerPeriod;
    private Boolean throttleAuthenticatedGitHttpEnabled;
    private Integer throttleAuthenticatedGitHttpPeriodInSeconds;
    private Integer throttleAuthenticatedGitHttpRequestsPerPeriod;
    private Boolean throttleAuthenticatedGitLfsEnabled;
    private Integer throttleAuthenticatedGitLfsPeriodInSeconds;
    private Integer throttleAuthenticatedGitLfsRequestsPerPeriod;
    private Boolean throttleAuthenticatedMcpEnabled;
    private Integer throttleAuthenticatedMcpPeriodInSeconds;
    private Integer throttleAuthenticatedMcpRequestsPerPeriod;
    private Boolean throttleAuthenticatedDependencyProxyEnabled;
    private Integer throttleAuthenticatedDependencyProxyPeriodInSeconds;
    private Integer throttleAuthenticatedDependencyProxyRequestsPerPeriod;
    private Boolean throttleAuthenticatedPackagesApiEnabled;
    private Integer throttleAuthenticatedPackagesApiPeriodInSeconds;
    private Integer throttleAuthenticatedPackagesApiRequestsPerPeriod;
    private Boolean throttleAuthenticatedWebEnabled;
    private Integer throttleAuthenticatedWebPeriodInSeconds;
    private Integer throttleAuthenticatedWebRequestsPerPeriod;
    private Boolean throttleProtectedPathsEnabled;
    private Integer throttleProtectedPathsPeriodInSeconds;
    private Integer throttleProtectedPathsRequestsPerPeriod;
    private Boolean throttleUnauthenticatedApiEnabled;
    private Integer throttleUnauthenticatedApiPeriodInSeconds;
    private Integer throttleUnauthenticatedApiRequestsPerPeriod;
    private Boolean throttleUnauthenticatedDeprecatedApiEnabled;
    private Integer throttleUnauthenticatedDeprecatedApiPeriodInSeconds;
    private Integer throttleUnauthenticatedDeprecatedApiRequestsPerPeriod;
    private Boolean throttleUnauthenticatedFilesApiEnabled;
    private Integer throttleUnauthenticatedFilesApiPeriodInSeconds;
    private Integer throttleUnauthenticatedFilesApiRequestsPerPeriod;
    private Boolean throttleUnauthenticatedEnabled;
    private Boolean throttleUnauthenticatedGitHttpEnabled;
    private Integer throttleUnauthenticatedGitHttpPeriodInSeconds;
    private Integer throttleUnauthenticatedGitHttpRequestsPerPeriod;
    private Boolean throttleUnauthenticatedPackagesApiEnabled;
    private Integer throttleUnauthenticatedPackagesApiPeriodInSeconds;
    private Integer throttleUnauthenticatedPackagesApiRequestsPerPeriod;
    private Integer throttleUnauthenticatedPeriodInSeconds;
    private Integer throttleUnauthenticatedRequestsPerPeriod;
    private Boolean throttleUnauthenticatedWebEnabled;
    private Integer throttleUnauthenticatedWebPeriodInSeconds;
    private Integer throttleUnauthenticatedWebRequestsPerPeriod;
    private Boolean throttleIncidentManagementNotificationEnabled;
    private Integer throttleIncidentManagementNotificationPerPeriod;
    private Integer throttleIncidentManagementNotificationPeriodInSeconds;

    private GitLabSettingsUpdateThrottleBuilder() {}

    public static GitLabSettingsUpdateThrottleBuilder builder() {
        return new GitLabSettingsUpdateThrottleBuilder();
    }

    public static GitLabSettingsUpdateThrottleBuilder builder(final GitLabSettingsUpdateThrottle from) {
        return new GitLabSettingsUpdateThrottleBuilder()
                .throttleAuthenticatedApiEnabled(from.throttleAuthenticatedApiEnabled())
                .throttleAuthenticatedApiPeriodInSeconds(from.throttleAuthenticatedApiPeriodInSeconds())
                .throttleAuthenticatedApiRequestsPerPeriod(from.throttleAuthenticatedApiRequestsPerPeriod())
                .throttleAuthenticatedDeprecatedApiEnabled(from.throttleAuthenticatedDeprecatedApiEnabled())
                .throttleAuthenticatedDeprecatedApiPeriodInSeconds(from.throttleAuthenticatedDeprecatedApiPeriodInSeconds())
                .throttleAuthenticatedDeprecatedApiRequestsPerPeriod(from.throttleAuthenticatedDeprecatedApiRequestsPerPeriod())
                .throttleAuthenticatedFilesApiEnabled(from.throttleAuthenticatedFilesApiEnabled())
                .throttleAuthenticatedFilesApiPeriodInSeconds(from.throttleAuthenticatedFilesApiPeriodInSeconds())
                .throttleAuthenticatedFilesApiRequestsPerPeriod(from.throttleAuthenticatedFilesApiRequestsPerPeriod())
                .throttleAuthenticatedGitHttpEnabled(from.throttleAuthenticatedGitHttpEnabled())
                .throttleAuthenticatedGitHttpPeriodInSeconds(from.throttleAuthenticatedGitHttpPeriodInSeconds())
                .throttleAuthenticatedGitHttpRequestsPerPeriod(from.throttleAuthenticatedGitHttpRequestsPerPeriod())
                .throttleAuthenticatedGitLfsEnabled(from.throttleAuthenticatedGitLfsEnabled())
                .throttleAuthenticatedGitLfsPeriodInSeconds(from.throttleAuthenticatedGitLfsPeriodInSeconds())
                .throttleAuthenticatedGitLfsRequestsPerPeriod(from.throttleAuthenticatedGitLfsRequestsPerPeriod())
                .throttleAuthenticatedMcpEnabled(from.throttleAuthenticatedMcpEnabled())
                .throttleAuthenticatedMcpPeriodInSeconds(from.throttleAuthenticatedMcpPeriodInSeconds())
                .throttleAuthenticatedMcpRequestsPerPeriod(from.throttleAuthenticatedMcpRequestsPerPeriod())
                .throttleAuthenticatedDependencyProxyEnabled(from.throttleAuthenticatedDependencyProxyEnabled())
                .throttleAuthenticatedDependencyProxyPeriodInSeconds(from.throttleAuthenticatedDependencyProxyPeriodInSeconds())
                .throttleAuthenticatedDependencyProxyRequestsPerPeriod(from.throttleAuthenticatedDependencyProxyRequestsPerPeriod())
                .throttleAuthenticatedPackagesApiEnabled(from.throttleAuthenticatedPackagesApiEnabled())
                .throttleAuthenticatedPackagesApiPeriodInSeconds(from.throttleAuthenticatedPackagesApiPeriodInSeconds())
                .throttleAuthenticatedPackagesApiRequestsPerPeriod(from.throttleAuthenticatedPackagesApiRequestsPerPeriod())
                .throttleAuthenticatedWebEnabled(from.throttleAuthenticatedWebEnabled())
                .throttleAuthenticatedWebPeriodInSeconds(from.throttleAuthenticatedWebPeriodInSeconds())
                .throttleAuthenticatedWebRequestsPerPeriod(from.throttleAuthenticatedWebRequestsPerPeriod())
                .throttleProtectedPathsEnabled(from.throttleProtectedPathsEnabled())
                .throttleProtectedPathsPeriodInSeconds(from.throttleProtectedPathsPeriodInSeconds())
                .throttleProtectedPathsRequestsPerPeriod(from.throttleProtectedPathsRequestsPerPeriod())
                .throttleUnauthenticatedApiEnabled(from.throttleUnauthenticatedApiEnabled())
                .throttleUnauthenticatedApiPeriodInSeconds(from.throttleUnauthenticatedApiPeriodInSeconds())
                .throttleUnauthenticatedApiRequestsPerPeriod(from.throttleUnauthenticatedApiRequestsPerPeriod())
                .throttleUnauthenticatedDeprecatedApiEnabled(from.throttleUnauthenticatedDeprecatedApiEnabled())
                .throttleUnauthenticatedDeprecatedApiPeriodInSeconds(from.throttleUnauthenticatedDeprecatedApiPeriodInSeconds())
                .throttleUnauthenticatedDeprecatedApiRequestsPerPeriod(from.throttleUnauthenticatedDeprecatedApiRequestsPerPeriod())
                .throttleUnauthenticatedFilesApiEnabled(from.throttleUnauthenticatedFilesApiEnabled())
                .throttleUnauthenticatedFilesApiPeriodInSeconds(from.throttleUnauthenticatedFilesApiPeriodInSeconds())
                .throttleUnauthenticatedFilesApiRequestsPerPeriod(from.throttleUnauthenticatedFilesApiRequestsPerPeriod())
                .throttleUnauthenticatedEnabled(from.throttleUnauthenticatedEnabled())
                .throttleUnauthenticatedGitHttpEnabled(from.throttleUnauthenticatedGitHttpEnabled())
                .throttleUnauthenticatedGitHttpPeriodInSeconds(from.throttleUnauthenticatedGitHttpPeriodInSeconds())
                .throttleUnauthenticatedGitHttpRequestsPerPeriod(from.throttleUnauthenticatedGitHttpRequestsPerPeriod())
                .throttleUnauthenticatedPackagesApiEnabled(from.throttleUnauthenticatedPackagesApiEnabled())
                .throttleUnauthenticatedPackagesApiPeriodInSeconds(from.throttleUnauthenticatedPackagesApiPeriodInSeconds())
                .throttleUnauthenticatedPackagesApiRequestsPerPeriod(from.throttleUnauthenticatedPackagesApiRequestsPerPeriod())
                .throttleUnauthenticatedPeriodInSeconds(from.throttleUnauthenticatedPeriodInSeconds())
                .throttleUnauthenticatedRequestsPerPeriod(from.throttleUnauthenticatedRequestsPerPeriod())
                .throttleUnauthenticatedWebEnabled(from.throttleUnauthenticatedWebEnabled())
                .throttleUnauthenticatedWebPeriodInSeconds(from.throttleUnauthenticatedWebPeriodInSeconds())
                .throttleUnauthenticatedWebRequestsPerPeriod(from.throttleUnauthenticatedWebRequestsPerPeriod())
                .throttleIncidentManagementNotificationEnabled(from.throttleIncidentManagementNotificationEnabled())
                .throttleIncidentManagementNotificationPerPeriod(from.throttleIncidentManagementNotificationPerPeriod())
                .throttleIncidentManagementNotificationPeriodInSeconds(from.throttleIncidentManagementNotificationPeriodInSeconds());
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedApiEnabled(final Boolean throttleAuthenticatedApiEnabled) {
        this.throttleAuthenticatedApiEnabled = throttleAuthenticatedApiEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedApiPeriodInSeconds(final Integer throttleAuthenticatedApiPeriodInSeconds) {
        this.throttleAuthenticatedApiPeriodInSeconds = throttleAuthenticatedApiPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedApiRequestsPerPeriod(final Integer throttleAuthenticatedApiRequestsPerPeriod) {
        this.throttleAuthenticatedApiRequestsPerPeriod = throttleAuthenticatedApiRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedDeprecatedApiEnabled(final Boolean throttleAuthenticatedDeprecatedApiEnabled) {
        this.throttleAuthenticatedDeprecatedApiEnabled = throttleAuthenticatedDeprecatedApiEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedDeprecatedApiPeriodInSeconds(final Integer throttleAuthenticatedDeprecatedApiPeriodInSeconds) {
        this.throttleAuthenticatedDeprecatedApiPeriodInSeconds = throttleAuthenticatedDeprecatedApiPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedDeprecatedApiRequestsPerPeriod(final Integer throttleAuthenticatedDeprecatedApiRequestsPerPeriod) {
        this.throttleAuthenticatedDeprecatedApiRequestsPerPeriod = throttleAuthenticatedDeprecatedApiRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedFilesApiEnabled(final Boolean throttleAuthenticatedFilesApiEnabled) {
        this.throttleAuthenticatedFilesApiEnabled = throttleAuthenticatedFilesApiEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedFilesApiPeriodInSeconds(final Integer throttleAuthenticatedFilesApiPeriodInSeconds) {
        this.throttleAuthenticatedFilesApiPeriodInSeconds = throttleAuthenticatedFilesApiPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedFilesApiRequestsPerPeriod(final Integer throttleAuthenticatedFilesApiRequestsPerPeriod) {
        this.throttleAuthenticatedFilesApiRequestsPerPeriod = throttleAuthenticatedFilesApiRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedGitHttpEnabled(final Boolean throttleAuthenticatedGitHttpEnabled) {
        this.throttleAuthenticatedGitHttpEnabled = throttleAuthenticatedGitHttpEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedGitHttpPeriodInSeconds(final Integer throttleAuthenticatedGitHttpPeriodInSeconds) {
        this.throttleAuthenticatedGitHttpPeriodInSeconds = throttleAuthenticatedGitHttpPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedGitHttpRequestsPerPeriod(final Integer throttleAuthenticatedGitHttpRequestsPerPeriod) {
        this.throttleAuthenticatedGitHttpRequestsPerPeriod = throttleAuthenticatedGitHttpRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedGitLfsEnabled(final Boolean throttleAuthenticatedGitLfsEnabled) {
        this.throttleAuthenticatedGitLfsEnabled = throttleAuthenticatedGitLfsEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedGitLfsPeriodInSeconds(final Integer throttleAuthenticatedGitLfsPeriodInSeconds) {
        this.throttleAuthenticatedGitLfsPeriodInSeconds = throttleAuthenticatedGitLfsPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedGitLfsRequestsPerPeriod(final Integer throttleAuthenticatedGitLfsRequestsPerPeriod) {
        this.throttleAuthenticatedGitLfsRequestsPerPeriod = throttleAuthenticatedGitLfsRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedMcpEnabled(final Boolean throttleAuthenticatedMcpEnabled) {
        this.throttleAuthenticatedMcpEnabled = throttleAuthenticatedMcpEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedMcpPeriodInSeconds(final Integer throttleAuthenticatedMcpPeriodInSeconds) {
        this.throttleAuthenticatedMcpPeriodInSeconds = throttleAuthenticatedMcpPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedMcpRequestsPerPeriod(final Integer throttleAuthenticatedMcpRequestsPerPeriod) {
        this.throttleAuthenticatedMcpRequestsPerPeriod = throttleAuthenticatedMcpRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedDependencyProxyEnabled(final Boolean throttleAuthenticatedDependencyProxyEnabled) {
        this.throttleAuthenticatedDependencyProxyEnabled = throttleAuthenticatedDependencyProxyEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedDependencyProxyPeriodInSeconds(final Integer throttleAuthenticatedDependencyProxyPeriodInSeconds) {
        this.throttleAuthenticatedDependencyProxyPeriodInSeconds = throttleAuthenticatedDependencyProxyPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedDependencyProxyRequestsPerPeriod(final Integer throttleAuthenticatedDependencyProxyRequestsPerPeriod) {
        this.throttleAuthenticatedDependencyProxyRequestsPerPeriod = throttleAuthenticatedDependencyProxyRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedPackagesApiEnabled(final Boolean throttleAuthenticatedPackagesApiEnabled) {
        this.throttleAuthenticatedPackagesApiEnabled = throttleAuthenticatedPackagesApiEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedPackagesApiPeriodInSeconds(final Integer throttleAuthenticatedPackagesApiPeriodInSeconds) {
        this.throttleAuthenticatedPackagesApiPeriodInSeconds = throttleAuthenticatedPackagesApiPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedPackagesApiRequestsPerPeriod(final Integer throttleAuthenticatedPackagesApiRequestsPerPeriod) {
        this.throttleAuthenticatedPackagesApiRequestsPerPeriod = throttleAuthenticatedPackagesApiRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedWebEnabled(final Boolean throttleAuthenticatedWebEnabled) {
        this.throttleAuthenticatedWebEnabled = throttleAuthenticatedWebEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedWebPeriodInSeconds(final Integer throttleAuthenticatedWebPeriodInSeconds) {
        this.throttleAuthenticatedWebPeriodInSeconds = throttleAuthenticatedWebPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedWebRequestsPerPeriod(final Integer throttleAuthenticatedWebRequestsPerPeriod) {
        this.throttleAuthenticatedWebRequestsPerPeriod = throttleAuthenticatedWebRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleProtectedPathsEnabled(final Boolean throttleProtectedPathsEnabled) {
        this.throttleProtectedPathsEnabled = throttleProtectedPathsEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleProtectedPathsPeriodInSeconds(final Integer throttleProtectedPathsPeriodInSeconds) {
        this.throttleProtectedPathsPeriodInSeconds = throttleProtectedPathsPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleProtectedPathsRequestsPerPeriod(final Integer throttleProtectedPathsRequestsPerPeriod) {
        this.throttleProtectedPathsRequestsPerPeriod = throttleProtectedPathsRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedApiEnabled(final Boolean throttleUnauthenticatedApiEnabled) {
        this.throttleUnauthenticatedApiEnabled = throttleUnauthenticatedApiEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedApiPeriodInSeconds(final Integer throttleUnauthenticatedApiPeriodInSeconds) {
        this.throttleUnauthenticatedApiPeriodInSeconds = throttleUnauthenticatedApiPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedApiRequestsPerPeriod(final Integer throttleUnauthenticatedApiRequestsPerPeriod) {
        this.throttleUnauthenticatedApiRequestsPerPeriod = throttleUnauthenticatedApiRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedDeprecatedApiEnabled(final Boolean throttleUnauthenticatedDeprecatedApiEnabled) {
        this.throttleUnauthenticatedDeprecatedApiEnabled = throttleUnauthenticatedDeprecatedApiEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedDeprecatedApiPeriodInSeconds(final Integer throttleUnauthenticatedDeprecatedApiPeriodInSeconds) {
        this.throttleUnauthenticatedDeprecatedApiPeriodInSeconds = throttleUnauthenticatedDeprecatedApiPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedDeprecatedApiRequestsPerPeriod(final Integer throttleUnauthenticatedDeprecatedApiRequestsPerPeriod) {
        this.throttleUnauthenticatedDeprecatedApiRequestsPerPeriod = throttleUnauthenticatedDeprecatedApiRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedFilesApiEnabled(final Boolean throttleUnauthenticatedFilesApiEnabled) {
        this.throttleUnauthenticatedFilesApiEnabled = throttleUnauthenticatedFilesApiEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedFilesApiPeriodInSeconds(final Integer throttleUnauthenticatedFilesApiPeriodInSeconds) {
        this.throttleUnauthenticatedFilesApiPeriodInSeconds = throttleUnauthenticatedFilesApiPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedFilesApiRequestsPerPeriod(final Integer throttleUnauthenticatedFilesApiRequestsPerPeriod) {
        this.throttleUnauthenticatedFilesApiRequestsPerPeriod = throttleUnauthenticatedFilesApiRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedEnabled(final Boolean throttleUnauthenticatedEnabled) {
        this.throttleUnauthenticatedEnabled = throttleUnauthenticatedEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedGitHttpEnabled(final Boolean throttleUnauthenticatedGitHttpEnabled) {
        this.throttleUnauthenticatedGitHttpEnabled = throttleUnauthenticatedGitHttpEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedGitHttpPeriodInSeconds(final Integer throttleUnauthenticatedGitHttpPeriodInSeconds) {
        this.throttleUnauthenticatedGitHttpPeriodInSeconds = throttleUnauthenticatedGitHttpPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedGitHttpRequestsPerPeriod(final Integer throttleUnauthenticatedGitHttpRequestsPerPeriod) {
        this.throttleUnauthenticatedGitHttpRequestsPerPeriod = throttleUnauthenticatedGitHttpRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedPackagesApiEnabled(final Boolean throttleUnauthenticatedPackagesApiEnabled) {
        this.throttleUnauthenticatedPackagesApiEnabled = throttleUnauthenticatedPackagesApiEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedPackagesApiPeriodInSeconds(final Integer throttleUnauthenticatedPackagesApiPeriodInSeconds) {
        this.throttleUnauthenticatedPackagesApiPeriodInSeconds = throttleUnauthenticatedPackagesApiPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedPackagesApiRequestsPerPeriod(final Integer throttleUnauthenticatedPackagesApiRequestsPerPeriod) {
        this.throttleUnauthenticatedPackagesApiRequestsPerPeriod = throttleUnauthenticatedPackagesApiRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedPeriodInSeconds(final Integer throttleUnauthenticatedPeriodInSeconds) {
        this.throttleUnauthenticatedPeriodInSeconds = throttleUnauthenticatedPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedRequestsPerPeriod(final Integer throttleUnauthenticatedRequestsPerPeriod) {
        this.throttleUnauthenticatedRequestsPerPeriod = throttleUnauthenticatedRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedWebEnabled(final Boolean throttleUnauthenticatedWebEnabled) {
        this.throttleUnauthenticatedWebEnabled = throttleUnauthenticatedWebEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedWebPeriodInSeconds(final Integer throttleUnauthenticatedWebPeriodInSeconds) {
        this.throttleUnauthenticatedWebPeriodInSeconds = throttleUnauthenticatedWebPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedWebRequestsPerPeriod(final Integer throttleUnauthenticatedWebRequestsPerPeriod) {
        this.throttleUnauthenticatedWebRequestsPerPeriod = throttleUnauthenticatedWebRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleIncidentManagementNotificationEnabled(final Boolean throttleIncidentManagementNotificationEnabled) {
        this.throttleIncidentManagementNotificationEnabled = throttleIncidentManagementNotificationEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleIncidentManagementNotificationPerPeriod(final Integer throttleIncidentManagementNotificationPerPeriod) {
        this.throttleIncidentManagementNotificationPerPeriod = throttleIncidentManagementNotificationPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleIncidentManagementNotificationPeriodInSeconds(final Integer throttleIncidentManagementNotificationPeriodInSeconds) {
        this.throttleIncidentManagementNotificationPeriodInSeconds = throttleIncidentManagementNotificationPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottle build() {
        return new GitLabSettingsUpdateThrottle(throttleAuthenticatedApiEnabled, throttleAuthenticatedApiPeriodInSeconds, throttleAuthenticatedApiRequestsPerPeriod, throttleAuthenticatedDeprecatedApiEnabled, throttleAuthenticatedDeprecatedApiPeriodInSeconds, throttleAuthenticatedDeprecatedApiRequestsPerPeriod, throttleAuthenticatedFilesApiEnabled, throttleAuthenticatedFilesApiPeriodInSeconds, throttleAuthenticatedFilesApiRequestsPerPeriod, throttleAuthenticatedGitHttpEnabled, throttleAuthenticatedGitHttpPeriodInSeconds, throttleAuthenticatedGitHttpRequestsPerPeriod, throttleAuthenticatedGitLfsEnabled, throttleAuthenticatedGitLfsPeriodInSeconds, throttleAuthenticatedGitLfsRequestsPerPeriod, throttleAuthenticatedMcpEnabled, throttleAuthenticatedMcpPeriodInSeconds, throttleAuthenticatedMcpRequestsPerPeriod, throttleAuthenticatedDependencyProxyEnabled, throttleAuthenticatedDependencyProxyPeriodInSeconds, throttleAuthenticatedDependencyProxyRequestsPerPeriod, throttleAuthenticatedPackagesApiEnabled, throttleAuthenticatedPackagesApiPeriodInSeconds, throttleAuthenticatedPackagesApiRequestsPerPeriod, throttleAuthenticatedWebEnabled, throttleAuthenticatedWebPeriodInSeconds, throttleAuthenticatedWebRequestsPerPeriod, throttleProtectedPathsEnabled, throttleProtectedPathsPeriodInSeconds, throttleProtectedPathsRequestsPerPeriod, throttleUnauthenticatedApiEnabled, throttleUnauthenticatedApiPeriodInSeconds, throttleUnauthenticatedApiRequestsPerPeriod, throttleUnauthenticatedDeprecatedApiEnabled, throttleUnauthenticatedDeprecatedApiPeriodInSeconds, throttleUnauthenticatedDeprecatedApiRequestsPerPeriod, throttleUnauthenticatedFilesApiEnabled, throttleUnauthenticatedFilesApiPeriodInSeconds, throttleUnauthenticatedFilesApiRequestsPerPeriod, throttleUnauthenticatedEnabled, throttleUnauthenticatedGitHttpEnabled, throttleUnauthenticatedGitHttpPeriodInSeconds, throttleUnauthenticatedGitHttpRequestsPerPeriod, throttleUnauthenticatedPackagesApiEnabled, throttleUnauthenticatedPackagesApiPeriodInSeconds, throttleUnauthenticatedPackagesApiRequestsPerPeriod, throttleUnauthenticatedPeriodInSeconds, throttleUnauthenticatedRequestsPerPeriod, throttleUnauthenticatedWebEnabled, throttleUnauthenticatedWebPeriodInSeconds, throttleUnauthenticatedWebRequestsPerPeriod, throttleIncidentManagementNotificationEnabled, throttleIncidentManagementNotificationPerPeriod, throttleIncidentManagementNotificationPeriodInSeconds);
    }
}
