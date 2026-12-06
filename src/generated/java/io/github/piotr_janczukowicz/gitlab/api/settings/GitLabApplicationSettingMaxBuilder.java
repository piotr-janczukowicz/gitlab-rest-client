package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApplicationSettingMaxBuilder {

    private String maxArtifactsContentIncludeSize;
    private String maxArtifactsSize;
    private String maxAttachmentSize;
    private String maxDecompressedArchiveSize;
    private String maxExportSize;
    private String maxGithubResponseSizeLimit;
    private String maxGithubResponseJsonValueCount;
    private String maxHttpDecompressedSize;
    private String maxHttpResponseSizeLimit;
    private String maxHttpResponseJsonDepth;
    private String maxHttpResponseJsonStructuralChars;
    private String maxHttpResponseXmlStructuralChars;
    private String maxHttpResponseCsvStructuralChars;
    private String maxImportSize;
    private String maxImportRemoteFileSize;
    private String maxLoginAttempts;
    private String maxPagesSize;
    private String maxPagesCustomDomainsPerProject;
    private String maxTerraformStateSizeBytes;
    private String maxYamlSizeBytes;
    private String maxYamlDepth;
    private String maxRefsPerPush;
    private String maxImportRecordSize;
    private String maxPersonalAccessTokenLifetime;
    private String maxSshKeyLifetime;
    private String maxNumberOfRepositoryDownloads;
    private String maxNumberOfRepositoryDownloadsWithinTimePeriod;

    private GitLabApplicationSettingMaxBuilder() {}

    public static GitLabApplicationSettingMaxBuilder builder() {
        return new GitLabApplicationSettingMaxBuilder();
    }

    public static GitLabApplicationSettingMaxBuilder builder(final GitLabApplicationSettingMax from) {
        return new GitLabApplicationSettingMaxBuilder()
                .maxArtifactsContentIncludeSize(from.maxArtifactsContentIncludeSize())
                .maxArtifactsSize(from.maxArtifactsSize())
                .maxAttachmentSize(from.maxAttachmentSize())
                .maxDecompressedArchiveSize(from.maxDecompressedArchiveSize())
                .maxExportSize(from.maxExportSize())
                .maxGithubResponseSizeLimit(from.maxGithubResponseSizeLimit())
                .maxGithubResponseJsonValueCount(from.maxGithubResponseJsonValueCount())
                .maxHttpDecompressedSize(from.maxHttpDecompressedSize())
                .maxHttpResponseSizeLimit(from.maxHttpResponseSizeLimit())
                .maxHttpResponseJsonDepth(from.maxHttpResponseJsonDepth())
                .maxHttpResponseJsonStructuralChars(from.maxHttpResponseJsonStructuralChars())
                .maxHttpResponseXmlStructuralChars(from.maxHttpResponseXmlStructuralChars())
                .maxHttpResponseCsvStructuralChars(from.maxHttpResponseCsvStructuralChars())
                .maxImportSize(from.maxImportSize())
                .maxImportRemoteFileSize(from.maxImportRemoteFileSize())
                .maxLoginAttempts(from.maxLoginAttempts())
                .maxPagesSize(from.maxPagesSize())
                .maxPagesCustomDomainsPerProject(from.maxPagesCustomDomainsPerProject())
                .maxTerraformStateSizeBytes(from.maxTerraformStateSizeBytes())
                .maxYamlSizeBytes(from.maxYamlSizeBytes())
                .maxYamlDepth(from.maxYamlDepth())
                .maxRefsPerPush(from.maxRefsPerPush())
                .maxImportRecordSize(from.maxImportRecordSize())
                .maxPersonalAccessTokenLifetime(from.maxPersonalAccessTokenLifetime())
                .maxSshKeyLifetime(from.maxSshKeyLifetime())
                .maxNumberOfRepositoryDownloads(from.maxNumberOfRepositoryDownloads())
                .maxNumberOfRepositoryDownloadsWithinTimePeriod(from.maxNumberOfRepositoryDownloadsWithinTimePeriod());
    }

    public GitLabApplicationSettingMaxBuilder maxArtifactsContentIncludeSize(final String maxArtifactsContentIncludeSize) {
        this.maxArtifactsContentIncludeSize = maxArtifactsContentIncludeSize;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxArtifactsSize(final String maxArtifactsSize) {
        this.maxArtifactsSize = maxArtifactsSize;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxAttachmentSize(final String maxAttachmentSize) {
        this.maxAttachmentSize = maxAttachmentSize;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxDecompressedArchiveSize(final String maxDecompressedArchiveSize) {
        this.maxDecompressedArchiveSize = maxDecompressedArchiveSize;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxExportSize(final String maxExportSize) {
        this.maxExportSize = maxExportSize;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxGithubResponseSizeLimit(final String maxGithubResponseSizeLimit) {
        this.maxGithubResponseSizeLimit = maxGithubResponseSizeLimit;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxGithubResponseJsonValueCount(final String maxGithubResponseJsonValueCount) {
        this.maxGithubResponseJsonValueCount = maxGithubResponseJsonValueCount;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxHttpDecompressedSize(final String maxHttpDecompressedSize) {
        this.maxHttpDecompressedSize = maxHttpDecompressedSize;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxHttpResponseSizeLimit(final String maxHttpResponseSizeLimit) {
        this.maxHttpResponseSizeLimit = maxHttpResponseSizeLimit;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxHttpResponseJsonDepth(final String maxHttpResponseJsonDepth) {
        this.maxHttpResponseJsonDepth = maxHttpResponseJsonDepth;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxHttpResponseJsonStructuralChars(final String maxHttpResponseJsonStructuralChars) {
        this.maxHttpResponseJsonStructuralChars = maxHttpResponseJsonStructuralChars;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxHttpResponseXmlStructuralChars(final String maxHttpResponseXmlStructuralChars) {
        this.maxHttpResponseXmlStructuralChars = maxHttpResponseXmlStructuralChars;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxHttpResponseCsvStructuralChars(final String maxHttpResponseCsvStructuralChars) {
        this.maxHttpResponseCsvStructuralChars = maxHttpResponseCsvStructuralChars;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxImportSize(final String maxImportSize) {
        this.maxImportSize = maxImportSize;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxImportRemoteFileSize(final String maxImportRemoteFileSize) {
        this.maxImportRemoteFileSize = maxImportRemoteFileSize;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxLoginAttempts(final String maxLoginAttempts) {
        this.maxLoginAttempts = maxLoginAttempts;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxPagesSize(final String maxPagesSize) {
        this.maxPagesSize = maxPagesSize;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxPagesCustomDomainsPerProject(final String maxPagesCustomDomainsPerProject) {
        this.maxPagesCustomDomainsPerProject = maxPagesCustomDomainsPerProject;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxTerraformStateSizeBytes(final String maxTerraformStateSizeBytes) {
        this.maxTerraformStateSizeBytes = maxTerraformStateSizeBytes;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxYamlSizeBytes(final String maxYamlSizeBytes) {
        this.maxYamlSizeBytes = maxYamlSizeBytes;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxYamlDepth(final String maxYamlDepth) {
        this.maxYamlDepth = maxYamlDepth;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxRefsPerPush(final String maxRefsPerPush) {
        this.maxRefsPerPush = maxRefsPerPush;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxImportRecordSize(final String maxImportRecordSize) {
        this.maxImportRecordSize = maxImportRecordSize;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxPersonalAccessTokenLifetime(final String maxPersonalAccessTokenLifetime) {
        this.maxPersonalAccessTokenLifetime = maxPersonalAccessTokenLifetime;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxSshKeyLifetime(final String maxSshKeyLifetime) {
        this.maxSshKeyLifetime = maxSshKeyLifetime;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxNumberOfRepositoryDownloads(final String maxNumberOfRepositoryDownloads) {
        this.maxNumberOfRepositoryDownloads = maxNumberOfRepositoryDownloads;
        return this;
    }

    public GitLabApplicationSettingMaxBuilder maxNumberOfRepositoryDownloadsWithinTimePeriod(final String maxNumberOfRepositoryDownloadsWithinTimePeriod) {
        this.maxNumberOfRepositoryDownloadsWithinTimePeriod = maxNumberOfRepositoryDownloadsWithinTimePeriod;
        return this;
    }

    public GitLabApplicationSettingMax build() {
        return new GitLabApplicationSettingMax(maxArtifactsContentIncludeSize, maxArtifactsSize, maxAttachmentSize, maxDecompressedArchiveSize, maxExportSize, maxGithubResponseSizeLimit, maxGithubResponseJsonValueCount, maxHttpDecompressedSize, maxHttpResponseSizeLimit, maxHttpResponseJsonDepth, maxHttpResponseJsonStructuralChars, maxHttpResponseXmlStructuralChars, maxHttpResponseCsvStructuralChars, maxImportSize, maxImportRemoteFileSize, maxLoginAttempts, maxPagesSize, maxPagesCustomDomainsPerProject, maxTerraformStateSizeBytes, maxYamlSizeBytes, maxYamlDepth, maxRefsPerPush, maxImportRecordSize, maxPersonalAccessTokenLifetime, maxSshKeyLifetime, maxNumberOfRepositoryDownloads, maxNumberOfRepositoryDownloadsWithinTimePeriod);
    }
}
