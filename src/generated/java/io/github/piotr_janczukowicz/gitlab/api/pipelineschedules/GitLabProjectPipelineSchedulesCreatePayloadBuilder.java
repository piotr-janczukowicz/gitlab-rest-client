package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectPipelineSchedulesCreatePayloadBuilder {

    private String description;
    private String ref;
    private String cron;
    private String cronTimezone;
    private Boolean active;
    private List<GitLabProjectPipelineSchedulesCreateInput> inputs;

    private GitLabProjectPipelineSchedulesCreatePayloadBuilder() {}

    public static GitLabProjectPipelineSchedulesCreatePayloadBuilder builder() {
        return new GitLabProjectPipelineSchedulesCreatePayloadBuilder();
    }

    public static GitLabProjectPipelineSchedulesCreatePayloadBuilder builder(final GitLabProjectPipelineSchedulesCreatePayload from) {
        return new GitLabProjectPipelineSchedulesCreatePayloadBuilder()
                .description(from.description())
                .ref(from.ref())
                .cron(from.cron())
                .cronTimezone(from.cronTimezone())
                .active(from.active())
                .inputs(from.inputs());
    }

    public GitLabProjectPipelineSchedulesCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectPipelineSchedulesCreatePayloadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectPipelineSchedulesCreatePayloadBuilder cron(final String cron) {
        this.cron = cron;
        return this;
    }

    public GitLabProjectPipelineSchedulesCreatePayloadBuilder cronTimezone(final String cronTimezone) {
        this.cronTimezone = cronTimezone;
        return this;
    }

    public GitLabProjectPipelineSchedulesCreatePayloadBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabProjectPipelineSchedulesCreatePayloadBuilder inputs(final List<GitLabProjectPipelineSchedulesCreateInput> inputs) {
        this.inputs = inputs;
        return this;
    }

    public GitLabProjectPipelineSchedulesCreatePayload build() {
        return new GitLabProjectPipelineSchedulesCreatePayload(description, ref, cron, cronTimezone, active, inputs);
    }
}
