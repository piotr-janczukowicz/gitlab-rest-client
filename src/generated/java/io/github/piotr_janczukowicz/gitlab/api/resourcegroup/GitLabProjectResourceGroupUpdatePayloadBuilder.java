package io.github.piotr_janczukowicz.gitlab.api.resourcegroup;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectResourceGroupUpdatePayloadBuilder {

    private GitLabProjectResourceGroupUpdateProcessMode processMode;

    private GitLabProjectResourceGroupUpdatePayloadBuilder() {}

    public static GitLabProjectResourceGroupUpdatePayloadBuilder builder() {
        return new GitLabProjectResourceGroupUpdatePayloadBuilder();
    }

    public static GitLabProjectResourceGroupUpdatePayloadBuilder builder(final GitLabProjectResourceGroupUpdatePayload from) {
        return new GitLabProjectResourceGroupUpdatePayloadBuilder()
                .processMode(from.processMode());
    }

    public GitLabProjectResourceGroupUpdatePayloadBuilder processMode(final GitLabProjectResourceGroupUpdateProcessMode processMode) {
        this.processMode = processMode;
        return this;
    }

    public GitLabProjectResourceGroupUpdatePayload build() {
        return new GitLabProjectResourceGroupUpdatePayload(processMode);
    }
}
