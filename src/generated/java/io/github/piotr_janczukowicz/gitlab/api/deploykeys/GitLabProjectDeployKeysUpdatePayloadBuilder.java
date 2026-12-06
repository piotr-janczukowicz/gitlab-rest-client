package io.github.piotr_janczukowicz.gitlab.api.deploykeys;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDeployKeysUpdatePayloadBuilder {

    private String title;
    private Boolean canPush;

    private GitLabProjectDeployKeysUpdatePayloadBuilder() {}

    public static GitLabProjectDeployKeysUpdatePayloadBuilder builder() {
        return new GitLabProjectDeployKeysUpdatePayloadBuilder();
    }

    public static GitLabProjectDeployKeysUpdatePayloadBuilder builder(final GitLabProjectDeployKeysUpdatePayload from) {
        return new GitLabProjectDeployKeysUpdatePayloadBuilder()
                .title(from.title())
                .canPush(from.canPush());
    }

    public GitLabProjectDeployKeysUpdatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabProjectDeployKeysUpdatePayloadBuilder canPush(final Boolean canPush) {
        this.canPush = canPush;
        return this;
    }

    public GitLabProjectDeployKeysUpdatePayload build() {
        return new GitLabProjectDeployKeysUpdatePayload(title, canPush);
    }
}
