package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMlMlflowRegisteredModelBuilder {

    private String name;
    private Long creationTimestamp;
    private Long lastUpdatedTimestamp;
    private String description;
    private String userId;
    private List<GitLabMlMlflowKeyValue> tags;
    private List<GitLabMlMlflowModelVersion> latestVersions;

    private GitLabMlMlflowRegisteredModelBuilder() {}

    public static GitLabMlMlflowRegisteredModelBuilder builder() {
        return new GitLabMlMlflowRegisteredModelBuilder();
    }

    public static GitLabMlMlflowRegisteredModelBuilder builder(final GitLabMlMlflowRegisteredModel from) {
        return new GitLabMlMlflowRegisteredModelBuilder()
                .name(from.name())
                .creationTimestamp(from.creationTimestamp())
                .lastUpdatedTimestamp(from.lastUpdatedTimestamp())
                .description(from.description())
                .userId(from.userId())
                .tags(from.tags())
                .latestVersions(from.latestVersions());
    }

    public GitLabMlMlflowRegisteredModelBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabMlMlflowRegisteredModelBuilder creationTimestamp(final Long creationTimestamp) {
        this.creationTimestamp = creationTimestamp;
        return this;
    }

    public GitLabMlMlflowRegisteredModelBuilder lastUpdatedTimestamp(final Long lastUpdatedTimestamp) {
        this.lastUpdatedTimestamp = lastUpdatedTimestamp;
        return this;
    }

    public GitLabMlMlflowRegisteredModelBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabMlMlflowRegisteredModelBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitLabMlMlflowRegisteredModelBuilder tags(final List<GitLabMlMlflowKeyValue> tags) {
        this.tags = tags;
        return this;
    }

    public GitLabMlMlflowRegisteredModelBuilder latestVersions(final List<GitLabMlMlflowModelVersion> latestVersions) {
        this.latestVersions = latestVersions;
        return this;
    }

    public GitLabMlMlflowRegisteredModel build() {
        return new GitLabMlMlflowRegisteredModel(name, creationTimestamp, lastUpdatedTimestamp, description, userId, tags, latestVersions);
    }
}
