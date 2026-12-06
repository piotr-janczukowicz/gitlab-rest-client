package io.github.piotr_janczukowicz.gitlab.api.errortracking;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectErrorTrackingPatchPayloadBuilder {

    private boolean active;
    private Boolean integrated;

    private GitLabProjectErrorTrackingPatchPayloadBuilder() {}

    public static GitLabProjectErrorTrackingPatchPayloadBuilder builder() {
        return new GitLabProjectErrorTrackingPatchPayloadBuilder();
    }

    public static GitLabProjectErrorTrackingPatchPayloadBuilder builder(final GitLabProjectErrorTrackingPatchPayload from) {
        return new GitLabProjectErrorTrackingPatchPayloadBuilder()
                .active(from.active())
                .integrated(from.integrated());
    }

    public GitLabProjectErrorTrackingPatchPayloadBuilder active(final boolean active) {
        this.active = active;
        return this;
    }

    public GitLabProjectErrorTrackingPatchPayloadBuilder integrated(final Boolean integrated) {
        this.integrated = integrated;
        return this;
    }

    public GitLabProjectErrorTrackingPatchPayload build() {
        return new GitLabProjectErrorTrackingPatchPayload(active, integrated);
    }
}
