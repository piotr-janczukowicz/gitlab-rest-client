package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusTerraform(
        @Nullable Integer terraformStateVersionsCount,
        @Nullable Integer terraformStateVersionsChecksumTotalCount,
        @Nullable Integer terraformStateVersionsChecksummedCount,
        @Nullable Integer terraformStateVersionsChecksumFailedCount,
        @Nullable Integer terraformStateVersionsSyncedCount,
        @Nullable Integer terraformStateVersionsFailedCount,
        @Nullable Integer terraformStateVersionsRegistryCount,
        @Nullable Integer terraformStateVersionsVerificationTotalCount,
        @Nullable Integer terraformStateVersionsVerifiedCount,
        @Nullable Integer terraformStateVersionsVerificationFailedCount,
        @Nullable Integer terraformStateVersionsOldestUnsyncedTime,
        @Nullable String terraformStateVersionsSyncedInPercentage,
        @Nullable String terraformStateVersionsVerifiedInPercentage) {}
