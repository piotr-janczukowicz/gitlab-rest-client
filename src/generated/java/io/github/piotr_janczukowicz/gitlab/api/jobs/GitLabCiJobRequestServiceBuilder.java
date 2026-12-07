package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabCiJobRequestServiceBuilder {

    private String name;
    private List<String> entrypoint;
    private List<GitLabCiJobRequestPort> ports;
    private String executorOpts;
    private List<String> pullPolicy;
    private String alias;
    private List<String> command;
    private List<Map<String, Object>> variables;

    private GitLabCiJobRequestServiceBuilder() {}

    public static GitLabCiJobRequestServiceBuilder builder() {
        return new GitLabCiJobRequestServiceBuilder();
    }

    public static GitLabCiJobRequestServiceBuilder builder(final GitLabCiJobRequestService from) {
        return new GitLabCiJobRequestServiceBuilder()
                .name(from.name())
                .entrypoint(from.entrypoint())
                .ports(from.ports())
                .executorOpts(from.executorOpts())
                .pullPolicy(from.pullPolicy())
                .alias(from.alias())
                .command(from.command())
                .variables(from.variables());
    }

    public GitLabCiJobRequestServiceBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiJobRequestServiceBuilder entrypoint(final List<String> entrypoint) {
        this.entrypoint = entrypoint;
        return this;
    }

    public GitLabCiJobRequestServiceBuilder ports(final List<GitLabCiJobRequestPort> ports) {
        this.ports = ports;
        return this;
    }

    public GitLabCiJobRequestServiceBuilder executorOpts(final String executorOpts) {
        this.executorOpts = executorOpts;
        return this;
    }

    public GitLabCiJobRequestServiceBuilder pullPolicy(final List<String> pullPolicy) {
        this.pullPolicy = pullPolicy;
        return this;
    }

    public GitLabCiJobRequestServiceBuilder alias(final String alias) {
        this.alias = alias;
        return this;
    }

    public GitLabCiJobRequestServiceBuilder command(final List<String> command) {
        this.command = command;
        return this;
    }

    public GitLabCiJobRequestServiceBuilder variables(final List<Map<String, Object>> variables) {
        this.variables = variables;
        return this;
    }

    public GitLabCiJobRequestService build() {
        return new GitLabCiJobRequestService(name, entrypoint, ports, executorOpts, pullPolicy, alias, command, variables);
    }
}
