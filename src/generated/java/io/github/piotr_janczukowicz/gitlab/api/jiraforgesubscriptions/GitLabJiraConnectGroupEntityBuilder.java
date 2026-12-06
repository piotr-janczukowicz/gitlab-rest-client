package io.github.piotr_janczukowicz.gitlab.api.jiraforgesubscriptions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabJiraConnectGroupEntityBuilder {

    private String name;
    private String avatarUrl;
    private String fullName;
    private String description;

    private GitLabJiraConnectGroupEntityBuilder() {}

    public static GitLabJiraConnectGroupEntityBuilder builder() {
        return new GitLabJiraConnectGroupEntityBuilder();
    }

    public static GitLabJiraConnectGroupEntityBuilder builder(final GitLabJiraConnectGroupEntity from) {
        return new GitLabJiraConnectGroupEntityBuilder()
                .name(from.name())
                .avatarUrl(from.avatarUrl())
                .fullName(from.fullName())
                .description(from.description());
    }

    public GitLabJiraConnectGroupEntityBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabJiraConnectGroupEntityBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabJiraConnectGroupEntityBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitLabJiraConnectGroupEntityBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabJiraConnectGroupEntity build() {
        return new GitLabJiraConnectGroupEntity(name, avatarUrl, fullName, description);
    }
}
