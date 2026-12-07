package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoNodeStatusPages(
        @Nullable Integer pagesDeploymentsCount,
        @Nullable Integer pagesDeploymentsChecksumTotalCount,
        @Nullable Integer pagesDeploymentsChecksummedCount,
        @Nullable Integer pagesDeploymentsChecksumFailedCount,
        @Nullable Integer pagesDeploymentsSyncedCount,
        @Nullable Integer pagesDeploymentsFailedCount,
        @Nullable Integer pagesDeploymentsRegistryCount,
        @Nullable Integer pagesDeploymentsVerificationTotalCount,
        @Nullable Integer pagesDeploymentsVerifiedCount,
        @Nullable Integer pagesDeploymentsVerificationFailedCount,
        @Nullable Integer pagesDeploymentsOldestUnsyncedTime,
        @Nullable String pagesDeploymentsSyncedInPercentage,
        @Nullable String pagesDeploymentsVerifiedInPercentage) {}
