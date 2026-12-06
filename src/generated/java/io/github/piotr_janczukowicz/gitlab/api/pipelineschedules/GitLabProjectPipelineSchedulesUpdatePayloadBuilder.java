package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectPipelineSchedulesUpdatePayloadBuilder {

    private String description;
    private String ref;
    private String cron;
    private String cronTimezone;
    private Boolean active;
    private List<GitLabProjectPipelineSchedulesUpdateInput> inputs;

    private GitLabProjectPipelineSchedulesUpdatePayloadBuilder() {}

    public static GitLabProjectPipelineSchedulesUpdatePayloadBuilder builder() {
        return new GitLabProjectPipelineSchedulesUpdatePayloadBuilder();
    }

    public static GitLabProjectPipelineSchedulesUpdatePayloadBuilder builder(final GitLabProjectPipelineSchedulesUpdatePayload from) {
        return new GitLabProjectPipelineSchedulesUpdatePayloadBuilder()
                .description(from.description())
                .ref(from.ref())
                .cron(from.cron())
                .cronTimezone(from.cronTimezone())
                .active(from.active())
                .inputs(from.inputs());
    }

    public GitLabProjectPipelineSchedulesUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectPipelineSchedulesUpdatePayloadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectPipelineSchedulesUpdatePayloadBuilder cron(final String cron) {
        this.cron = cron;
        return this;
    }

    public GitLabProjectPipelineSchedulesUpdatePayloadBuilder cronTimezone(final String cronTimezone) {
        this.cronTimezone = cronTimezone;
        return this;
    }

    public GitLabProjectPipelineSchedulesUpdatePayloadBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabProjectPipelineSchedulesUpdatePayloadBuilder inputs(final List<GitLabProjectPipelineSchedulesUpdateInput> inputs) {
        this.inputs = inputs;
        return this;
    }

    public GitLabProjectPipelineSchedulesUpdatePayload build() {
        return new GitLabProjectPipelineSchedulesUpdatePayload(description, ref, cron, cronTimezone, active, inputs);
    }
}
