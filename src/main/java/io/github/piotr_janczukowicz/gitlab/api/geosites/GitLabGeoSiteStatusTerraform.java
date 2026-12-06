package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusTerraform(
        @Nullable String terraformStateVersionsCount,
        @Nullable String terraformStateVersionsChecksumTotalCount,
        @Nullable String terraformStateVersionsChecksummedCount,
        @Nullable String terraformStateVersionsChecksumFailedCount,
        @Nullable String terraformStateVersionsSyncedCount,
        @Nullable String terraformStateVersionsFailedCount,
        @Nullable String terraformStateVersionsRegistryCount,
        @Nullable String terraformStateVersionsVerificationTotalCount,
        @Nullable String terraformStateVersionsVerifiedCount,
        @Nullable String terraformStateVersionsVerificationFailedCount,
        @Nullable String terraformStateVersionsOldestUnsyncedTime,
        @Nullable String terraformStateVersionsSyncedInPercentage,
        @Nullable String terraformStateVersionsVerifiedInPercentage) {}
