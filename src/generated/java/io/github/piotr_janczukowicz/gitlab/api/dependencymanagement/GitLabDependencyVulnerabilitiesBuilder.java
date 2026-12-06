package io.github.piotr_janczukowicz.gitlab.api.dependencymanagement;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDependencyVulnerabilitiesBuilder {

    private Long occurrenceId;
    private Long id;
    private String name;
    private String url;
    private String severity;

    private GitLabDependencyVulnerabilitiesBuilder() {}

    public static GitLabDependencyVulnerabilitiesBuilder builder() {
        return new GitLabDependencyVulnerabilitiesBuilder();
    }

    public static GitLabDependencyVulnerabilitiesBuilder builder(final GitLabDependencyVulnerabilities from) {
        return new GitLabDependencyVulnerabilitiesBuilder()
                .occurrenceId(from.occurrenceId())
                .id(from.id())
                .name(from.name())
                .url(from.url())
                .severity(from.severity());
    }

    public GitLabDependencyVulnerabilitiesBuilder occurrenceId(final Long occurrenceId) {
        this.occurrenceId = occurrenceId;
        return this;
    }

    public GitLabDependencyVulnerabilitiesBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabDependencyVulnerabilitiesBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabDependencyVulnerabilitiesBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabDependencyVulnerabilitiesBuilder severity(final String severity) {
        this.severity = severity;
        return this;
    }

    public GitLabDependencyVulnerabilities build() {
        return new GitLabDependencyVulnerabilities(occurrenceId, id, name, url, severity);
    }
}
