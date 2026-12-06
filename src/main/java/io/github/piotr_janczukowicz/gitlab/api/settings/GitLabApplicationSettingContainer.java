package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationSettingContainer(
        @Nullable String containerExpirationPoliciesEnableHistoricEntries,
        @Nullable String containerRegistryExpirationPoliciesCaching,
        @Nullable String containerRegistryTokenExpireDelay,
        @Nullable String containerRegistryDeleteTagsServiceTimeout,
        @Nullable String containerRegistryExpirationPoliciesWorkerCapacity,
        @Nullable String containerRegistryCleanupTagsServiceMaxListSize,
        @Nullable String containerRegistryImportMaxTagsCount,
        @Nullable String containerRegistryImportMaxRetries,
        @Nullable String containerRegistryImportStartMaxRetries,
        @Nullable String containerRegistryImportMaxStepDuration,
        @Nullable String containerRegistryPreImportTagsRate,
        @Nullable String containerRegistryPreImportTimeout,
        @Nullable String containerRegistryImportTimeout,
        @Nullable String containerRegistryImportTargetPlan,
        @Nullable String containerRegistryImportCreatedBefore) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code containerRegistryTokenExpireDelay} redacted
     */
    @Override
    public String toString() {
        return "GitLabApplicationSettingContainer[containerExpirationPoliciesEnableHistoricEntries="
                + containerExpirationPoliciesEnableHistoricEntries + ", containerRegistryExpirationPoliciesCaching="
                + containerRegistryExpirationPoliciesCaching
                + ", containerRegistryTokenExpireDelay=<redacted>, containerRegistryDeleteTagsServiceTimeout="
                + containerRegistryDeleteTagsServiceTimeout + ", containerRegistryExpirationPoliciesWorkerCapacity="
                + containerRegistryExpirationPoliciesWorkerCapacity
                + ", containerRegistryCleanupTagsServiceMaxListSize=" + containerRegistryCleanupTagsServiceMaxListSize
                + ", containerRegistryImportMaxTagsCount=" + containerRegistryImportMaxTagsCount
                + ", containerRegistryImportMaxRetries=" + containerRegistryImportMaxRetries
                + ", containerRegistryImportStartMaxRetries=" + containerRegistryImportStartMaxRetries
                + ", containerRegistryImportMaxStepDuration=" + containerRegistryImportMaxStepDuration
                + ", containerRegistryPreImportTagsRate=" + containerRegistryPreImportTagsRate
                + ", containerRegistryPreImportTimeout=" + containerRegistryPreImportTimeout
                + ", containerRegistryImportTimeout=" + containerRegistryImportTimeout
                + ", containerRegistryImportTargetPlan=" + containerRegistryImportTargetPlan
                + ", containerRegistryImportCreatedBefore=" + containerRegistryImportCreatedBefore + "]";
    }
}
