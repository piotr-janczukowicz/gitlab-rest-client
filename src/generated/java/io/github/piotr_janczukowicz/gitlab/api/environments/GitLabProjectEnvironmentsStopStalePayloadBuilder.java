package io.github.piotr_janczukowicz.gitlab.api.environments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectEnvironmentsStopStalePayloadBuilder {

    private Instant before;

    private GitLabProjectEnvironmentsStopStalePayloadBuilder() {}

    public static GitLabProjectEnvironmentsStopStalePayloadBuilder builder() {
        return new GitLabProjectEnvironmentsStopStalePayloadBuilder();
    }

    public static GitLabProjectEnvironmentsStopStalePayloadBuilder builder(final GitLabProjectEnvironmentsStopStalePayload from) {
        return new GitLabProjectEnvironmentsStopStalePayloadBuilder()
                .before(from.before());
    }

    public GitLabProjectEnvironmentsStopStalePayloadBuilder before(final Instant before) {
        this.before = before;
        return this;
    }

    public GitLabProjectEnvironmentsStopStalePayload build() {
        return new GitLabProjectEnvironmentsStopStalePayload(before);
    }
}
