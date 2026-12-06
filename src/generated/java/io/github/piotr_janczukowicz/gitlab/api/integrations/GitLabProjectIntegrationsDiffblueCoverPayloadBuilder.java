package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsDiffblueCoverPayloadBuilder {

    private String diffblueLicenseKey;
    private String diffblueAccessTokenName;
    private String diffblueAccessTokenSecret;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsDiffblueCoverPayloadBuilder() {}

    public static GitLabProjectIntegrationsDiffblueCoverPayloadBuilder builder() {
        return new GitLabProjectIntegrationsDiffblueCoverPayloadBuilder();
    }

    public static GitLabProjectIntegrationsDiffblueCoverPayloadBuilder builder(final GitLabProjectIntegrationsDiffblueCoverPayload from) {
        return new GitLabProjectIntegrationsDiffblueCoverPayloadBuilder()
                .diffblueLicenseKey(from.diffblueLicenseKey())
                .diffblueAccessTokenName(from.diffblueAccessTokenName())
                .diffblueAccessTokenSecret(from.diffblueAccessTokenSecret())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsDiffblueCoverPayloadBuilder diffblueLicenseKey(final String diffblueLicenseKey) {
        this.diffblueLicenseKey = diffblueLicenseKey;
        return this;
    }

    public GitLabProjectIntegrationsDiffblueCoverPayloadBuilder diffblueAccessTokenName(final String diffblueAccessTokenName) {
        this.diffblueAccessTokenName = diffblueAccessTokenName;
        return this;
    }

    public GitLabProjectIntegrationsDiffblueCoverPayloadBuilder diffblueAccessTokenSecret(final String diffblueAccessTokenSecret) {
        this.diffblueAccessTokenSecret = diffblueAccessTokenSecret;
        return this;
    }

    public GitLabProjectIntegrationsDiffblueCoverPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsDiffblueCoverPayload build() {
        return new GitLabProjectIntegrationsDiffblueCoverPayload(diffblueLicenseKey, diffblueAccessTokenName, diffblueAccessTokenSecret, useInheritedSettings);
    }
}
