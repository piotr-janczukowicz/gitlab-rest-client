package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabCiPipelineScheduleBuilder {

    private Long id;
    private String description;
    private String ref;
    private String cron;
    private String cronTimezone;
    private Instant nextRunAt;
    private Boolean active;
    private Instant createdAt;
    private Instant updatedAt;
    private GitLabUserBasic owner;
    private List<GitLabCiInput> inputs;

    private GitLabCiPipelineScheduleBuilder() {}

    public static GitLabCiPipelineScheduleBuilder builder() {
        return new GitLabCiPipelineScheduleBuilder();
    }

    public static GitLabCiPipelineScheduleBuilder builder(final GitLabCiPipelineSchedule from) {
        return new GitLabCiPipelineScheduleBuilder()
                .id(from.id())
                .description(from.description())
                .ref(from.ref())
                .cron(from.cron())
                .cronTimezone(from.cronTimezone())
                .nextRunAt(from.nextRunAt())
                .active(from.active())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .owner(from.owner())
                .inputs(from.inputs());
    }

    public GitLabCiPipelineScheduleBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiPipelineScheduleBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCiPipelineScheduleBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabCiPipelineScheduleBuilder cron(final String cron) {
        this.cron = cron;
        return this;
    }

    public GitLabCiPipelineScheduleBuilder cronTimezone(final String cronTimezone) {
        this.cronTimezone = cronTimezone;
        return this;
    }

    public GitLabCiPipelineScheduleBuilder nextRunAt(final Instant nextRunAt) {
        this.nextRunAt = nextRunAt;
        return this;
    }

    public GitLabCiPipelineScheduleBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabCiPipelineScheduleBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCiPipelineScheduleBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabCiPipelineScheduleBuilder owner(final GitLabUserBasic owner) {
        this.owner = owner;
        return this;
    }

    public GitLabCiPipelineScheduleBuilder inputs(final List<GitLabCiInput> inputs) {
        this.inputs = inputs;
        return this;
    }

    public GitLabCiPipelineSchedule build() {
        return new GitLabCiPipelineSchedule(id, description, ref, cron, cronTimezone, nextRunAt, active, createdAt, updatedAt, owner, inputs);
    }
}
