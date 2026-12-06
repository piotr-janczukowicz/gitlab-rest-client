package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCiJobRequestStepBuilder {

    private String name;
    private List<String> script;
    private Integer timeout;
    private String when;
    private Boolean allowFailure;

    private GitLabCiJobRequestStepBuilder() {}

    public static GitLabCiJobRequestStepBuilder builder() {
        return new GitLabCiJobRequestStepBuilder();
    }

    public static GitLabCiJobRequestStepBuilder builder(final GitLabCiJobRequestStep from) {
        return new GitLabCiJobRequestStepBuilder()
                .name(from.name())
                .script(from.script())
                .timeout(from.timeout())
                .when(from.when())
                .allowFailure(from.allowFailure());
    }

    public GitLabCiJobRequestStepBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiJobRequestStepBuilder script(final List<String> script) {
        this.script = script;
        return this;
    }

    public GitLabCiJobRequestStepBuilder timeout(final Integer timeout) {
        this.timeout = timeout;
        return this;
    }

    public GitLabCiJobRequestStepBuilder when(final String when) {
        this.when = when;
        return this;
    }

    public GitLabCiJobRequestStepBuilder allowFailure(final Boolean allowFailure) {
        this.allowFailure = allowFailure;
        return this;
    }

    public GitLabCiJobRequestStep build() {
        return new GitLabCiJobRequestStep(name, script, timeout, when, allowFailure);
    }
}
