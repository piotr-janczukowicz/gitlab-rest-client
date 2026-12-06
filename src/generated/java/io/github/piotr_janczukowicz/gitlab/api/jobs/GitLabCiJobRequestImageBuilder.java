package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCiJobRequestImageBuilder {

    private String name;
    private String entrypoint;
    private List<GitLabCiJobRequestPort> ports;
    private String executorOpts;
    private String pullPolicy;

    private GitLabCiJobRequestImageBuilder() {}

    public static GitLabCiJobRequestImageBuilder builder() {
        return new GitLabCiJobRequestImageBuilder();
    }

    public static GitLabCiJobRequestImageBuilder builder(final GitLabCiJobRequestImage from) {
        return new GitLabCiJobRequestImageBuilder()
                .name(from.name())
                .entrypoint(from.entrypoint())
                .ports(from.ports())
                .executorOpts(from.executorOpts())
                .pullPolicy(from.pullPolicy());
    }

    public GitLabCiJobRequestImageBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiJobRequestImageBuilder entrypoint(final String entrypoint) {
        this.entrypoint = entrypoint;
        return this;
    }

    public GitLabCiJobRequestImageBuilder ports(final List<GitLabCiJobRequestPort> ports) {
        this.ports = ports;
        return this;
    }

    public GitLabCiJobRequestImageBuilder executorOpts(final String executorOpts) {
        this.executorOpts = executorOpts;
        return this;
    }

    public GitLabCiJobRequestImageBuilder pullPolicy(final String pullPolicy) {
        this.pullPolicy = pullPolicy;
        return this;
    }

    public GitLabCiJobRequestImage build() {
        return new GitLabCiJobRequestImage(name, entrypoint, ports, executorOpts, pullPolicy);
    }
}
