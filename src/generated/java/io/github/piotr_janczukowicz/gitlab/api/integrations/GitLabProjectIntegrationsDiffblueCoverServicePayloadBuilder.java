package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsDiffblueCoverServicePayloadBuilder {

    private String diffblueLicenseKey;
    private String diffblueAccessTokenName;
    private String diffblueAccessTokenSecret;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsDiffblueCoverServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsDiffblueCoverServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsDiffblueCoverServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsDiffblueCoverServicePayloadBuilder builder(final GitLabProjectIntegrationsDiffblueCoverServicePayload from) {
        return new GitLabProjectIntegrationsDiffblueCoverServicePayloadBuilder()
                .diffblueLicenseKey(from.diffblueLicenseKey())
                .diffblueAccessTokenName(from.diffblueAccessTokenName())
                .diffblueAccessTokenSecret(from.diffblueAccessTokenSecret())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsDiffblueCoverServicePayloadBuilder diffblueLicenseKey(final String diffblueLicenseKey) {
        this.diffblueLicenseKey = diffblueLicenseKey;
        return this;
    }

    public GitLabProjectIntegrationsDiffblueCoverServicePayloadBuilder diffblueAccessTokenName(final String diffblueAccessTokenName) {
        this.diffblueAccessTokenName = diffblueAccessTokenName;
        return this;
    }

    public GitLabProjectIntegrationsDiffblueCoverServicePayloadBuilder diffblueAccessTokenSecret(final String diffblueAccessTokenSecret) {
        this.diffblueAccessTokenSecret = diffblueAccessTokenSecret;
        return this;
    }

    public GitLabProjectIntegrationsDiffblueCoverServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsDiffblueCoverServicePayload build() {
        return new GitLabProjectIntegrationsDiffblueCoverServicePayload(diffblueLicenseKey, diffblueAccessTokenName, diffblueAccessTokenSecret, useInheritedSettings);
    }
}
