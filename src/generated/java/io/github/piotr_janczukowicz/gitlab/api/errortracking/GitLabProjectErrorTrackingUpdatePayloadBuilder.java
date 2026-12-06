package io.github.piotr_janczukowicz.gitlab.api.errortracking;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectErrorTrackingUpdatePayloadBuilder {

    private boolean active;
    private boolean integrated;

    private GitLabProjectErrorTrackingUpdatePayloadBuilder() {}

    public static GitLabProjectErrorTrackingUpdatePayloadBuilder builder() {
        return new GitLabProjectErrorTrackingUpdatePayloadBuilder();
    }

    public static GitLabProjectErrorTrackingUpdatePayloadBuilder builder(final GitLabProjectErrorTrackingUpdatePayload from) {
        return new GitLabProjectErrorTrackingUpdatePayloadBuilder()
                .active(from.active())
                .integrated(from.integrated());
    }

    public GitLabProjectErrorTrackingUpdatePayloadBuilder active(final boolean active) {
        this.active = active;
        return this;
    }

    public GitLabProjectErrorTrackingUpdatePayloadBuilder integrated(final boolean integrated) {
        this.integrated = integrated;
        return this;
    }

    public GitLabProjectErrorTrackingUpdatePayload build() {
        return new GitLabProjectErrorTrackingUpdatePayload(active, integrated);
    }
}
