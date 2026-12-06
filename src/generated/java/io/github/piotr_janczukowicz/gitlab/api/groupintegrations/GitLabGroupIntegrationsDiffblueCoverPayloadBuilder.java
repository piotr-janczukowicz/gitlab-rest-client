package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsDiffblueCoverPayloadBuilder {

    private String diffblueLicenseKey;
    private String diffblueAccessTokenName;
    private String diffblueAccessTokenSecret;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsDiffblueCoverPayloadBuilder() {}

    public static GitLabGroupIntegrationsDiffblueCoverPayloadBuilder builder() {
        return new GitLabGroupIntegrationsDiffblueCoverPayloadBuilder();
    }

    public static GitLabGroupIntegrationsDiffblueCoverPayloadBuilder builder(final GitLabGroupIntegrationsDiffblueCoverPayload from) {
        return new GitLabGroupIntegrationsDiffblueCoverPayloadBuilder()
                .diffblueLicenseKey(from.diffblueLicenseKey())
                .diffblueAccessTokenName(from.diffblueAccessTokenName())
                .diffblueAccessTokenSecret(from.diffblueAccessTokenSecret())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsDiffblueCoverPayloadBuilder diffblueLicenseKey(final String diffblueLicenseKey) {
        this.diffblueLicenseKey = diffblueLicenseKey;
        return this;
    }

    public GitLabGroupIntegrationsDiffblueCoverPayloadBuilder diffblueAccessTokenName(final String diffblueAccessTokenName) {
        this.diffblueAccessTokenName = diffblueAccessTokenName;
        return this;
    }

    public GitLabGroupIntegrationsDiffblueCoverPayloadBuilder diffblueAccessTokenSecret(final String diffblueAccessTokenSecret) {
        this.diffblueAccessTokenSecret = diffblueAccessTokenSecret;
        return this;
    }

    public GitLabGroupIntegrationsDiffblueCoverPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsDiffblueCoverPayload build() {
        return new GitLabGroupIntegrationsDiffblueCoverPayload(diffblueLicenseKey, diffblueAccessTokenName, diffblueAccessTokenSecret, useInheritedSettings);
    }
}
