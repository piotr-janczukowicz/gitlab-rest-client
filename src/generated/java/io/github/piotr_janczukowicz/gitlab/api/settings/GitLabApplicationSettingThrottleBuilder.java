package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApplicationSettingThrottleBuilder {

    private String throttleAuthenticatedApiEnabled;
    private String throttleAuthenticatedApiPeriodInSeconds;
    private String throttleAuthenticatedApiRequestsPerPeriod;
    private String throttleAuthenticatedGitHttpEnabled;
    private String throttleAuthenticatedGitHttpPeriodInSeconds;
    private String throttleAuthenticatedGitHttpRequestsPerPeriod;
    private String throttleAuthenticatedDependencyProxyEnabled;
    private String throttleAuthenticatedDependencyProxyPeriodInSeconds;
    private String throttleAuthenticatedDependencyProxyRequestsPerPeriod;
    private String throttleAuthenticatedGitLfsEnabled;
    private String throttleAuthenticatedGitLfsPeriodInSeconds;
    private String throttleAuthenticatedGitLfsRequestsPerPeriod;
    private String throttleAuthenticatedWebEnabled;
    private String throttleAuthenticatedWebPeriodInSeconds;
    private String throttleAuthenticatedWebRequestsPerPeriod;
    private String throttleAuthenticatedMcpEnabled;
    private String throttleAuthenticatedMcpPeriodInSeconds;
    private String throttleAuthenticatedMcpRequestsPerPeriod;
    private String throttleAuthenticatedPackagesApiEnabled;
    private String throttleAuthenticatedPackagesApiPeriodInSeconds;
    private String throttleAuthenticatedPackagesApiRequestsPerPeriod;
    private String throttleAuthenticatedFilesApiEnabled;
    private String throttleAuthenticatedFilesApiPeriodInSeconds;
    private String throttleAuthenticatedFilesApiRequestsPerPeriod;
    private String throttleAuthenticatedDeprecatedApiEnabled;
    private String throttleAuthenticatedDeprecatedApiPeriodInSeconds;
    private String throttleAuthenticatedDeprecatedApiRequestsPerPeriod;
    private String throttleUnauthenticatedApiEnabled;
    private String throttleUnauthenticatedApiPeriodInSeconds;
    private String throttleUnauthenticatedApiRequestsPerPeriod;
    private String throttleUnauthenticatedEnabled;
    private String throttleUnauthenticatedPeriodInSeconds;
    private String throttleUnauthenticatedRequestsPerPeriod;
    private String throttleUnauthenticatedPackagesApiEnabled;
    private String throttleUnauthenticatedPackagesApiPeriodInSeconds;
    private String throttleUnauthenticatedPackagesApiRequestsPerPeriod;
    private String throttleUnauthenticatedFilesApiEnabled;
    private String throttleUnauthenticatedFilesApiPeriodInSeconds;
    private String throttleUnauthenticatedFilesApiRequestsPerPeriod;
    private String throttleUnauthenticatedGitHttpEnabled;
    private String throttleUnauthenticatedGitHttpPeriodInSeconds;
    private String throttleUnauthenticatedGitHttpRequestsPerPeriod;
    private String throttleUnauthenticatedDeprecatedApiEnabled;
    private String throttleUnauthenticatedDeprecatedApiPeriodInSeconds;
    private String throttleUnauthenticatedDeprecatedApiRequestsPerPeriod;
    private String throttleProtectedPathsEnabled;
    private String throttleProtectedPathsPeriodInSeconds;
    private String throttleProtectedPathsRequestsPerPeriod;
    private String throttleIncidentManagementNotificationEnabled;
    private String throttleIncidentManagementNotificationPerPeriod;
    private String throttleIncidentManagementNotificationPeriodInSeconds;
    private String throttleUnauthenticatedWebEnabled;
    private String throttleUnauthenticatedWebPeriodInSeconds;
    private String throttleUnauthenticatedWebRequestsPerPeriod;

    private GitLabApplicationSettingThrottleBuilder() {}

    public static GitLabApplicationSettingThrottleBuilder builder() {
        return new GitLabApplicationSettingThrottleBuilder();
    }

    public static GitLabApplicationSettingThrottleBuilder builder(final GitLabApplicationSettingThrottle from) {
        return new GitLabApplicationSettingThrottleBuilder()
                .throttleAuthenticatedApiEnabled(from.throttleAuthenticatedApiEnabled())
                .throttleAuthenticatedApiPeriodInSeconds(from.throttleAuthenticatedApiPeriodInSeconds())
                .throttleAuthenticatedApiRequestsPerPeriod(from.throttleAuthenticatedApiRequestsPerPeriod())
                .throttleAuthenticatedGitHttpEnabled(from.throttleAuthenticatedGitHttpEnabled())
                .throttleAuthenticatedGitHttpPeriodInSeconds(from.throttleAuthenticatedGitHttpPeriodInSeconds())
                .throttleAuthenticatedGitHttpRequestsPerPeriod(from.throttleAuthenticatedGitHttpRequestsPerPeriod())
                .throttleAuthenticatedDependencyProxyEnabled(from.throttleAuthenticatedDependencyProxyEnabled())
                .throttleAuthenticatedDependencyProxyPeriodInSeconds(from.throttleAuthenticatedDependencyProxyPeriodInSeconds())
                .throttleAuthenticatedDependencyProxyRequestsPerPeriod(from.throttleAuthenticatedDependencyProxyRequestsPerPeriod())
                .throttleAuthenticatedGitLfsEnabled(from.throttleAuthenticatedGitLfsEnabled())
                .throttleAuthenticatedGitLfsPeriodInSeconds(from.throttleAuthenticatedGitLfsPeriodInSeconds())
                .throttleAuthenticatedGitLfsRequestsPerPeriod(from.throttleAuthenticatedGitLfsRequestsPerPeriod())
                .throttleAuthenticatedWebEnabled(from.throttleAuthenticatedWebEnabled())
                .throttleAuthenticatedWebPeriodInSeconds(from.throttleAuthenticatedWebPeriodInSeconds())
                .throttleAuthenticatedWebRequestsPerPeriod(from.throttleAuthenticatedWebRequestsPerPeriod())
                .throttleAuthenticatedMcpEnabled(from.throttleAuthenticatedMcpEnabled())
                .throttleAuthenticatedMcpPeriodInSeconds(from.throttleAuthenticatedMcpPeriodInSeconds())
                .throttleAuthenticatedMcpRequestsPerPeriod(from.throttleAuthenticatedMcpRequestsPerPeriod())
                .throttleAuthenticatedPackagesApiEnabled(from.throttleAuthenticatedPackagesApiEnabled())
                .throttleAuthenticatedPackagesApiPeriodInSeconds(from.throttleAuthenticatedPackagesApiPeriodInSeconds())
                .throttleAuthenticatedPackagesApiRequestsPerPeriod(from.throttleAuthenticatedPackagesApiRequestsPerPeriod())
                .throttleAuthenticatedFilesApiEnabled(from.throttleAuthenticatedFilesApiEnabled())
                .throttleAuthenticatedFilesApiPeriodInSeconds(from.throttleAuthenticatedFilesApiPeriodInSeconds())
                .throttleAuthenticatedFilesApiRequestsPerPeriod(from.throttleAuthenticatedFilesApiRequestsPerPeriod())
                .throttleAuthenticatedDeprecatedApiEnabled(from.throttleAuthenticatedDeprecatedApiEnabled())
                .throttleAuthenticatedDeprecatedApiPeriodInSeconds(from.throttleAuthenticatedDeprecatedApiPeriodInSeconds())
                .throttleAuthenticatedDeprecatedApiRequestsPerPeriod(from.throttleAuthenticatedDeprecatedApiRequestsPerPeriod())
                .throttleUnauthenticatedApiEnabled(from.throttleUnauthenticatedApiEnabled())
                .throttleUnauthenticatedApiPeriodInSeconds(from.throttleUnauthenticatedApiPeriodInSeconds())
                .throttleUnauthenticatedApiRequestsPerPeriod(from.throttleUnauthenticatedApiRequestsPerPeriod())
                .throttleUnauthenticatedEnabled(from.throttleUnauthenticatedEnabled())
                .throttleUnauthenticatedPeriodInSeconds(from.throttleUnauthenticatedPeriodInSeconds())
                .throttleUnauthenticatedRequestsPerPeriod(from.throttleUnauthenticatedRequestsPerPeriod())
                .throttleUnauthenticatedPackagesApiEnabled(from.throttleUnauthenticatedPackagesApiEnabled())
                .throttleUnauthenticatedPackagesApiPeriodInSeconds(from.throttleUnauthenticatedPackagesApiPeriodInSeconds())
                .throttleUnauthenticatedPackagesApiRequestsPerPeriod(from.throttleUnauthenticatedPackagesApiRequestsPerPeriod())
                .throttleUnauthenticatedFilesApiEnabled(from.throttleUnauthenticatedFilesApiEnabled())
                .throttleUnauthenticatedFilesApiPeriodInSeconds(from.throttleUnauthenticatedFilesApiPeriodInSeconds())
                .throttleUnauthenticatedFilesApiRequestsPerPeriod(from.throttleUnauthenticatedFilesApiRequestsPerPeriod())
                .throttleUnauthenticatedGitHttpEnabled(from.throttleUnauthenticatedGitHttpEnabled())
                .throttleUnauthenticatedGitHttpPeriodInSeconds(from.throttleUnauthenticatedGitHttpPeriodInSeconds())
                .throttleUnauthenticatedGitHttpRequestsPerPeriod(from.throttleUnauthenticatedGitHttpRequestsPerPeriod())
                .throttleUnauthenticatedDeprecatedApiEnabled(from.throttleUnauthenticatedDeprecatedApiEnabled())
                .throttleUnauthenticatedDeprecatedApiPeriodInSeconds(from.throttleUnauthenticatedDeprecatedApiPeriodInSeconds())
                .throttleUnauthenticatedDeprecatedApiRequestsPerPeriod(from.throttleUnauthenticatedDeprecatedApiRequestsPerPeriod())
                .throttleProtectedPathsEnabled(from.throttleProtectedPathsEnabled())
                .throttleProtectedPathsPeriodInSeconds(from.throttleProtectedPathsPeriodInSeconds())
                .throttleProtectedPathsRequestsPerPeriod(from.throttleProtectedPathsRequestsPerPeriod())
                .throttleIncidentManagementNotificationEnabled(from.throttleIncidentManagementNotificationEnabled())
                .throttleIncidentManagementNotificationPerPeriod(from.throttleIncidentManagementNotificationPerPeriod())
                .throttleIncidentManagementNotificationPeriodInSeconds(from.throttleIncidentManagementNotificationPeriodInSeconds())
                .throttleUnauthenticatedWebEnabled(from.throttleUnauthenticatedWebEnabled())
                .throttleUnauthenticatedWebPeriodInSeconds(from.throttleUnauthenticatedWebPeriodInSeconds())
                .throttleUnauthenticatedWebRequestsPerPeriod(from.throttleUnauthenticatedWebRequestsPerPeriod());
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedApiEnabled(final String throttleAuthenticatedApiEnabled) {
        this.throttleAuthenticatedApiEnabled = throttleAuthenticatedApiEnabled;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedApiPeriodInSeconds(final String throttleAuthenticatedApiPeriodInSeconds) {
        this.throttleAuthenticatedApiPeriodInSeconds = throttleAuthenticatedApiPeriodInSeconds;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedApiRequestsPerPeriod(final String throttleAuthenticatedApiRequestsPerPeriod) {
        this.throttleAuthenticatedApiRequestsPerPeriod = throttleAuthenticatedApiRequestsPerPeriod;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedGitHttpEnabled(final String throttleAuthenticatedGitHttpEnabled) {
        this.throttleAuthenticatedGitHttpEnabled = throttleAuthenticatedGitHttpEnabled;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedGitHttpPeriodInSeconds(final String throttleAuthenticatedGitHttpPeriodInSeconds) {
        this.throttleAuthenticatedGitHttpPeriodInSeconds = throttleAuthenticatedGitHttpPeriodInSeconds;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedGitHttpRequestsPerPeriod(final String throttleAuthenticatedGitHttpRequestsPerPeriod) {
        this.throttleAuthenticatedGitHttpRequestsPerPeriod = throttleAuthenticatedGitHttpRequestsPerPeriod;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedDependencyProxyEnabled(final String throttleAuthenticatedDependencyProxyEnabled) {
        this.throttleAuthenticatedDependencyProxyEnabled = throttleAuthenticatedDependencyProxyEnabled;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedDependencyProxyPeriodInSeconds(final String throttleAuthenticatedDependencyProxyPeriodInSeconds) {
        this.throttleAuthenticatedDependencyProxyPeriodInSeconds = throttleAuthenticatedDependencyProxyPeriodInSeconds;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedDependencyProxyRequestsPerPeriod(final String throttleAuthenticatedDependencyProxyRequestsPerPeriod) {
        this.throttleAuthenticatedDependencyProxyRequestsPerPeriod = throttleAuthenticatedDependencyProxyRequestsPerPeriod;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedGitLfsEnabled(final String throttleAuthenticatedGitLfsEnabled) {
        this.throttleAuthenticatedGitLfsEnabled = throttleAuthenticatedGitLfsEnabled;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedGitLfsPeriodInSeconds(final String throttleAuthenticatedGitLfsPeriodInSeconds) {
        this.throttleAuthenticatedGitLfsPeriodInSeconds = throttleAuthenticatedGitLfsPeriodInSeconds;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedGitLfsRequestsPerPeriod(final String throttleAuthenticatedGitLfsRequestsPerPeriod) {
        this.throttleAuthenticatedGitLfsRequestsPerPeriod = throttleAuthenticatedGitLfsRequestsPerPeriod;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedWebEnabled(final String throttleAuthenticatedWebEnabled) {
        this.throttleAuthenticatedWebEnabled = throttleAuthenticatedWebEnabled;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedWebPeriodInSeconds(final String throttleAuthenticatedWebPeriodInSeconds) {
        this.throttleAuthenticatedWebPeriodInSeconds = throttleAuthenticatedWebPeriodInSeconds;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedWebRequestsPerPeriod(final String throttleAuthenticatedWebRequestsPerPeriod) {
        this.throttleAuthenticatedWebRequestsPerPeriod = throttleAuthenticatedWebRequestsPerPeriod;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedMcpEnabled(final String throttleAuthenticatedMcpEnabled) {
        this.throttleAuthenticatedMcpEnabled = throttleAuthenticatedMcpEnabled;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedMcpPeriodInSeconds(final String throttleAuthenticatedMcpPeriodInSeconds) {
        this.throttleAuthenticatedMcpPeriodInSeconds = throttleAuthenticatedMcpPeriodInSeconds;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedMcpRequestsPerPeriod(final String throttleAuthenticatedMcpRequestsPerPeriod) {
        this.throttleAuthenticatedMcpRequestsPerPeriod = throttleAuthenticatedMcpRequestsPerPeriod;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedPackagesApiEnabled(final String throttleAuthenticatedPackagesApiEnabled) {
        this.throttleAuthenticatedPackagesApiEnabled = throttleAuthenticatedPackagesApiEnabled;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedPackagesApiPeriodInSeconds(final String throttleAuthenticatedPackagesApiPeriodInSeconds) {
        this.throttleAuthenticatedPackagesApiPeriodInSeconds = throttleAuthenticatedPackagesApiPeriodInSeconds;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedPackagesApiRequestsPerPeriod(final String throttleAuthenticatedPackagesApiRequestsPerPeriod) {
        this.throttleAuthenticatedPackagesApiRequestsPerPeriod = throttleAuthenticatedPackagesApiRequestsPerPeriod;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedFilesApiEnabled(final String throttleAuthenticatedFilesApiEnabled) {
        this.throttleAuthenticatedFilesApiEnabled = throttleAuthenticatedFilesApiEnabled;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedFilesApiPeriodInSeconds(final String throttleAuthenticatedFilesApiPeriodInSeconds) {
        this.throttleAuthenticatedFilesApiPeriodInSeconds = throttleAuthenticatedFilesApiPeriodInSeconds;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedFilesApiRequestsPerPeriod(final String throttleAuthenticatedFilesApiRequestsPerPeriod) {
        this.throttleAuthenticatedFilesApiRequestsPerPeriod = throttleAuthenticatedFilesApiRequestsPerPeriod;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedDeprecatedApiEnabled(final String throttleAuthenticatedDeprecatedApiEnabled) {
        this.throttleAuthenticatedDeprecatedApiEnabled = throttleAuthenticatedDeprecatedApiEnabled;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedDeprecatedApiPeriodInSeconds(final String throttleAuthenticatedDeprecatedApiPeriodInSeconds) {
        this.throttleAuthenticatedDeprecatedApiPeriodInSeconds = throttleAuthenticatedDeprecatedApiPeriodInSeconds;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleAuthenticatedDeprecatedApiRequestsPerPeriod(final String throttleAuthenticatedDeprecatedApiRequestsPerPeriod) {
        this.throttleAuthenticatedDeprecatedApiRequestsPerPeriod = throttleAuthenticatedDeprecatedApiRequestsPerPeriod;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleUnauthenticatedApiEnabled(final String throttleUnauthenticatedApiEnabled) {
        this.throttleUnauthenticatedApiEnabled = throttleUnauthenticatedApiEnabled;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleUnauthenticatedApiPeriodInSeconds(final String throttleUnauthenticatedApiPeriodInSeconds) {
        this.throttleUnauthenticatedApiPeriodInSeconds = throttleUnauthenticatedApiPeriodInSeconds;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleUnauthenticatedApiRequestsPerPeriod(final String throttleUnauthenticatedApiRequestsPerPeriod) {
        this.throttleUnauthenticatedApiRequestsPerPeriod = throttleUnauthenticatedApiRequestsPerPeriod;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleUnauthenticatedEnabled(final String throttleUnauthenticatedEnabled) {
        this.throttleUnauthenticatedEnabled = throttleUnauthenticatedEnabled;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleUnauthenticatedPeriodInSeconds(final String throttleUnauthenticatedPeriodInSeconds) {
        this.throttleUnauthenticatedPeriodInSeconds = throttleUnauthenticatedPeriodInSeconds;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleUnauthenticatedRequestsPerPeriod(final String throttleUnauthenticatedRequestsPerPeriod) {
        this.throttleUnauthenticatedRequestsPerPeriod = throttleUnauthenticatedRequestsPerPeriod;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleUnauthenticatedPackagesApiEnabled(final String throttleUnauthenticatedPackagesApiEnabled) {
        this.throttleUnauthenticatedPackagesApiEnabled = throttleUnauthenticatedPackagesApiEnabled;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleUnauthenticatedPackagesApiPeriodInSeconds(final String throttleUnauthenticatedPackagesApiPeriodInSeconds) {
        this.throttleUnauthenticatedPackagesApiPeriodInSeconds = throttleUnauthenticatedPackagesApiPeriodInSeconds;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleUnauthenticatedPackagesApiRequestsPerPeriod(final String throttleUnauthenticatedPackagesApiRequestsPerPeriod) {
        this.throttleUnauthenticatedPackagesApiRequestsPerPeriod = throttleUnauthenticatedPackagesApiRequestsPerPeriod;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleUnauthenticatedFilesApiEnabled(final String throttleUnauthenticatedFilesApiEnabled) {
        this.throttleUnauthenticatedFilesApiEnabled = throttleUnauthenticatedFilesApiEnabled;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleUnauthenticatedFilesApiPeriodInSeconds(final String throttleUnauthenticatedFilesApiPeriodInSeconds) {
        this.throttleUnauthenticatedFilesApiPeriodInSeconds = throttleUnauthenticatedFilesApiPeriodInSeconds;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleUnauthenticatedFilesApiRequestsPerPeriod(final String throttleUnauthenticatedFilesApiRequestsPerPeriod) {
        this.throttleUnauthenticatedFilesApiRequestsPerPeriod = throttleUnauthenticatedFilesApiRequestsPerPeriod;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleUnauthenticatedGitHttpEnabled(final String throttleUnauthenticatedGitHttpEnabled) {
        this.throttleUnauthenticatedGitHttpEnabled = throttleUnauthenticatedGitHttpEnabled;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleUnauthenticatedGitHttpPeriodInSeconds(final String throttleUnauthenticatedGitHttpPeriodInSeconds) {
        this.throttleUnauthenticatedGitHttpPeriodInSeconds = throttleUnauthenticatedGitHttpPeriodInSeconds;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleUnauthenticatedGitHttpRequestsPerPeriod(final String throttleUnauthenticatedGitHttpRequestsPerPeriod) {
        this.throttleUnauthenticatedGitHttpRequestsPerPeriod = throttleUnauthenticatedGitHttpRequestsPerPeriod;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleUnauthenticatedDeprecatedApiEnabled(final String throttleUnauthenticatedDeprecatedApiEnabled) {
        this.throttleUnauthenticatedDeprecatedApiEnabled = throttleUnauthenticatedDeprecatedApiEnabled;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleUnauthenticatedDeprecatedApiPeriodInSeconds(final String throttleUnauthenticatedDeprecatedApiPeriodInSeconds) {
        this.throttleUnauthenticatedDeprecatedApiPeriodInSeconds = throttleUnauthenticatedDeprecatedApiPeriodInSeconds;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleUnauthenticatedDeprecatedApiRequestsPerPeriod(final String throttleUnauthenticatedDeprecatedApiRequestsPerPeriod) {
        this.throttleUnauthenticatedDeprecatedApiRequestsPerPeriod = throttleUnauthenticatedDeprecatedApiRequestsPerPeriod;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleProtectedPathsEnabled(final String throttleProtectedPathsEnabled) {
        this.throttleProtectedPathsEnabled = throttleProtectedPathsEnabled;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleProtectedPathsPeriodInSeconds(final String throttleProtectedPathsPeriodInSeconds) {
        this.throttleProtectedPathsPeriodInSeconds = throttleProtectedPathsPeriodInSeconds;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleProtectedPathsRequestsPerPeriod(final String throttleProtectedPathsRequestsPerPeriod) {
        this.throttleProtectedPathsRequestsPerPeriod = throttleProtectedPathsRequestsPerPeriod;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleIncidentManagementNotificationEnabled(final String throttleIncidentManagementNotificationEnabled) {
        this.throttleIncidentManagementNotificationEnabled = throttleIncidentManagementNotificationEnabled;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleIncidentManagementNotificationPerPeriod(final String throttleIncidentManagementNotificationPerPeriod) {
        this.throttleIncidentManagementNotificationPerPeriod = throttleIncidentManagementNotificationPerPeriod;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleIncidentManagementNotificationPeriodInSeconds(final String throttleIncidentManagementNotificationPeriodInSeconds) {
        this.throttleIncidentManagementNotificationPeriodInSeconds = throttleIncidentManagementNotificationPeriodInSeconds;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleUnauthenticatedWebEnabled(final String throttleUnauthenticatedWebEnabled) {
        this.throttleUnauthenticatedWebEnabled = throttleUnauthenticatedWebEnabled;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleUnauthenticatedWebPeriodInSeconds(final String throttleUnauthenticatedWebPeriodInSeconds) {
        this.throttleUnauthenticatedWebPeriodInSeconds = throttleUnauthenticatedWebPeriodInSeconds;
        return this;
    }

    public GitLabApplicationSettingThrottleBuilder throttleUnauthenticatedWebRequestsPerPeriod(final String throttleUnauthenticatedWebRequestsPerPeriod) {
        this.throttleUnauthenticatedWebRequestsPerPeriod = throttleUnauthenticatedWebRequestsPerPeriod;
        return this;
    }

    public GitLabApplicationSettingThrottle build() {
        return new GitLabApplicationSettingThrottle(throttleAuthenticatedApiEnabled, throttleAuthenticatedApiPeriodInSeconds, throttleAuthenticatedApiRequestsPerPeriod, throttleAuthenticatedGitHttpEnabled, throttleAuthenticatedGitHttpPeriodInSeconds, throttleAuthenticatedGitHttpRequestsPerPeriod, throttleAuthenticatedDependencyProxyEnabled, throttleAuthenticatedDependencyProxyPeriodInSeconds, throttleAuthenticatedDependencyProxyRequestsPerPeriod, throttleAuthenticatedGitLfsEnabled, throttleAuthenticatedGitLfsPeriodInSeconds, throttleAuthenticatedGitLfsRequestsPerPeriod, throttleAuthenticatedWebEnabled, throttleAuthenticatedWebPeriodInSeconds, throttleAuthenticatedWebRequestsPerPeriod, throttleAuthenticatedMcpEnabled, throttleAuthenticatedMcpPeriodInSeconds, throttleAuthenticatedMcpRequestsPerPeriod, throttleAuthenticatedPackagesApiEnabled, throttleAuthenticatedPackagesApiPeriodInSeconds, throttleAuthenticatedPackagesApiRequestsPerPeriod, throttleAuthenticatedFilesApiEnabled, throttleAuthenticatedFilesApiPeriodInSeconds, throttleAuthenticatedFilesApiRequestsPerPeriod, throttleAuthenticatedDeprecatedApiEnabled, throttleAuthenticatedDeprecatedApiPeriodInSeconds, throttleAuthenticatedDeprecatedApiRequestsPerPeriod, throttleUnauthenticatedApiEnabled, throttleUnauthenticatedApiPeriodInSeconds, throttleUnauthenticatedApiRequestsPerPeriod, throttleUnauthenticatedEnabled, throttleUnauthenticatedPeriodInSeconds, throttleUnauthenticatedRequestsPerPeriod, throttleUnauthenticatedPackagesApiEnabled, throttleUnauthenticatedPackagesApiPeriodInSeconds, throttleUnauthenticatedPackagesApiRequestsPerPeriod, throttleUnauthenticatedFilesApiEnabled, throttleUnauthenticatedFilesApiPeriodInSeconds, throttleUnauthenticatedFilesApiRequestsPerPeriod, throttleUnauthenticatedGitHttpEnabled, throttleUnauthenticatedGitHttpPeriodInSeconds, throttleUnauthenticatedGitHttpRequestsPerPeriod, throttleUnauthenticatedDeprecatedApiEnabled, throttleUnauthenticatedDeprecatedApiPeriodInSeconds, throttleUnauthenticatedDeprecatedApiRequestsPerPeriod, throttleProtectedPathsEnabled, throttleProtectedPathsPeriodInSeconds, throttleProtectedPathsRequestsPerPeriod, throttleIncidentManagementNotificationEnabled, throttleIncidentManagementNotificationPerPeriod, throttleIncidentManagementNotificationPeriodInSeconds, throttleUnauthenticatedWebEnabled, throttleUnauthenticatedWebPeriodInSeconds, throttleUnauthenticatedWebRequestsPerPeriod);
    }
}
