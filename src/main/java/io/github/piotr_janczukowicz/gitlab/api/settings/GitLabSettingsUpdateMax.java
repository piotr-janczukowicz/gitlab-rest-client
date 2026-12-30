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
        @Nullable Long maxHttpDecompressedSize,
        @Nullable Integer maxHttpResponseCsvStructuralChars,
        @Nullable Integer maxHttpResponseJsonDepth,
        @Nullable Integer maxHttpResponseJsonStructuralChars,
        @Nullable Integer maxHttpResponseSizeLimit,
        @Nullable Integer maxHttpResponseXmlStructuralChars,
        @Nullable Integer maxLoginAttempts,
        @Nullable Integer maxYamlDepth,
        @Nullable Long maxYamlSizeBytes,
        @Nullable Integer maxNumberOfRepositoryDownloads,
        @Nullable Integer maxNumberOfRepositoryDownloadsWithinTimePeriod,
        @Nullable Integer maxPersonalAccessTokenLifetime,
        @Nullable Integer maxSshKeyLifetime,
        @Nullable String maxArtifactsContentIncludeSize) {}
