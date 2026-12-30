package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusBuilder {

    private GitLabGeoSiteStatusContainer container;
    private GitLabGeoSiteStatusAbuse abuse;
    private GitLabGeoSiteStatusAchievement achievement;
    private GitLabGeoSiteStatusAlert alert;
    private GitLabGeoSiteStatusAppearance appearance;
    private GitLabGeoSiteStatusBulk bulk;
    private GitLabGeoSiteStatusCi ci;
    private GitLabGeoSiteStatusDependency dependency;
    private GitLabGeoSiteStatusDesign design;
    private GitLabGeoSiteStatusGroup group;
    private GitLabGeoSiteStatusImport importValue;
    private GitLabGeoSiteStatusIssuable issuable;
    private GitLabGeoSiteStatusJob job;
    private GitLabGeoSiteStatusLfs lfs;
    private GitLabGeoSiteStatusMerge merge;
    private GitLabGeoSiteStatusOrganization organization;
    private GitLabGeoSiteStatusPackage packageValue;
    private GitLabGeoSiteStatusPackages packages;
    private GitLabGeoSiteStatusPages pages;
    private GitLabGeoSiteStatusPersonal personal;
    private GitLabGeoSiteStatusPipeline pipeline;
    private GitLabGeoSiteStatusProject project;
    private GitLabGeoSiteStatusSnippet snippet;
    private GitLabGeoSiteStatusSupply supply;
    private GitLabGeoSiteStatusTerraform terraform;
    private GitLabGeoSiteStatusUploads uploads;
    private GitLabGeoSiteStatusUser user;
    private GitLabGeoSiteStatusVulnerability vulnerability;
    private GitLabGeoSiteStatusAi ai;
    private GitLabGeoSiteStatusDuo duo;
    private GitLabGeoSiteStatusOther other;

    private GitLabGeoSiteStatusBuilder() {}

    public static GitLabGeoSiteStatusBuilder builder() {
        return new GitLabGeoSiteStatusBuilder();
    }

    public static GitLabGeoSiteStatusBuilder builder(final GitLabGeoSiteStatus from) {
        return new GitLabGeoSiteStatusBuilder()
                .container(from.container())
                .abuse(from.abuse())
                .achievement(from.achievement())
                .alert(from.alert())
                .appearance(from.appearance())
                .bulk(from.bulk())
                .ci(from.ci())
                .dependency(from.dependency())
                .design(from.design())
                .group(from.group())
                .importValue(from.importValue())
                .issuable(from.issuable())
                .job(from.job())
                .lfs(from.lfs())
                .merge(from.merge())
                .organization(from.organization())
                .packageValue(from.packageValue())
                .packages(from.packages())
                .pages(from.pages())
                .personal(from.personal())
                .pipeline(from.pipeline())
                .project(from.project())
                .snippet(from.snippet())
                .supply(from.supply())
                .terraform(from.terraform())
                .uploads(from.uploads())
                .user(from.user())
                .vulnerability(from.vulnerability())
                .ai(from.ai())
                .duo(from.duo())
                .other(from.other());
    }

    public GitLabGeoSiteStatusBuilder container(final GitLabGeoSiteStatusContainer container) {
        this.container = container;
        return this;
    }

    public GitLabGeoSiteStatusBuilder abuse(final GitLabGeoSiteStatusAbuse abuse) {
        this.abuse = abuse;
        return this;
    }

    public GitLabGeoSiteStatusBuilder achievement(final GitLabGeoSiteStatusAchievement achievement) {
        this.achievement = achievement;
        return this;
    }

    public GitLabGeoSiteStatusBuilder alert(final GitLabGeoSiteStatusAlert alert) {
        this.alert = alert;
        return this;
    }

    public GitLabGeoSiteStatusBuilder appearance(final GitLabGeoSiteStatusAppearance appearance) {
        this.appearance = appearance;
        return this;
    }

    public GitLabGeoSiteStatusBuilder bulk(final GitLabGeoSiteStatusBulk bulk) {
        this.bulk = bulk;
        return this;
    }

    public GitLabGeoSiteStatusBuilder ci(final GitLabGeoSiteStatusCi ci) {
        this.ci = ci;
        return this;
    }

    public GitLabGeoSiteStatusBuilder dependency(final GitLabGeoSiteStatusDependency dependency) {
        this.dependency = dependency;
        return this;
    }

    public GitLabGeoSiteStatusBuilder design(final GitLabGeoSiteStatusDesign design) {
        this.design = design;
        return this;
    }

    public GitLabGeoSiteStatusBuilder group(final GitLabGeoSiteStatusGroup group) {
        this.group = group;
        return this;
    }

    public GitLabGeoSiteStatusBuilder importValue(final GitLabGeoSiteStatusImport importValue) {
        this.importValue = importValue;
        return this;
    }

    public GitLabGeoSiteStatusBuilder issuable(final GitLabGeoSiteStatusIssuable issuable) {
        this.issuable = issuable;
        return this;
    }

    public GitLabGeoSiteStatusBuilder job(final GitLabGeoSiteStatusJob job) {
        this.job = job;
        return this;
    }

    public GitLabGeoSiteStatusBuilder lfs(final GitLabGeoSiteStatusLfs lfs) {
        this.lfs = lfs;
        return this;
    }

    public GitLabGeoSiteStatusBuilder merge(final GitLabGeoSiteStatusMerge merge) {
        this.merge = merge;
        return this;
    }

    public GitLabGeoSiteStatusBuilder organization(final GitLabGeoSiteStatusOrganization organization) {
        this.organization = organization;
        return this;
    }

    public GitLabGeoSiteStatusBuilder packageValue(final GitLabGeoSiteStatusPackage packageValue) {
        this.packageValue = packageValue;
        return this;
    }

    public GitLabGeoSiteStatusBuilder packages(final GitLabGeoSiteStatusPackages packages) {
        this.packages = packages;
        return this;
    }

    public GitLabGeoSiteStatusBuilder pages(final GitLabGeoSiteStatusPages pages) {
        this.pages = pages;
        return this;
    }

    public GitLabGeoSiteStatusBuilder personal(final GitLabGeoSiteStatusPersonal personal) {
        this.personal = personal;
        return this;
    }

    public GitLabGeoSiteStatusBuilder pipeline(final GitLabGeoSiteStatusPipeline pipeline) {
        this.pipeline = pipeline;
        return this;
    }

    public GitLabGeoSiteStatusBuilder project(final GitLabGeoSiteStatusProject project) {
        this.project = project;
        return this;
    }

    public GitLabGeoSiteStatusBuilder snippet(final GitLabGeoSiteStatusSnippet snippet) {
        this.snippet = snippet;
        return this;
    }

    public GitLabGeoSiteStatusBuilder supply(final GitLabGeoSiteStatusSupply supply) {
        this.supply = supply;
        return this;
    }

    public GitLabGeoSiteStatusBuilder terraform(final GitLabGeoSiteStatusTerraform terraform) {
        this.terraform = terraform;
        return this;
    }

    public GitLabGeoSiteStatusBuilder uploads(final GitLabGeoSiteStatusUploads uploads) {
        this.uploads = uploads;
        return this;
    }

    public GitLabGeoSiteStatusBuilder user(final GitLabGeoSiteStatusUser user) {
        this.user = user;
        return this;
    }

    public GitLabGeoSiteStatusBuilder vulnerability(final GitLabGeoSiteStatusVulnerability vulnerability) {
        this.vulnerability = vulnerability;
        return this;
    }

    public GitLabGeoSiteStatusBuilder ai(final GitLabGeoSiteStatusAi ai) {
        this.ai = ai;
        return this;
    }

    public GitLabGeoSiteStatusBuilder duo(final GitLabGeoSiteStatusDuo duo) {
        this.duo = duo;
        return this;
    }

    public GitLabGeoSiteStatusBuilder other(final GitLabGeoSiteStatusOther other) {
        this.other = other;
        return this;
    }

    public GitLabGeoSiteStatus build() {
        return new GitLabGeoSiteStatus(container, abuse, achievement, alert, appearance, bulk, ci, dependency, design, group, importValue, issuable, job, lfs, merge, organization, packageValue, packages, pages, personal, pipeline, project, snippet, supply, terraform, uploads, user, vulnerability, ai, duo, other);
    }
}
