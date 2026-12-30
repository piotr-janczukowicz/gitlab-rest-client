package io.github.piotr_janczukowicz.gitlab.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonUnwrapped;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoNodeStatus(
        @JsonUnwrapped GitLabGeoNodeStatusContainer container,
        @JsonUnwrapped GitLabGeoNodeStatusAbuse abuse,
        @JsonUnwrapped GitLabGeoNodeStatusAchievement achievement,
        @JsonUnwrapped GitLabGeoNodeStatusAlert alert,
        @JsonUnwrapped GitLabGeoNodeStatusAppearance appearance,
        @JsonUnwrapped GitLabGeoNodeStatusBulk bulk,
        @JsonUnwrapped GitLabGeoNodeStatusCi ci,
        @JsonUnwrapped GitLabGeoNodeStatusDependency dependency,
        @JsonUnwrapped GitLabGeoNodeStatusDesign design,
        @JsonUnwrapped GitLabGeoNodeStatusGroup group,
        @JsonUnwrapped GitLabGeoNodeStatusImport importValue,
        @JsonUnwrapped GitLabGeoNodeStatusIssuable issuable,
        @JsonUnwrapped GitLabGeoNodeStatusJob job,
        @JsonUnwrapped GitLabGeoNodeStatusLfs lfs,
        @JsonUnwrapped GitLabGeoNodeStatusMerge merge,
        @JsonUnwrapped GitLabGeoNodeStatusOrganization organization,
        @JsonUnwrapped GitLabGeoNodeStatusPackage packageValue,
        @JsonUnwrapped GitLabGeoNodeStatusPackages packages,
        @JsonUnwrapped GitLabGeoNodeStatusPages pages,
        @JsonUnwrapped GitLabGeoNodeStatusPersonal personal,
        @JsonUnwrapped GitLabGeoNodeStatusPipeline pipeline,
        @JsonUnwrapped GitLabGeoNodeStatusProject project,
        @JsonUnwrapped GitLabGeoNodeStatusSnippet snippet,
        @JsonUnwrapped GitLabGeoNodeStatusSupply supply,
        @JsonUnwrapped GitLabGeoNodeStatusTerraform terraform,
        @JsonUnwrapped GitLabGeoNodeStatusUploads uploads,
        @JsonUnwrapped GitLabGeoNodeStatusUser user,
        @JsonUnwrapped GitLabGeoNodeStatusVulnerability vulnerability,
        @JsonUnwrapped GitLabGeoNodeStatusAi ai,
        @JsonUnwrapped GitLabGeoNodeStatusDuo duo,
        @JsonUnwrapped GitLabGeoNodeStatusOther other) {
    public GitLabGeoNodeStatus {
        requireNonNull(container, "container");
        requireNonNull(abuse, "abuse");
        requireNonNull(achievement, "achievement");
        requireNonNull(alert, "alert");
        requireNonNull(appearance, "appearance");
        requireNonNull(bulk, "bulk");
        requireNonNull(ci, "ci");
        requireNonNull(dependency, "dependency");
        requireNonNull(design, "design");
        requireNonNull(group, "group");
        requireNonNull(importValue, "importValue");
        requireNonNull(issuable, "issuable");
        requireNonNull(job, "job");
        requireNonNull(lfs, "lfs");
        requireNonNull(merge, "merge");
        requireNonNull(organization, "organization");
        requireNonNull(packageValue, "packageValue");
        requireNonNull(packages, "packages");
        requireNonNull(pages, "pages");
        requireNonNull(personal, "personal");
        requireNonNull(pipeline, "pipeline");
        requireNonNull(project, "project");
        requireNonNull(snippet, "snippet");
        requireNonNull(supply, "supply");
        requireNonNull(terraform, "terraform");
        requireNonNull(uploads, "uploads");
        requireNonNull(user, "user");
        requireNonNull(vulnerability, "vulnerability");
        requireNonNull(ai, "ai");
        requireNonNull(duo, "duo");
        requireNonNull(other, "other");
    }
}
