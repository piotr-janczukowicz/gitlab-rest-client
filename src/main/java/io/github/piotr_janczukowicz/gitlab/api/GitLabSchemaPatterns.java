package io.github.piotr_janczukowicz.gitlab.api;

import java.util.regex.Pattern;

/**
 * Shared string patterns of the OpenAPI description, generated: every regex a record guard uses and every regex the
 * project pins. The regex text is copied from the description, with a bare {@code [0-9]} written as {@code \d}, which
 * matches the same characters, and with Java string escaping added.
 */
public final class GitLabSchemaPatterns {

    /** Used by hand-written code only. */
    public static final Pattern COMMIT_SHA_1 = Pattern.compile("^[0-9a-f]{40}$");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code debianpackages.GitLabProjectDebianPackagesAuthorizePayload.component}
     * </ul>
     */
    public static final Pattern DEBIAN_COMPONENT =
            Pattern.compile("^(?:[0-9A-Za-z\\u017F\\u212A][\\x2D.0-9A-Za-z\\u017F\\u212A]*)$");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code debiandistributions.GitLabProjectDebianDistributionsCreatePayload.codename}
     *   <li>{@code debiandistributions.GitLabProjectDebianDistributionsCreatePayload.label}
     *   <li>{@code debiandistributions.GitLabProjectDebianDistributionsCreatePayload.origin}
     *   <li>{@code debiandistributions.GitLabProjectDebianDistributionsCreatePayload.suite}
     *   <li>{@code debiandistributions.GitLabProjectDebianDistributionsDeleteFilter.label}
     *   <li>{@code debiandistributions.GitLabProjectDebianDistributionsDeleteFilter.origin}
     *   <li>{@code debiandistributions.GitLabProjectDebianDistributionsDeleteFilter.suite}
     *   <li>{@code debiandistributions.GitLabProjectDebianDistributionsListFilter.codename}
     *   <li>{@code debiandistributions.GitLabProjectDebianDistributionsListFilter.label}
     *   <li>{@code debiandistributions.GitLabProjectDebianDistributionsListFilter.origin}
     *   <li>{@code debiandistributions.GitLabProjectDebianDistributionsListFilter.suite}
     *   <li>{@code debiandistributions.GitLabProjectDebianDistributionsUpdatePayload.label}
     *   <li>{@code debiandistributions.GitLabProjectDebianDistributionsUpdatePayload.origin}
     *   <li>{@code debiandistributions.GitLabProjectDebianDistributionsUpdatePayload.suite}
     *   <li>{@code debianpackages.GitLabProjectDebianPackagesAuthorizePayload.distribution}
     *   <li>{@code groups.GitLabGroupCreateDebianDistributionPayload.codename}
     *   <li>{@code groups.GitLabGroupCreateDebianDistributionPayload.label}
     *   <li>{@code groups.GitLabGroupCreateDebianDistributionPayload.origin}
     *   <li>{@code groups.GitLabGroupCreateDebianDistributionPayload.suite}
     *   <li>{@code groups.GitLabGroupDeleteDebianDistributionFilter.label}
     *   <li>{@code groups.GitLabGroupDeleteDebianDistributionFilter.origin}
     *   <li>{@code groups.GitLabGroupDeleteDebianDistributionFilter.suite}
     *   <li>{@code groups.GitLabGroupListDebianDistributionsFilter.codename}
     *   <li>{@code groups.GitLabGroupListDebianDistributionsFilter.label}
     *   <li>{@code groups.GitLabGroupListDebianDistributionsFilter.origin}
     *   <li>{@code groups.GitLabGroupListDebianDistributionsFilter.suite}
     *   <li>{@code groups.GitLabGroupUpdateDebianDistributionPayload.label}
     *   <li>{@code groups.GitLabGroupUpdateDebianDistributionPayload.origin}
     *   <li>{@code groups.GitLabGroupUpdateDebianDistributionPayload.suite}
     * </ul>
     */
    public static final Pattern DEBIAN_NAME =
            Pattern.compile("(?:^(?:[0-9A-Za-z\\u017F\\u212A][\\x2D.0-9A-Za-z\\u017F\\u212A]*)$)");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code debiandistributions.GitLabProjectDebianDistributionsCreatePayload.version}
     *   <li>{@code debiandistributions.GitLabProjectDebianDistributionsDeleteFilter.version}
     *   <li>{@code debiandistributions.GitLabProjectDebianDistributionsListFilter.version}
     *   <li>{@code debiandistributions.GitLabProjectDebianDistributionsUpdatePayload.version}
     *   <li>{@code groups.GitLabGroupCreateDebianDistributionPayload.version}
     *   <li>{@code groups.GitLabGroupDeleteDebianDistributionFilter.version}
     *   <li>{@code groups.GitLabGroupListDebianDistributionsFilter.version}
     *   <li>{@code groups.GitLabGroupUpdateDebianDistributionPayload.version}
     * </ul>
     */
    public static final Pattern DEBIAN_VERSION = Pattern.compile(
            "(?:^(?:(?:(\\d{1,9}):)?(\\d[+.0-9A-Za-z~\\u017F\\u212A]*)(-[+.0-9A-Za-z~\\u017F\\u212A]+){0,14}(?<!-))$)");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code gitlabduoagentplatformflows.GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayload.diff_sha}
     * </ul>
     */
    public static final Pattern DIFF_SHA = Pattern.compile("^[0-9a-f]{40}(?:[0-9a-f]{24})?$");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code googlecloudintegration.GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilter.google_cloud_artifact_registry_project_id}
     *   <li>{@code googlecloudintegration.GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilter.google_cloud_project_id}
     * </ul>
     */
    public static final Pattern GOOGLE_CLOUD_PROJECT_ID = Pattern.compile("^[a-z][a-z0-9\\-]{5,28}[a-z0-9]$");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code nugetpackages.GitLabProjectNugetPackagesCallV2FindpackagesbyidFilter.id}
     *   <li>{@code nugetpackages.GitLabProjectNugetPackagesCallV2PackagesFilter.$filter}
     * </ul>
     */
    public static final Pattern NUGET_ID = Pattern.compile("^[\\-+._a-zA-Z0-9]+$");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code groups.GitLabGroupListRunnersFilter.version_prefix}
     *   <li>{@code runners.GitLabInstanceRunnersListAllFilter.version_prefix}
     *   <li>{@code runners.GitLabInstanceRunnersListFilter.version_prefix}
     *   <li>{@code runners.GitLabProjectRunnersListFilter.version_prefix}
     * </ul>
     */
    public static final Pattern RUNNER_VERSION_PREFIX = Pattern.compile("(?<=^|\\n(?!$))[\\d+.]+");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code repositories.GitLabProjectRepositoriesCreateChangelogPayload.version}
     *   <li>{@code repositories.GitLabProjectRepositoriesGetChangelogFilter.version}
     * </ul>
     */
    public static final Pattern SEMVER = Pattern.compile(
            "(?:(?:(0|[1-9]\\d*))\\.(?:(0|[1-9]\\d*))\\.(?:(0|[1-9]\\d*)))(?:(?:-((?:\\d*[a-zA-Z\\-][0-9a-zA-Z\\-]*|[1-9]\\d*|0)(?:\\.(?:\\d*[a-zA-Z\\-][0-9a-zA-Z\\-]*|[1-9]\\d*|0))*))?(?:\\+([0-9a-zA-Z\\-]+(?:\\.[0-9a-zA-Z\\-]+)*))?)");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code projects.GitLabProjectUpdateAiAgentSessionPayload.jsonl_sha256}
     * </ul>
     */
    public static final Pattern SHA256_HEX = Pattern.compile("^\\p{XDigit}{64}$");

    /** Used by hand-written code only. */
    public static final Pattern SNAKE_NAME = Pattern.compile("^[a-z0-9_]+$");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code vulnerabilities.GitLabVulnerabilitiesAiDetectionFlagPayload.origin}
     * </ul>
     */
    public static final Pattern UNICODE_TEXT_255 =
            Pattern.compile("^(?:[\\uD800-\\uDBFF][\\uDC00-\\uDFFF]|[^\\n\\uD800-\\uDFFF]){1,255}$");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code gitlabduoagentplatformflows.GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayload.correlation_id}
     *   <li>{@code projects.GitLabProjectCreateAiAgentAuditEvent.cloud_event_id}
     * </ul>
     */
    public static final Pattern UUID =
            Pattern.compile("(?:^[0-9A-Fa-f]{8}-[0-9A-Fa-f]{4}-[0-9A-Fa-f]{4}-[0-9A-Fa-f]{4}-[0-9A-Fa-f]{12}$)");

    private GitLabSchemaPatterns() {
        throw new UnsupportedOperationException("Utility class");
    }
}
