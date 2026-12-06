package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsHarborPayloadBuilder {

    private String url;
    private String projectName;
    private String username;
    private String password;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsHarborPayloadBuilder() {}

    public static GitLabProjectIntegrationsHarborPayloadBuilder builder() {
        return new GitLabProjectIntegrationsHarborPayloadBuilder();
    }

    public static GitLabProjectIntegrationsHarborPayloadBuilder builder(final GitLabProjectIntegrationsHarborPayload from) {
        return new GitLabProjectIntegrationsHarborPayloadBuilder()
                .url(from.url())
                .projectName(from.projectName())
                .username(from.username())
                .password(from.password())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsHarborPayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabProjectIntegrationsHarborPayloadBuilder projectName(final String projectName) {
        this.projectName = projectName;
        return this;
    }

    public GitLabProjectIntegrationsHarborPayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabProjectIntegrationsHarborPayloadBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabProjectIntegrationsHarborPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsHarborPayload build() {
        return new GitLabProjectIntegrationsHarborPayload(url, projectName, username, password, useInheritedSettings);
    }
}
