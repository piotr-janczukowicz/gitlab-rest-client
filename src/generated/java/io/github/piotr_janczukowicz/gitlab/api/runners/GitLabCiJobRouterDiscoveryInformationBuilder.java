package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiJobRouterDiscoveryInformationBuilder {

    private String serverUrl;

    private GitLabCiJobRouterDiscoveryInformationBuilder() {}

    public static GitLabCiJobRouterDiscoveryInformationBuilder builder() {
        return new GitLabCiJobRouterDiscoveryInformationBuilder();
    }

    public static GitLabCiJobRouterDiscoveryInformationBuilder builder(final GitLabCiJobRouterDiscoveryInformation from) {
        return new GitLabCiJobRouterDiscoveryInformationBuilder()
                .serverUrl(from.serverUrl());
    }

    public GitLabCiJobRouterDiscoveryInformationBuilder serverUrl(final String serverUrl) {
        this.serverUrl = serverUrl;
        return this;
    }

    public GitLabCiJobRouterDiscoveryInformation build() {
        return new GitLabCiJobRouterDiscoveryInformation(serverUrl);
    }
}
