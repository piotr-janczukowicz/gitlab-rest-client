package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsHarborPayloadBuilder {

    private String url;
    private String projectName;
    private String username;
    private String password;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsHarborPayloadBuilder() {}

    public static GitLabGroupIntegrationsHarborPayloadBuilder builder() {
        return new GitLabGroupIntegrationsHarborPayloadBuilder();
    }

    public static GitLabGroupIntegrationsHarborPayloadBuilder builder(final GitLabGroupIntegrationsHarborPayload from) {
        return new GitLabGroupIntegrationsHarborPayloadBuilder()
                .url(from.url())
                .projectName(from.projectName())
                .username(from.username())
                .password(from.password())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsHarborPayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabGroupIntegrationsHarborPayloadBuilder projectName(final String projectName) {
        this.projectName = projectName;
        return this;
    }

    public GitLabGroupIntegrationsHarborPayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabGroupIntegrationsHarborPayloadBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabGroupIntegrationsHarborPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsHarborPayload build() {
        return new GitLabGroupIntegrationsHarborPayload(url, projectName, username, password, useInheritedSettings);
    }
}
