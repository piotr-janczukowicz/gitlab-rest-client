package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateMax(
        @Nullable Long maxArtifactsSize,
        @Nullable Long maxAttachmentSize,
        @Nullable Long maxExportSize,
        @Nullable Integer maxGithubResponseSizeLimit,
        @Nullable Integer maxGithubResponseJsonValueCount,
        @Nullable Long maxImportSize,
        @Nullable Long maxImportRecordSize,
        @Nullable Long maxImportRemoteFileSize,
        @Nullable Long maxDecompressedArchiveSize,
        @Nullable Long maxPagesSize,
        @Nullable Integer maxPagesCustomDomainsPerProject,
        @Nullable Integer maxRefsPerPush,
        @Nullable Long maxTerraformStateSizeBytes,
        @Nullable String maxHttpDecompressedSize,
        @Nullable String maxHttpResponseCsvStructuralChars,
        @Nullable String maxHttpResponseJsonDepth,
        @Nullable String maxHttpResponseJsonStructuralChars,
        @Nullable String maxHttpResponseSizeLimit,
        @Nullable String maxHttpResponseXmlStructuralChars,
        @Nullable String maxLoginAttempts,
        @Nullable String maxYamlDepth,
        @Nullable String maxYamlSizeBytes,
        @Nullable Integer maxNumberOfRepositoryDownloads,
        @Nullable Integer maxNumberOfRepositoryDownloadsWithinTimePeriod,
        @Nullable String maxPersonalAccessTokenLifetime,
        @Nullable String maxSshKeyLifetime,
        @Nullable String maxArtifactsContentIncludeSize) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code maxPersonalAccessTokenLifetime} redacted
     */
    @Override
    public String toString() {
        return "GitLabSettingsUpdateMax[maxArtifactsSize=" + maxArtifactsSize + ", maxAttachmentSize="
                + maxAttachmentSize + ", maxExportSize=" + maxExportSize + ", maxGithubResponseSizeLimit="
                + maxGithubResponseSizeLimit + ", maxGithubResponseJsonValueCount=" + maxGithubResponseJsonValueCount
                + ", maxImportSize=" + maxImportSize + ", maxImportRecordSize=" + maxImportRecordSize
                + ", maxImportRemoteFileSize=" + maxImportRemoteFileSize + ", maxDecompressedArchiveSize="
                + maxDecompressedArchiveSize + ", maxPagesSize=" + maxPagesSize + ", maxPagesCustomDomainsPerProject="
                + maxPagesCustomDomainsPerProject + ", maxRefsPerPush=" + maxRefsPerPush
                + ", maxTerraformStateSizeBytes=" + maxTerraformStateSizeBytes + ", maxHttpDecompressedSize="
                + maxHttpDecompressedSize + ", maxHttpResponseCsvStructuralChars=" + maxHttpResponseCsvStructuralChars
                + ", maxHttpResponseJsonDepth=" + maxHttpResponseJsonDepth + ", maxHttpResponseJsonStructuralChars="
                + maxHttpResponseJsonStructuralChars + ", maxHttpResponseSizeLimit=" + maxHttpResponseSizeLimit
                + ", maxHttpResponseXmlStructuralChars=" + maxHttpResponseXmlStructuralChars + ", maxLoginAttempts="
                + maxLoginAttempts + ", maxYamlDepth=" + maxYamlDepth + ", maxYamlSizeBytes=" + maxYamlSizeBytes
                + ", maxNumberOfRepositoryDownloads=" + maxNumberOfRepositoryDownloads
                + ", maxNumberOfRepositoryDownloadsWithinTimePeriod=" + maxNumberOfRepositoryDownloadsWithinTimePeriod
                + ", maxPersonalAccessTokenLifetime=<redacted>, maxSshKeyLifetime=" + maxSshKeyLifetime
                + ", maxArtifactsContentIncludeSize=" + maxArtifactsContentIncludeSize + "]";
    }
}
