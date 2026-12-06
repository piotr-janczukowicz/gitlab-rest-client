package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsHarborServicePayloadBuilder {

    private String url;
    private String projectName;
    private String username;
    private String password;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsHarborServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsHarborServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsHarborServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsHarborServicePayloadBuilder builder(final GitLabProjectIntegrationsHarborServicePayload from) {
        return new GitLabProjectIntegrationsHarborServicePayloadBuilder()
                .url(from.url())
                .projectName(from.projectName())
                .username(from.username())
                .password(from.password())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsHarborServicePayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabProjectIntegrationsHarborServicePayloadBuilder projectName(final String projectName) {
        this.projectName = projectName;
        return this;
    }

    public GitLabProjectIntegrationsHarborServicePayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabProjectIntegrationsHarborServicePayloadBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabProjectIntegrationsHarborServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsHarborServicePayload build() {
        return new GitLabProjectIntegrationsHarborServicePayload(url, projectName, username, password, useInheritedSettings);
    }
}
