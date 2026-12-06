package io.github.piotr_janczukowicz.gitlab.api.jiraforgeinstallation;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabJiraForgeInstallationUpdateInstallationPayloadBuilder {

    private String instanceUrl;

    private GitLabJiraForgeInstallationUpdateInstallationPayloadBuilder() {}

    public static GitLabJiraForgeInstallationUpdateInstallationPayloadBuilder builder() {
        return new GitLabJiraForgeInstallationUpdateInstallationPayloadBuilder();
    }

    public static GitLabJiraForgeInstallationUpdateInstallationPayloadBuilder builder(final GitLabJiraForgeInstallationUpdateInstallationPayload from) {
        return new GitLabJiraForgeInstallationUpdateInstallationPayloadBuilder()
                .instanceUrl(from.instanceUrl());
    }

    public GitLabJiraForgeInstallationUpdateInstallationPayloadBuilder instanceUrl(final String instanceUrl) {
        this.instanceUrl = instanceUrl;
        return this;
    }

    public GitLabJiraForgeInstallationUpdateInstallationPayload build() {
        return new GitLabJiraForgeInstallationUpdateInstallationPayload(instanceUrl);
    }
}
