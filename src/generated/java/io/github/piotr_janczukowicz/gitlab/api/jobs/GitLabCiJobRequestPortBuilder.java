package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiJobRequestPortBuilder {

    private Integer number;
    private String protocol;
    private String name;

    private GitLabCiJobRequestPortBuilder() {}

    public static GitLabCiJobRequestPortBuilder builder() {
        return new GitLabCiJobRequestPortBuilder();
    }

    public static GitLabCiJobRequestPortBuilder builder(final GitLabCiJobRequestPort from) {
        return new GitLabCiJobRequestPortBuilder()
                .number(from.number())
                .protocol(from.protocol())
                .name(from.name());
    }

    public GitLabCiJobRequestPortBuilder number(final Integer number) {
        this.number = number;
        return this;
    }

    public GitLabCiJobRequestPortBuilder protocol(final String protocol) {
        this.protocol = protocol;
        return this;
    }

    public GitLabCiJobRequestPortBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiJobRequestPort build() {
        return new GitLabCiJobRequestPort(number, protocol, name);
    }
}
