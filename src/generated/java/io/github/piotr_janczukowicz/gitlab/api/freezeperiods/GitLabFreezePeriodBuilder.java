package io.github.piotr_janczukowicz.gitlab.api.freezeperiods;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabFreezePeriodBuilder {

    private Long id;
    private String freezeStart;
    private String freezeEnd;
    private String cronTimezone;
    private Instant createdAt;
    private Instant updatedAt;

    private GitLabFreezePeriodBuilder() {}

    public static GitLabFreezePeriodBuilder builder() {
        return new GitLabFreezePeriodBuilder();
    }

    public static GitLabFreezePeriodBuilder builder(final GitLabFreezePeriod from) {
        return new GitLabFreezePeriodBuilder()
                .id(from.id())
                .freezeStart(from.freezeStart())
                .freezeEnd(from.freezeEnd())
                .cronTimezone(from.cronTimezone())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitLabFreezePeriodBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabFreezePeriodBuilder freezeStart(final String freezeStart) {
        this.freezeStart = freezeStart;
        return this;
    }

    public GitLabFreezePeriodBuilder freezeEnd(final String freezeEnd) {
        this.freezeEnd = freezeEnd;
        return this;
    }

    public GitLabFreezePeriodBuilder cronTimezone(final String cronTimezone) {
        this.cronTimezone = cronTimezone;
        return this;
    }

    public GitLabFreezePeriodBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabFreezePeriodBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabFreezePeriod build() {
        return new GitLabFreezePeriod(id, freezeStart, freezeEnd, cronTimezone, createdAt, updatedAt);
    }
}
