package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdateMaxBuilder {

    private Long maxArtifactsSize;
    private Long maxAttachmentSize;
    private Long maxExportSize;
    private Integer maxGithubResponseSizeLimit;
    private Integer maxGithubResponseJsonValueCount;
    private Long maxImportSize;
    private Long maxImportRecordSize;
    private Long maxImportRemoteFileSize;
    private Long maxDecompressedArchiveSize;
    private Long maxPagesSize;
    private Integer maxPagesCustomDomainsPerProject;
    private Integer maxRefsPerPush;
    private Long maxTerraformStateSizeBytes;
    private Long maxHttpDecompressedSize;
    private Integer maxHttpResponseCsvStructuralChars;
    private Integer maxHttpResponseJsonDepth;
    private Integer maxHttpResponseJsonStructuralChars;
    private Integer maxHttpResponseSizeLimit;
    private Integer maxHttpResponseXmlStructuralChars;
    private Integer maxLoginAttempts;
    private Integer maxYamlDepth;
    private Long maxYamlSizeBytes;
    private Integer maxNumberOfRepositoryDownloads;
    private Integer maxNumberOfRepositoryDownloadsWithinTimePeriod;
    private Integer maxPersonalAccessTokenLifetime;
    private Integer maxSshKeyLifetime;
    private String maxArtifactsContentIncludeSize;

    private GitLabSettingsUpdateMaxBuilder() {}

    public static GitLabSettingsUpdateMaxBuilder builder() {
        return new GitLabSettingsUpdateMaxBuilder();
    }

    public static GitLabSettingsUpdateMaxBuilder builder(final GitLabSettingsUpdateMax from) {
        return new GitLabSettingsUpdateMaxBuilder()
                .maxArtifactsSize(from.maxArtifactsSize())
                .maxAttachmentSize(from.maxAttachmentSize())
                .maxExportSize(from.maxExportSize())
                .maxGithubResponseSizeLimit(from.maxGithubResponseSizeLimit())
                .maxGithubResponseJsonValueCount(from.maxGithubResponseJsonValueCount())
                .maxImportSize(from.maxImportSize())
                .maxImportRecordSize(from.maxImportRecordSize())
                .maxImportRemoteFileSize(from.maxImportRemoteFileSize())
                .maxDecompressedArchiveSize(from.maxDecompressedArchiveSize())
                .maxPagesSize(from.maxPagesSize())
                .maxPagesCustomDomainsPerProject(from.maxPagesCustomDomainsPerProject())
                .maxRefsPerPush(from.maxRefsPerPush())
                .maxTerraformStateSizeBytes(from.maxTerraformStateSizeBytes())
                .maxHttpDecompressedSize(from.maxHttpDecompressedSize())
                .maxHttpResponseCsvStructuralChars(from.maxHttpResponseCsvStructuralChars())
                .maxHttpResponseJsonDepth(from.maxHttpResponseJsonDepth())
                .maxHttpResponseJsonStructuralChars(from.maxHttpResponseJsonStructuralChars())
                .maxHttpResponseSizeLimit(from.maxHttpResponseSizeLimit())
                .maxHttpResponseXmlStructuralChars(from.maxHttpResponseXmlStructuralChars())
                .maxLoginAttempts(from.maxLoginAttempts())
                .maxYamlDepth(from.maxYamlDepth())
                .maxYamlSizeBytes(from.maxYamlSizeBytes())
                .maxNumberOfRepositoryDownloads(from.maxNumberOfRepositoryDownloads())
                .maxNumberOfRepositoryDownloadsWithinTimePeriod(from.maxNumberOfRepositoryDownloadsWithinTimePeriod())
                .maxPersonalAccessTokenLifetime(from.maxPersonalAccessTokenLifetime())
                .maxSshKeyLifetime(from.maxSshKeyLifetime())
                .maxArtifactsContentIncludeSize(from.maxArtifactsContentIncludeSize());
    }

    public GitLabSettingsUpdateMaxBuilder maxArtifactsSize(final Long maxArtifactsSize) {
        this.maxArtifactsSize = maxArtifactsSize;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxAttachmentSize(final Long maxAttachmentSize) {
        this.maxAttachmentSize = maxAttachmentSize;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxExportSize(final Long maxExportSize) {
        this.maxExportSize = maxExportSize;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxGithubResponseSizeLimit(final Integer maxGithubResponseSizeLimit) {
        this.maxGithubResponseSizeLimit = maxGithubResponseSizeLimit;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxGithubResponseJsonValueCount(final Integer maxGithubResponseJsonValueCount) {
        this.maxGithubResponseJsonValueCount = maxGithubResponseJsonValueCount;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxImportSize(final Long maxImportSize) {
        this.maxImportSize = maxImportSize;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxImportRecordSize(final Long maxImportRecordSize) {
        this.maxImportRecordSize = maxImportRecordSize;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxImportRemoteFileSize(final Long maxImportRemoteFileSize) {
        this.maxImportRemoteFileSize = maxImportRemoteFileSize;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxDecompressedArchiveSize(final Long maxDecompressedArchiveSize) {
        this.maxDecompressedArchiveSize = maxDecompressedArchiveSize;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxPagesSize(final Long maxPagesSize) {
        this.maxPagesSize = maxPagesSize;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxPagesCustomDomainsPerProject(final Integer maxPagesCustomDomainsPerProject) {
        this.maxPagesCustomDomainsPerProject = maxPagesCustomDomainsPerProject;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxRefsPerPush(final Integer maxRefsPerPush) {
        this.maxRefsPerPush = maxRefsPerPush;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxTerraformStateSizeBytes(final Long maxTerraformStateSizeBytes) {
        this.maxTerraformStateSizeBytes = maxTerraformStateSizeBytes;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxHttpDecompressedSize(final Long maxHttpDecompressedSize) {
        this.maxHttpDecompressedSize = maxHttpDecompressedSize;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxHttpResponseCsvStructuralChars(final Integer maxHttpResponseCsvStructuralChars) {
        this.maxHttpResponseCsvStructuralChars = maxHttpResponseCsvStructuralChars;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxHttpResponseJsonDepth(final Integer maxHttpResponseJsonDepth) {
        this.maxHttpResponseJsonDepth = maxHttpResponseJsonDepth;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxHttpResponseJsonStructuralChars(final Integer maxHttpResponseJsonStructuralChars) {
        this.maxHttpResponseJsonStructuralChars = maxHttpResponseJsonStructuralChars;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxHttpResponseSizeLimit(final Integer maxHttpResponseSizeLimit) {
        this.maxHttpResponseSizeLimit = maxHttpResponseSizeLimit;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxHttpResponseXmlStructuralChars(final Integer maxHttpResponseXmlStructuralChars) {
        this.maxHttpResponseXmlStructuralChars = maxHttpResponseXmlStructuralChars;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxLoginAttempts(final Integer maxLoginAttempts) {
        this.maxLoginAttempts = maxLoginAttempts;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxYamlDepth(final Integer maxYamlDepth) {
        this.maxYamlDepth = maxYamlDepth;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxYamlSizeBytes(final Long maxYamlSizeBytes) {
        this.maxYamlSizeBytes = maxYamlSizeBytes;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxNumberOfRepositoryDownloads(final Integer maxNumberOfRepositoryDownloads) {
        this.maxNumberOfRepositoryDownloads = maxNumberOfRepositoryDownloads;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxNumberOfRepositoryDownloadsWithinTimePeriod(final Integer maxNumberOfRepositoryDownloadsWithinTimePeriod) {
        this.maxNumberOfRepositoryDownloadsWithinTimePeriod = maxNumberOfRepositoryDownloadsWithinTimePeriod;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxPersonalAccessTokenLifetime(final Integer maxPersonalAccessTokenLifetime) {
        this.maxPersonalAccessTokenLifetime = maxPersonalAccessTokenLifetime;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxSshKeyLifetime(final Integer maxSshKeyLifetime) {
        this.maxSshKeyLifetime = maxSshKeyLifetime;
        return this;
    }

    public GitLabSettingsUpdateMaxBuilder maxArtifactsContentIncludeSize(final String maxArtifactsContentIncludeSize) {
        this.maxArtifactsContentIncludeSize = maxArtifactsContentIncludeSize;
        return this;
    }

    public GitLabSettingsUpdateMax build() {
        return new GitLabSettingsUpdateMax(maxArtifactsSize, maxAttachmentSize, maxExportSize, maxGithubResponseSizeLimit, maxGithubResponseJsonValueCount, maxImportSize, maxImportRecordSize, maxImportRemoteFileSize, maxDecompressedArchiveSize, maxPagesSize, maxPagesCustomDomainsPerProject, maxRefsPerPush, maxTerraformStateSizeBytes, maxHttpDecompressedSize, maxHttpResponseCsvStructuralChars, maxHttpResponseJsonDepth, maxHttpResponseJsonStructuralChars, maxHttpResponseSizeLimit, maxHttpResponseXmlStructuralChars, maxLoginAttempts, maxYamlDepth, maxYamlSizeBytes, maxNumberOfRepositoryDownloads, maxNumberOfRepositoryDownloadsWithinTimePeriod, maxPersonalAccessTokenLifetime, maxSshKeyLifetime, maxArtifactsContentIncludeSize);
    }
}
