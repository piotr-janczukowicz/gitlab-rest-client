package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusBuilder {

    private GitLabGeoNodeStatusContainer container;
    private GitLabGeoNodeStatusAbuse abuse;
    private GitLabGeoNodeStatusAchievement achievement;
    private GitLabGeoNodeStatusAlert alert;
    private GitLabGeoNodeStatusAppearance appearance;
    private GitLabGeoNodeStatusBulk bulk;
    private GitLabGeoNodeStatusCi ci;
    private GitLabGeoNodeStatusDependency dependency;
    private GitLabGeoNodeStatusDesign design;
    private GitLabGeoNodeStatusGroup group;
    private GitLabGeoNodeStatusImport importValue;
    private GitLabGeoNodeStatusIssuable issuable;
    private GitLabGeoNodeStatusJob job;
    private GitLabGeoNodeStatusLfs lfs;
    private GitLabGeoNodeStatusMerge merge;
    private GitLabGeoNodeStatusOrganization organization;
    private GitLabGeoNodeStatusPackage packageValue;
    private GitLabGeoNodeStatusPackages packages;
    private GitLabGeoNodeStatusPages pages;
    private GitLabGeoNodeStatusPersonal personal;
    private GitLabGeoNodeStatusPipeline pipeline;
    private GitLabGeoNodeStatusProject project;
    private GitLabGeoNodeStatusSnippet snippet;
    private GitLabGeoNodeStatusSupply supply;
    private GitLabGeoNodeStatusTerraform terraform;
    private GitLabGeoNodeStatusUploads uploads;
    private GitLabGeoNodeStatusUser user;
    private GitLabGeoNodeStatusVulnerability vulnerability;
    private GitLabGeoNodeStatusAi ai;
    private GitLabGeoNodeStatusDuo duo;
    private GitLabGeoNodeStatusOther other;

    private GitLabGeoNodeStatusBuilder() {}

    public static GitLabGeoNodeStatusBuilder builder() {
        return new GitLabGeoNodeStatusBuilder();
    }

    public static GitLabGeoNodeStatusBuilder builder(final GitLabGeoNodeStatus from) {
        return new GitLabGeoNodeStatusBuilder()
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

    public GitLabGeoNodeStatusBuilder container(final GitLabGeoNodeStatusContainer container) {
        this.container = container;
        return this;
    }

    public GitLabGeoNodeStatusBuilder abuse(final GitLabGeoNodeStatusAbuse abuse) {
        this.abuse = abuse;
        return this;
    }

    public GitLabGeoNodeStatusBuilder achievement(final GitLabGeoNodeStatusAchievement achievement) {
        this.achievement = achievement;
        return this;
    }

    public GitLabGeoNodeStatusBuilder alert(final GitLabGeoNodeStatusAlert alert) {
        this.alert = alert;
        return this;
    }

    public GitLabGeoNodeStatusBuilder appearance(final GitLabGeoNodeStatusAppearance appearance) {
        this.appearance = appearance;
        return this;
    }

    public GitLabGeoNodeStatusBuilder bulk(final GitLabGeoNodeStatusBulk bulk) {
        this.bulk = bulk;
        return this;
    }

    public GitLabGeoNodeStatusBuilder ci(final GitLabGeoNodeStatusCi ci) {
        this.ci = ci;
        return this;
    }

    public GitLabGeoNodeStatusBuilder dependency(final GitLabGeoNodeStatusDependency dependency) {
        this.dependency = dependency;
        return this;
    }

    public GitLabGeoNodeStatusBuilder design(final GitLabGeoNodeStatusDesign design) {
        this.design = design;
        return this;
    }

    public GitLabGeoNodeStatusBuilder group(final GitLabGeoNodeStatusGroup group) {
        this.group = group;
        return this;
    }

    public GitLabGeoNodeStatusBuilder importValue(final GitLabGeoNodeStatusImport importValue) {
        this.importValue = importValue;
        return this;
    }

    public GitLabGeoNodeStatusBuilder issuable(final GitLabGeoNodeStatusIssuable issuable) {
        this.issuable = issuable;
        return this;
    }

    public GitLabGeoNodeStatusBuilder job(final GitLabGeoNodeStatusJob job) {
        this.job = job;
        return this;
    }

    public GitLabGeoNodeStatusBuilder lfs(final GitLabGeoNodeStatusLfs lfs) {
        this.lfs = lfs;
        return this;
    }

    public GitLabGeoNodeStatusBuilder merge(final GitLabGeoNodeStatusMerge merge) {
        this.merge = merge;
        return this;
    }

    public GitLabGeoNodeStatusBuilder organization(final GitLabGeoNodeStatusOrganization organization) {
        this.organization = organization;
        return this;
    }

    public GitLabGeoNodeStatusBuilder packageValue(final GitLabGeoNodeStatusPackage packageValue) {
        this.packageValue = packageValue;
        return this;
    }

    public GitLabGeoNodeStatusBuilder packages(final GitLabGeoNodeStatusPackages packages) {
        this.packages = packages;
        return this;
    }

    public GitLabGeoNodeStatusBuilder pages(final GitLabGeoNodeStatusPages pages) {
        this.pages = pages;
        return this;
    }

    public GitLabGeoNodeStatusBuilder personal(final GitLabGeoNodeStatusPersonal personal) {
        this.personal = personal;
        return this;
    }

    public GitLabGeoNodeStatusBuilder pipeline(final GitLabGeoNodeStatusPipeline pipeline) {
        this.pipeline = pipeline;
        return this;
    }

    public GitLabGeoNodeStatusBuilder project(final GitLabGeoNodeStatusProject project) {
        this.project = project;
        return this;
    }

    public GitLabGeoNodeStatusBuilder snippet(final GitLabGeoNodeStatusSnippet snippet) {
        this.snippet = snippet;
        return this;
    }

    public GitLabGeoNodeStatusBuilder supply(final GitLabGeoNodeStatusSupply supply) {
        this.supply = supply;
        return this;
    }

    public GitLabGeoNodeStatusBuilder terraform(final GitLabGeoNodeStatusTerraform terraform) {
        this.terraform = terraform;
        return this;
    }

    public GitLabGeoNodeStatusBuilder uploads(final GitLabGeoNodeStatusUploads uploads) {
        this.uploads = uploads;
        return this;
    }

    public GitLabGeoNodeStatusBuilder user(final GitLabGeoNodeStatusUser user) {
        this.user = user;
        return this;
    }

    public GitLabGeoNodeStatusBuilder vulnerability(final GitLabGeoNodeStatusVulnerability vulnerability) {
        this.vulnerability = vulnerability;
        return this;
    }

    public GitLabGeoNodeStatusBuilder ai(final GitLabGeoNodeStatusAi ai) {
        this.ai = ai;
        return this;
    }

    public GitLabGeoNodeStatusBuilder duo(final GitLabGeoNodeStatusDuo duo) {
        this.duo = duo;
        return this;
    }

    public GitLabGeoNodeStatusBuilder other(final GitLabGeoNodeStatusOther other) {
        this.other = other;
        return this;
    }

    public GitLabGeoNodeStatus build() {
        return new GitLabGeoNodeStatus(container, abuse, achievement, alert, appearance, bulk, ci, dependency, design, group, importValue, issuable, job, lfs, merge, organization, packageValue, packages, pages, personal, pipeline, project, snippet, supply, terraform, uploads, user, vulnerability, ai, duo, other);
    }
}
