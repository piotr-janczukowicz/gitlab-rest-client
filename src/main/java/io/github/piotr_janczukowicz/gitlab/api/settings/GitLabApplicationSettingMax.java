package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationSettingMax(
        @Nullable String maxArtifactsContentIncludeSize,
        @Nullable String maxArtifactsSize,
        @Nullable String maxAttachmentSize,
        @Nullable String maxDecompressedArchiveSize,
        @Nullable String maxExportSize,
        @Nullable String maxGithubResponseSizeLimit,
        @Nullable String maxGithubResponseJsonValueCount,
        @Nullable String maxHttpDecompressedSize,
        @Nullable String maxHttpResponseSizeLimit,
        @Nullable String maxHttpResponseJsonDepth,
        @Nullable String maxHttpResponseJsonStructuralChars,
        @Nullable String maxHttpResponseXmlStructuralChars,
        @Nullable String maxHttpResponseCsvStructuralChars,
        @Nullable String maxImportSize,
        @Nullable String maxImportRemoteFileSize,
        @Nullable String maxLoginAttempts,
        @Nullable String maxPagesSize,
        @Nullable String maxPagesCustomDomainsPerProject,
        @Nullable String maxTerraformStateSizeBytes,
        @Nullable String maxYamlSizeBytes,
        @Nullable String maxYamlDepth,
        @Nullable String maxRefsPerPush,
        @Nullable String maxImportRecordSize,
        @Nullable String maxPersonalAccessTokenLifetime,
        @Nullable String maxSshKeyLifetime,
        @Nullable String maxNumberOfRepositoryDownloads,
        @Nullable String maxNumberOfRepositoryDownloadsWithinTimePeriod) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code maxPersonalAccessTokenLifetime} redacted
     */
    @Override
    public String toString() {
        return "GitLabApplicationSettingMax[maxArtifactsContentIncludeSize=" + maxArtifactsContentIncludeSize
                + ", maxArtifactsSize=" + maxArtifactsSize + ", maxAttachmentSize=" + maxAttachmentSize
                + ", maxDecompressedArchiveSize=" + maxDecompressedArchiveSize + ", maxExportSize=" + maxExportSize
                + ", maxGithubResponseSizeLimit=" + maxGithubResponseSizeLimit + ", maxGithubResponseJsonValueCount="
                + maxGithubResponseJsonValueCount + ", maxHttpDecompressedSize=" + maxHttpDecompressedSize
                + ", maxHttpResponseSizeLimit=" + maxHttpResponseSizeLimit + ", maxHttpResponseJsonDepth="
                + maxHttpResponseJsonDepth + ", maxHttpResponseJsonStructuralChars="
                + maxHttpResponseJsonStructuralChars + ", maxHttpResponseXmlStructuralChars="
                + maxHttpResponseXmlStructuralChars + ", maxHttpResponseCsvStructuralChars="
                + maxHttpResponseCsvStructuralChars + ", maxImportSize=" + maxImportSize + ", maxImportRemoteFileSize="
                + maxImportRemoteFileSize + ", maxLoginAttempts=" + maxLoginAttempts + ", maxPagesSize=" + maxPagesSize
                + ", maxPagesCustomDomainsPerProject=" + maxPagesCustomDomainsPerProject
                + ", maxTerraformStateSizeBytes=" + maxTerraformStateSizeBytes + ", maxYamlSizeBytes="
                + maxYamlSizeBytes + ", maxYamlDepth=" + maxYamlDepth + ", maxRefsPerPush=" + maxRefsPerPush
                + ", maxImportRecordSize=" + maxImportRecordSize
                + ", maxPersonalAccessTokenLifetime=<redacted>, maxSshKeyLifetime=" + maxSshKeyLifetime
                + ", maxNumberOfRepositoryDownloads=" + maxNumberOfRepositoryDownloads
                + ", maxNumberOfRepositoryDownloadsWithinTimePeriod=" + maxNumberOfRepositoryDownloadsWithinTimePeriod
                + "]";
    }
}
