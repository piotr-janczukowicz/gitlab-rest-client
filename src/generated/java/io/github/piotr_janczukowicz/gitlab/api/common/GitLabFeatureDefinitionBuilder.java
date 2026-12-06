package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabFeatureDefinitionBuilder {

    private String name;
    private String featureIssueUrl;
    private String introducedByUrl;
    private String rolloutIssueUrl;
    private String milestone;
    private Boolean logStateChanges;
    private String type;
    private String group;
    private Boolean defaultEnabled;
    private String intendedToRolloutBy;

    private GitLabFeatureDefinitionBuilder() {}

    public static GitLabFeatureDefinitionBuilder builder() {
        return new GitLabFeatureDefinitionBuilder();
    }

    public static GitLabFeatureDefinitionBuilder builder(final GitLabFeatureDefinition from) {
        return new GitLabFeatureDefinitionBuilder()
                .name(from.name())
                .featureIssueUrl(from.featureIssueUrl())
                .introducedByUrl(from.introducedByUrl())
                .rolloutIssueUrl(from.rolloutIssueUrl())
                .milestone(from.milestone())
                .logStateChanges(from.logStateChanges())
                .type(from.type())
                .group(from.group())
                .defaultEnabled(from.defaultEnabled())
                .intendedToRolloutBy(from.intendedToRolloutBy());
    }

    public GitLabFeatureDefinitionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabFeatureDefinitionBuilder featureIssueUrl(final String featureIssueUrl) {
        this.featureIssueUrl = featureIssueUrl;
        return this;
    }

    public GitLabFeatureDefinitionBuilder introducedByUrl(final String introducedByUrl) {
        this.introducedByUrl = introducedByUrl;
        return this;
    }

    public GitLabFeatureDefinitionBuilder rolloutIssueUrl(final String rolloutIssueUrl) {
        this.rolloutIssueUrl = rolloutIssueUrl;
        return this;
    }

    public GitLabFeatureDefinitionBuilder milestone(final String milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabFeatureDefinitionBuilder logStateChanges(final Boolean logStateChanges) {
        this.logStateChanges = logStateChanges;
        return this;
    }

    public GitLabFeatureDefinitionBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabFeatureDefinitionBuilder group(final String group) {
        this.group = group;
        return this;
    }

    public GitLabFeatureDefinitionBuilder defaultEnabled(final Boolean defaultEnabled) {
        this.defaultEnabled = defaultEnabled;
        return this;
    }

    public GitLabFeatureDefinitionBuilder intendedToRolloutBy(final String intendedToRolloutBy) {
        this.intendedToRolloutBy = intendedToRolloutBy;
        return this;
    }

    public GitLabFeatureDefinition build() {
        return new GitLabFeatureDefinition(name, featureIssueUrl, introducedByUrl, rolloutIssueUrl, milestone, logStateChanges, type, group, defaultEnabled, intendedToRolloutBy);
    }
}
