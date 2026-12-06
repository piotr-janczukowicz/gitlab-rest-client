package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiPipelineBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiVariable;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabCiPipelineScheduleDetailsBuilder {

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
    private GitLabCiPipelineBasic lastPipeline;
    private List<GitLabCiVariable> variables;

    private GitLabCiPipelineScheduleDetailsBuilder() {}

    public static GitLabCiPipelineScheduleDetailsBuilder builder() {
        return new GitLabCiPipelineScheduleDetailsBuilder();
    }

    public static GitLabCiPipelineScheduleDetailsBuilder builder(final GitLabCiPipelineScheduleDetails from) {
        return new GitLabCiPipelineScheduleDetailsBuilder()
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
                .inputs(from.inputs())
                .lastPipeline(from.lastPipeline())
                .variables(from.variables());
    }

    public GitLabCiPipelineScheduleDetailsBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiPipelineScheduleDetailsBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCiPipelineScheduleDetailsBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabCiPipelineScheduleDetailsBuilder cron(final String cron) {
        this.cron = cron;
        return this;
    }

    public GitLabCiPipelineScheduleDetailsBuilder cronTimezone(final String cronTimezone) {
        this.cronTimezone = cronTimezone;
        return this;
    }

    public GitLabCiPipelineScheduleDetailsBuilder nextRunAt(final Instant nextRunAt) {
        this.nextRunAt = nextRunAt;
        return this;
    }

    public GitLabCiPipelineScheduleDetailsBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabCiPipelineScheduleDetailsBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCiPipelineScheduleDetailsBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabCiPipelineScheduleDetailsBuilder owner(final GitLabUserBasic owner) {
        this.owner = owner;
        return this;
    }

    public GitLabCiPipelineScheduleDetailsBuilder inputs(final List<GitLabCiInput> inputs) {
        this.inputs = inputs;
        return this;
    }

    public GitLabCiPipelineScheduleDetailsBuilder lastPipeline(final GitLabCiPipelineBasic lastPipeline) {
        this.lastPipeline = lastPipeline;
        return this;
    }

    public GitLabCiPipelineScheduleDetailsBuilder variables(final List<GitLabCiVariable> variables) {
        this.variables = variables;
        return this;
    }

    public GitLabCiPipelineScheduleDetails build() {
        return new GitLabCiPipelineScheduleDetails(id, description, ref, cron, cronTimezone, nextRunAt, active, createdAt, updatedAt, owner, inputs, lastPipeline, variables);
    }
}
