package io.github.piotr_janczukowicz.gitlab.api.geosites;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonUnwrapped;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatus(
        @JsonUnwrapped GitLabGeoSiteStatusContainer container,
        @JsonUnwrapped GitLabGeoSiteStatusAbuse abuse,
        @JsonUnwrapped GitLabGeoSiteStatusAchievement achievement,
        @JsonUnwrapped GitLabGeoSiteStatusAlert alert,
        @JsonUnwrapped GitLabGeoSiteStatusAppearance appearance,
        @JsonUnwrapped GitLabGeoSiteStatusBulk bulk,
        @JsonUnwrapped GitLabGeoSiteStatusCi ci,
        @JsonUnwrapped GitLabGeoSiteStatusDependency dependency,
        @JsonUnwrapped GitLabGeoSiteStatusDesign design,
        @JsonUnwrapped GitLabGeoSiteStatusGroup group,
        @JsonUnwrapped GitLabGeoSiteStatusImport importValue,
        @JsonUnwrapped GitLabGeoSiteStatusIssuable issuable,
        @JsonUnwrapped GitLabGeoSiteStatusJob job,
        @JsonUnwrapped GitLabGeoSiteStatusLfs lfs,
        @JsonUnwrapped GitLabGeoSiteStatusMerge merge,
        @JsonUnwrapped GitLabGeoSiteStatusOrganization organization,
        @JsonUnwrapped GitLabGeoSiteStatusPackage packageValue,
        @JsonUnwrapped GitLabGeoSiteStatusPackages packages,
        @JsonUnwrapped GitLabGeoSiteStatusPages pages,
        @JsonUnwrapped GitLabGeoSiteStatusPersonal personal,
        @JsonUnwrapped GitLabGeoSiteStatusPipeline pipeline,
        @JsonUnwrapped GitLabGeoSiteStatusProject project,
        @JsonUnwrapped GitLabGeoSiteStatusSnippet snippet,
        @JsonUnwrapped GitLabGeoSiteStatusSupply supply,
        @JsonUnwrapped GitLabGeoSiteStatusTerraform terraform,
        @JsonUnwrapped GitLabGeoSiteStatusUploads uploads,
        @JsonUnwrapped GitLabGeoSiteStatusUser user,
        @JsonUnwrapped GitLabGeoSiteStatusVulnerability vulnerability,
        @JsonUnwrapped GitLabGeoSiteStatusAi ai,
        @JsonUnwrapped GitLabGeoSiteStatusDuo duo,
        @JsonUnwrapped GitLabGeoSiteStatusOther other) {
    public GitLabGeoSiteStatus {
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
