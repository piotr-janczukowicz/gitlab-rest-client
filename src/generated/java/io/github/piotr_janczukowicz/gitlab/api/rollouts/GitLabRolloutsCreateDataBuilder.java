package io.github.piotr_janczukowicz.gitlab.api.rollouts;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabRolloutsCreateDataBuilder {

    private List<Integer> position;
    private String stageName;
    private String environment;
    private String stepType;
    private String service;
    private String error;
    private String reason;
    private String reply;

    private GitLabRolloutsCreateDataBuilder() {}

    public static GitLabRolloutsCreateDataBuilder builder() {
        return new GitLabRolloutsCreateDataBuilder();
    }

    public static GitLabRolloutsCreateDataBuilder builder(final GitLabRolloutsCreateData from) {
        return new GitLabRolloutsCreateDataBuilder()
                .position(from.position())
                .stageName(from.stageName())
                .environment(from.environment())
                .stepType(from.stepType())
                .service(from.service())
                .error(from.error())
                .reason(from.reason())
                .reply(from.reply());
    }

    public GitLabRolloutsCreateDataBuilder position(final List<Integer> position) {
        this.position = position;
        return this;
    }

    public GitLabRolloutsCreateDataBuilder stageName(final String stageName) {
        this.stageName = stageName;
        return this;
    }

    public GitLabRolloutsCreateDataBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitLabRolloutsCreateDataBuilder stepType(final String stepType) {
        this.stepType = stepType;
        return this;
    }

    public GitLabRolloutsCreateDataBuilder service(final String service) {
        this.service = service;
        return this;
    }

    public GitLabRolloutsCreateDataBuilder error(final String error) {
        this.error = error;
        return this;
    }

    public GitLabRolloutsCreateDataBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitLabRolloutsCreateDataBuilder reply(final String reply) {
        this.reply = reply;
        return this;
    }

    public GitLabRolloutsCreateData build() {
        return new GitLabRolloutsCreateData(position, stageName, environment, stepType, service, error, reason, reply);
    }
}
