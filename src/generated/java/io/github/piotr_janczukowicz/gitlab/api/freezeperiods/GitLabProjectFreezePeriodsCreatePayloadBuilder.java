package io.github.piotr_janczukowicz.gitlab.api.freezeperiods;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectFreezePeriodsCreatePayloadBuilder {

    private String freezeStart;
    private String freezeEnd;
    private String cronTimezone;

    private GitLabProjectFreezePeriodsCreatePayloadBuilder() {}

    public static GitLabProjectFreezePeriodsCreatePayloadBuilder builder() {
        return new GitLabProjectFreezePeriodsCreatePayloadBuilder();
    }

    public static GitLabProjectFreezePeriodsCreatePayloadBuilder builder(final GitLabProjectFreezePeriodsCreatePayload from) {
        return new GitLabProjectFreezePeriodsCreatePayloadBuilder()
                .freezeStart(from.freezeStart())
                .freezeEnd(from.freezeEnd())
                .cronTimezone(from.cronTimezone());
    }

    public GitLabProjectFreezePeriodsCreatePayloadBuilder freezeStart(final String freezeStart) {
        this.freezeStart = freezeStart;
        return this;
    }

    public GitLabProjectFreezePeriodsCreatePayloadBuilder freezeEnd(final String freezeEnd) {
        this.freezeEnd = freezeEnd;
        return this;
    }

    public GitLabProjectFreezePeriodsCreatePayloadBuilder cronTimezone(final String cronTimezone) {
        this.cronTimezone = cronTimezone;
        return this;
    }

    public GitLabProjectFreezePeriodsCreatePayload build() {
        return new GitLabProjectFreezePeriodsCreatePayload(freezeStart, freezeEnd, cronTimezone);
    }
}
