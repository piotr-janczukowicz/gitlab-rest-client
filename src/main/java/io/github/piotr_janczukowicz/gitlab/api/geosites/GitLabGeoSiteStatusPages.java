package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusPages(
        @Nullable String pagesDeploymentsCount,
        @Nullable String pagesDeploymentsChecksumTotalCount,
        @Nullable String pagesDeploymentsChecksummedCount,
        @Nullable String pagesDeploymentsChecksumFailedCount,
        @Nullable String pagesDeploymentsSyncedCount,
        @Nullable String pagesDeploymentsFailedCount,
        @Nullable String pagesDeploymentsRegistryCount,
        @Nullable String pagesDeploymentsVerificationTotalCount,
        @Nullable String pagesDeploymentsVerifiedCount,
        @Nullable String pagesDeploymentsVerificationFailedCount,
        @Nullable String pagesDeploymentsOldestUnsyncedTime,
        @Nullable String pagesDeploymentsSyncedInPercentage,
        @Nullable String pagesDeploymentsVerifiedInPercentage) {}
