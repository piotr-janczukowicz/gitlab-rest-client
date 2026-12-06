package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdateThrottleBuilder {

    private String throttleAuthenticatedApiEnabled;
    private String throttleAuthenticatedApiPeriodInSeconds;
    private String throttleAuthenticatedApiRequestsPerPeriod;
    private String throttleAuthenticatedDeprecatedApiEnabled;
    private String throttleAuthenticatedDeprecatedApiPeriodInSeconds;
    private String throttleAuthenticatedDeprecatedApiRequestsPerPeriod;
    private String throttleAuthenticatedFilesApiEnabled;
    private String throttleAuthenticatedFilesApiPeriodInSeconds;
    private String throttleAuthenticatedFilesApiRequestsPerPeriod;
    private String throttleAuthenticatedGitHttpEnabled;
    private String throttleAuthenticatedGitHttpPeriodInSeconds;
    private String throttleAuthenticatedGitHttpRequestsPerPeriod;
    private String throttleAuthenticatedGitLfsEnabled;
    private String throttleAuthenticatedGitLfsPeriodInSeconds;
    private String throttleAuthenticatedGitLfsRequestsPerPeriod;
    private String throttleAuthenticatedMcpEnabled;
    private String throttleAuthenticatedMcpPeriodInSeconds;
    private String throttleAuthenticatedMcpRequestsPerPeriod;
    private String throttleAuthenticatedDependencyProxyEnabled;
    private String throttleAuthenticatedDependencyProxyPeriodInSeconds;
    private String throttleAuthenticatedDependencyProxyRequestsPerPeriod;
    private String throttleAuthenticatedPackagesApiEnabled;
    private String throttleAuthenticatedPackagesApiPeriodInSeconds;
    private String throttleAuthenticatedPackagesApiRequestsPerPeriod;
    private String throttleAuthenticatedWebEnabled;
    private String throttleAuthenticatedWebPeriodInSeconds;
    private String throttleAuthenticatedWebRequestsPerPeriod;
    private String throttleProtectedPathsEnabled;
    private String throttleProtectedPathsPeriodInSeconds;
    private String throttleProtectedPathsRequestsPerPeriod;
    private String throttleUnauthenticatedApiEnabled;
    private String throttleUnauthenticatedApiPeriodInSeconds;
    private String throttleUnauthenticatedApiRequestsPerPeriod;
    private String throttleUnauthenticatedDeprecatedApiEnabled;
    private String throttleUnauthenticatedDeprecatedApiPeriodInSeconds;
    private String throttleUnauthenticatedDeprecatedApiRequestsPerPeriod;
    private String throttleUnauthenticatedFilesApiEnabled;
    private String throttleUnauthenticatedFilesApiPeriodInSeconds;
    private String throttleUnauthenticatedFilesApiRequestsPerPeriod;
    private String throttleUnauthenticatedEnabled;
    private String throttleUnauthenticatedGitHttpEnabled;
    private String throttleUnauthenticatedGitHttpPeriodInSeconds;
    private String throttleUnauthenticatedGitHttpRequestsPerPeriod;
    private String throttleUnauthenticatedPackagesApiEnabled;
    private String throttleUnauthenticatedPackagesApiPeriodInSeconds;
    private String throttleUnauthenticatedPackagesApiRequestsPerPeriod;
    private String throttleUnauthenticatedPeriodInSeconds;
    private String throttleUnauthenticatedRequestsPerPeriod;
    private String throttleUnauthenticatedWebEnabled;
    private String throttleUnauthenticatedWebPeriodInSeconds;
    private String throttleUnauthenticatedWebRequestsPerPeriod;
    private String throttleIncidentManagementNotificationEnabled;
    private String throttleIncidentManagementNotificationPerPeriod;
    private String throttleIncidentManagementNotificationPeriodInSeconds;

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

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedApiEnabled(final String throttleAuthenticatedApiEnabled) {
        this.throttleAuthenticatedApiEnabled = throttleAuthenticatedApiEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedApiPeriodInSeconds(final String throttleAuthenticatedApiPeriodInSeconds) {
        this.throttleAuthenticatedApiPeriodInSeconds = throttleAuthenticatedApiPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedApiRequestsPerPeriod(final String throttleAuthenticatedApiRequestsPerPeriod) {
        this.throttleAuthenticatedApiRequestsPerPeriod = throttleAuthenticatedApiRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedDeprecatedApiEnabled(final String throttleAuthenticatedDeprecatedApiEnabled) {
        this.throttleAuthenticatedDeprecatedApiEnabled = throttleAuthenticatedDeprecatedApiEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedDeprecatedApiPeriodInSeconds(final String throttleAuthenticatedDeprecatedApiPeriodInSeconds) {
        this.throttleAuthenticatedDeprecatedApiPeriodInSeconds = throttleAuthenticatedDeprecatedApiPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedDeprecatedApiRequestsPerPeriod(final String throttleAuthenticatedDeprecatedApiRequestsPerPeriod) {
        this.throttleAuthenticatedDeprecatedApiRequestsPerPeriod = throttleAuthenticatedDeprecatedApiRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedFilesApiEnabled(final String throttleAuthenticatedFilesApiEnabled) {
        this.throttleAuthenticatedFilesApiEnabled = throttleAuthenticatedFilesApiEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedFilesApiPeriodInSeconds(final String throttleAuthenticatedFilesApiPeriodInSeconds) {
        this.throttleAuthenticatedFilesApiPeriodInSeconds = throttleAuthenticatedFilesApiPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedFilesApiRequestsPerPeriod(final String throttleAuthenticatedFilesApiRequestsPerPeriod) {
        this.throttleAuthenticatedFilesApiRequestsPerPeriod = throttleAuthenticatedFilesApiRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedGitHttpEnabled(final String throttleAuthenticatedGitHttpEnabled) {
        this.throttleAuthenticatedGitHttpEnabled = throttleAuthenticatedGitHttpEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedGitHttpPeriodInSeconds(final String throttleAuthenticatedGitHttpPeriodInSeconds) {
        this.throttleAuthenticatedGitHttpPeriodInSeconds = throttleAuthenticatedGitHttpPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedGitHttpRequestsPerPeriod(final String throttleAuthenticatedGitHttpRequestsPerPeriod) {
        this.throttleAuthenticatedGitHttpRequestsPerPeriod = throttleAuthenticatedGitHttpRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedGitLfsEnabled(final String throttleAuthenticatedGitLfsEnabled) {
        this.throttleAuthenticatedGitLfsEnabled = throttleAuthenticatedGitLfsEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedGitLfsPeriodInSeconds(final String throttleAuthenticatedGitLfsPeriodInSeconds) {
        this.throttleAuthenticatedGitLfsPeriodInSeconds = throttleAuthenticatedGitLfsPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedGitLfsRequestsPerPeriod(final String throttleAuthenticatedGitLfsRequestsPerPeriod) {
        this.throttleAuthenticatedGitLfsRequestsPerPeriod = throttleAuthenticatedGitLfsRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedMcpEnabled(final String throttleAuthenticatedMcpEnabled) {
        this.throttleAuthenticatedMcpEnabled = throttleAuthenticatedMcpEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedMcpPeriodInSeconds(final String throttleAuthenticatedMcpPeriodInSeconds) {
        this.throttleAuthenticatedMcpPeriodInSeconds = throttleAuthenticatedMcpPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedMcpRequestsPerPeriod(final String throttleAuthenticatedMcpRequestsPerPeriod) {
        this.throttleAuthenticatedMcpRequestsPerPeriod = throttleAuthenticatedMcpRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedDependencyProxyEnabled(final String throttleAuthenticatedDependencyProxyEnabled) {
        this.throttleAuthenticatedDependencyProxyEnabled = throttleAuthenticatedDependencyProxyEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedDependencyProxyPeriodInSeconds(final String throttleAuthenticatedDependencyProxyPeriodInSeconds) {
        this.throttleAuthenticatedDependencyProxyPeriodInSeconds = throttleAuthenticatedDependencyProxyPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedDependencyProxyRequestsPerPeriod(final String throttleAuthenticatedDependencyProxyRequestsPerPeriod) {
        this.throttleAuthenticatedDependencyProxyRequestsPerPeriod = throttleAuthenticatedDependencyProxyRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedPackagesApiEnabled(final String throttleAuthenticatedPackagesApiEnabled) {
        this.throttleAuthenticatedPackagesApiEnabled = throttleAuthenticatedPackagesApiEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedPackagesApiPeriodInSeconds(final String throttleAuthenticatedPackagesApiPeriodInSeconds) {
        this.throttleAuthenticatedPackagesApiPeriodInSeconds = throttleAuthenticatedPackagesApiPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedPackagesApiRequestsPerPeriod(final String throttleAuthenticatedPackagesApiRequestsPerPeriod) {
        this.throttleAuthenticatedPackagesApiRequestsPerPeriod = throttleAuthenticatedPackagesApiRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedWebEnabled(final String throttleAuthenticatedWebEnabled) {
        this.throttleAuthenticatedWebEnabled = throttleAuthenticatedWebEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedWebPeriodInSeconds(final String throttleAuthenticatedWebPeriodInSeconds) {
        this.throttleAuthenticatedWebPeriodInSeconds = throttleAuthenticatedWebPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleAuthenticatedWebRequestsPerPeriod(final String throttleAuthenticatedWebRequestsPerPeriod) {
        this.throttleAuthenticatedWebRequestsPerPeriod = throttleAuthenticatedWebRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleProtectedPathsEnabled(final String throttleProtectedPathsEnabled) {
        this.throttleProtectedPathsEnabled = throttleProtectedPathsEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleProtectedPathsPeriodInSeconds(final String throttleProtectedPathsPeriodInSeconds) {
        this.throttleProtectedPathsPeriodInSeconds = throttleProtectedPathsPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleProtectedPathsRequestsPerPeriod(final String throttleProtectedPathsRequestsPerPeriod) {
        this.throttleProtectedPathsRequestsPerPeriod = throttleProtectedPathsRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedApiEnabled(final String throttleUnauthenticatedApiEnabled) {
        this.throttleUnauthenticatedApiEnabled = throttleUnauthenticatedApiEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedApiPeriodInSeconds(final String throttleUnauthenticatedApiPeriodInSeconds) {
        this.throttleUnauthenticatedApiPeriodInSeconds = throttleUnauthenticatedApiPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedApiRequestsPerPeriod(final String throttleUnauthenticatedApiRequestsPerPeriod) {
        this.throttleUnauthenticatedApiRequestsPerPeriod = throttleUnauthenticatedApiRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedDeprecatedApiEnabled(final String throttleUnauthenticatedDeprecatedApiEnabled) {
        this.throttleUnauthenticatedDeprecatedApiEnabled = throttleUnauthenticatedDeprecatedApiEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedDeprecatedApiPeriodInSeconds(final String throttleUnauthenticatedDeprecatedApiPeriodInSeconds) {
        this.throttleUnauthenticatedDeprecatedApiPeriodInSeconds = throttleUnauthenticatedDeprecatedApiPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedDeprecatedApiRequestsPerPeriod(final String throttleUnauthenticatedDeprecatedApiRequestsPerPeriod) {
        this.throttleUnauthenticatedDeprecatedApiRequestsPerPeriod = throttleUnauthenticatedDeprecatedApiRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedFilesApiEnabled(final String throttleUnauthenticatedFilesApiEnabled) {
        this.throttleUnauthenticatedFilesApiEnabled = throttleUnauthenticatedFilesApiEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedFilesApiPeriodInSeconds(final String throttleUnauthenticatedFilesApiPeriodInSeconds) {
        this.throttleUnauthenticatedFilesApiPeriodInSeconds = throttleUnauthenticatedFilesApiPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedFilesApiRequestsPerPeriod(final String throttleUnauthenticatedFilesApiRequestsPerPeriod) {
        this.throttleUnauthenticatedFilesApiRequestsPerPeriod = throttleUnauthenticatedFilesApiRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedEnabled(final String throttleUnauthenticatedEnabled) {
        this.throttleUnauthenticatedEnabled = throttleUnauthenticatedEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedGitHttpEnabled(final String throttleUnauthenticatedGitHttpEnabled) {
        this.throttleUnauthenticatedGitHttpEnabled = throttleUnauthenticatedGitHttpEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedGitHttpPeriodInSeconds(final String throttleUnauthenticatedGitHttpPeriodInSeconds) {
        this.throttleUnauthenticatedGitHttpPeriodInSeconds = throttleUnauthenticatedGitHttpPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedGitHttpRequestsPerPeriod(final String throttleUnauthenticatedGitHttpRequestsPerPeriod) {
        this.throttleUnauthenticatedGitHttpRequestsPerPeriod = throttleUnauthenticatedGitHttpRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedPackagesApiEnabled(final String throttleUnauthenticatedPackagesApiEnabled) {
        this.throttleUnauthenticatedPackagesApiEnabled = throttleUnauthenticatedPackagesApiEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedPackagesApiPeriodInSeconds(final String throttleUnauthenticatedPackagesApiPeriodInSeconds) {
        this.throttleUnauthenticatedPackagesApiPeriodInSeconds = throttleUnauthenticatedPackagesApiPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedPackagesApiRequestsPerPeriod(final String throttleUnauthenticatedPackagesApiRequestsPerPeriod) {
        this.throttleUnauthenticatedPackagesApiRequestsPerPeriod = throttleUnauthenticatedPackagesApiRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedPeriodInSeconds(final String throttleUnauthenticatedPeriodInSeconds) {
        this.throttleUnauthenticatedPeriodInSeconds = throttleUnauthenticatedPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedRequestsPerPeriod(final String throttleUnauthenticatedRequestsPerPeriod) {
        this.throttleUnauthenticatedRequestsPerPeriod = throttleUnauthenticatedRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedWebEnabled(final String throttleUnauthenticatedWebEnabled) {
        this.throttleUnauthenticatedWebEnabled = throttleUnauthenticatedWebEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedWebPeriodInSeconds(final String throttleUnauthenticatedWebPeriodInSeconds) {
        this.throttleUnauthenticatedWebPeriodInSeconds = throttleUnauthenticatedWebPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleUnauthenticatedWebRequestsPerPeriod(final String throttleUnauthenticatedWebRequestsPerPeriod) {
        this.throttleUnauthenticatedWebRequestsPerPeriod = throttleUnauthenticatedWebRequestsPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleIncidentManagementNotificationEnabled(final String throttleIncidentManagementNotificationEnabled) {
        this.throttleIncidentManagementNotificationEnabled = throttleIncidentManagementNotificationEnabled;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleIncidentManagementNotificationPerPeriod(final String throttleIncidentManagementNotificationPerPeriod) {
        this.throttleIncidentManagementNotificationPerPeriod = throttleIncidentManagementNotificationPerPeriod;
        return this;
    }

    public GitLabSettingsUpdateThrottleBuilder throttleIncidentManagementNotificationPeriodInSeconds(final String throttleIncidentManagementNotificationPeriodInSeconds) {
        this.throttleIncidentManagementNotificationPeriodInSeconds = throttleIncidentManagementNotificationPeriodInSeconds;
        return this;
    }

    public GitLabSettingsUpdateThrottle build() {
        return new GitLabSettingsUpdateThrottle(throttleAuthenticatedApiEnabled, throttleAuthenticatedApiPeriodInSeconds, throttleAuthenticatedApiRequestsPerPeriod, throttleAuthenticatedDeprecatedApiEnabled, throttleAuthenticatedDeprecatedApiPeriodInSeconds, throttleAuthenticatedDeprecatedApiRequestsPerPeriod, throttleAuthenticatedFilesApiEnabled, throttleAuthenticatedFilesApiPeriodInSeconds, throttleAuthenticatedFilesApiRequestsPerPeriod, throttleAuthenticatedGitHttpEnabled, throttleAuthenticatedGitHttpPeriodInSeconds, throttleAuthenticatedGitHttpRequestsPerPeriod, throttleAuthenticatedGitLfsEnabled, throttleAuthenticatedGitLfsPeriodInSeconds, throttleAuthenticatedGitLfsRequestsPerPeriod, throttleAuthenticatedMcpEnabled, throttleAuthenticatedMcpPeriodInSeconds, throttleAuthenticatedMcpRequestsPerPeriod, throttleAuthenticatedDependencyProxyEnabled, throttleAuthenticatedDependencyProxyPeriodInSeconds, throttleAuthenticatedDependencyProxyRequestsPerPeriod, throttleAuthenticatedPackagesApiEnabled, throttleAuthenticatedPackagesApiPeriodInSeconds, throttleAuthenticatedPackagesApiRequestsPerPeriod, throttleAuthenticatedWebEnabled, throttleAuthenticatedWebPeriodInSeconds, throttleAuthenticatedWebRequestsPerPeriod, throttleProtectedPathsEnabled, throttleProtectedPathsPeriodInSeconds, throttleProtectedPathsRequestsPerPeriod, throttleUnauthenticatedApiEnabled, throttleUnauthenticatedApiPeriodInSeconds, throttleUnauthenticatedApiRequestsPerPeriod, throttleUnauthenticatedDeprecatedApiEnabled, throttleUnauthenticatedDeprecatedApiPeriodInSeconds, throttleUnauthenticatedDeprecatedApiRequestsPerPeriod, throttleUnauthenticatedFilesApiEnabled, throttleUnauthenticatedFilesApiPeriodInSeconds, throttleUnauthenticatedFilesApiRequestsPerPeriod, throttleUnauthenticatedEnabled, throttleUnauthenticatedGitHttpEnabled, throttleUnauthenticatedGitHttpPeriodInSeconds, throttleUnauthenticatedGitHttpRequestsPerPeriod, throttleUnauthenticatedPackagesApiEnabled, throttleUnauthenticatedPackagesApiPeriodInSeconds, throttleUnauthenticatedPackagesApiRequestsPerPeriod, throttleUnauthenticatedPeriodInSeconds, throttleUnauthenticatedRequestsPerPeriod, throttleUnauthenticatedWebEnabled, throttleUnauthenticatedWebPeriodInSeconds, throttleUnauthenticatedWebRequestsPerPeriod, throttleIncidentManagementNotificationEnabled, throttleIncidentManagementNotificationPerPeriod, throttleIncidentManagementNotificationPeriodInSeconds);
    }
}
