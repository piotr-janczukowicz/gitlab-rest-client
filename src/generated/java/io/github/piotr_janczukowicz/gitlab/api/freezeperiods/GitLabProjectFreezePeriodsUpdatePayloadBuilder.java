package io.github.piotr_janczukowicz.gitlab.api.freezeperiods;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectFreezePeriodsUpdatePayloadBuilder {

    private String freezeStart;
    private String freezeEnd;
    private String cronTimezone;

    private GitLabProjectFreezePeriodsUpdatePayloadBuilder() {}

    public static GitLabProjectFreezePeriodsUpdatePayloadBuilder builder() {
        return new GitLabProjectFreezePeriodsUpdatePayloadBuilder();
    }

    public static GitLabProjectFreezePeriodsUpdatePayloadBuilder builder(final GitLabProjectFreezePeriodsUpdatePayload from) {
        return new GitLabProjectFreezePeriodsUpdatePayloadBuilder()
                .freezeStart(from.freezeStart())
                .freezeEnd(from.freezeEnd())
                .cronTimezone(from.cronTimezone());
    }

    public GitLabProjectFreezePeriodsUpdatePayloadBuilder freezeStart(final String freezeStart) {
        this.freezeStart = freezeStart;
        return this;
    }

    public GitLabProjectFreezePeriodsUpdatePayloadBuilder freezeEnd(final String freezeEnd) {
        this.freezeEnd = freezeEnd;
        return this;
    }

    public GitLabProjectFreezePeriodsUpdatePayloadBuilder cronTimezone(final String cronTimezone) {
        this.cronTimezone = cronTimezone;
        return this;
    }

    public GitLabProjectFreezePeriodsUpdatePayload build() {
        return new GitLabProjectFreezePeriodsUpdatePayload(freezeStart, freezeEnd, cronTimezone);
    }
}
