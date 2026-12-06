package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMlMlflowModelVersionBuilder {

    private String name;
    private String version;
    private Long creationTimestamp;
    private Long lastUpdatedTimestamp;
    private String userId;
    private String currentStage;
    private String description;
    private String source;
    private String runId;
    private String status;
    private String statusMessage;
    private List<GitLabMlMlflowKeyValue> tags;
    private String runLink;
    private List<String> aliases;

    private GitLabMlMlflowModelVersionBuilder() {}

    public static GitLabMlMlflowModelVersionBuilder builder() {
        return new GitLabMlMlflowModelVersionBuilder();
    }

    public static GitLabMlMlflowModelVersionBuilder builder(final GitLabMlMlflowModelVersion from) {
        return new GitLabMlMlflowModelVersionBuilder()
                .name(from.name())
                .version(from.version())
                .creationTimestamp(from.creationTimestamp())
                .lastUpdatedTimestamp(from.lastUpdatedTimestamp())
                .userId(from.userId())
                .currentStage(from.currentStage())
                .description(from.description())
                .source(from.source())
                .runId(from.runId())
                .status(from.status())
                .statusMessage(from.statusMessage())
                .tags(from.tags())
                .runLink(from.runLink())
                .aliases(from.aliases());
    }

    public GitLabMlMlflowModelVersionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabMlMlflowModelVersionBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabMlMlflowModelVersionBuilder creationTimestamp(final Long creationTimestamp) {
        this.creationTimestamp = creationTimestamp;
        return this;
    }

    public GitLabMlMlflowModelVersionBuilder lastUpdatedTimestamp(final Long lastUpdatedTimestamp) {
        this.lastUpdatedTimestamp = lastUpdatedTimestamp;
        return this;
    }

    public GitLabMlMlflowModelVersionBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitLabMlMlflowModelVersionBuilder currentStage(final String currentStage) {
        this.currentStage = currentStage;
        return this;
    }

    public GitLabMlMlflowModelVersionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabMlMlflowModelVersionBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public GitLabMlMlflowModelVersionBuilder runId(final String runId) {
        this.runId = runId;
        return this;
    }

    public GitLabMlMlflowModelVersionBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabMlMlflowModelVersionBuilder statusMessage(final String statusMessage) {
        this.statusMessage = statusMessage;
        return this;
    }

    public GitLabMlMlflowModelVersionBuilder tags(final List<GitLabMlMlflowKeyValue> tags) {
        this.tags = tags;
        return this;
    }

    public GitLabMlMlflowModelVersionBuilder runLink(final String runLink) {
        this.runLink = runLink;
        return this;
    }

    public GitLabMlMlflowModelVersionBuilder aliases(final List<String> aliases) {
        this.aliases = aliases;
        return this;
    }

    public GitLabMlMlflowModelVersion build() {
        return new GitLabMlMlflowModelVersion(name, version, creationTimestamp, lastUpdatedTimestamp, userId, currentStage, description, source, runId, status, statusMessage, tags, runLink, aliases);
    }
}
