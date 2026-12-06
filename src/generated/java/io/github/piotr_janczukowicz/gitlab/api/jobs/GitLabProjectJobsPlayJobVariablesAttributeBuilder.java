package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectJobsPlayJobVariablesAttributeBuilder {

    private String key;
    private String value;

    private GitLabProjectJobsPlayJobVariablesAttributeBuilder() {}

    public static GitLabProjectJobsPlayJobVariablesAttributeBuilder builder() {
        return new GitLabProjectJobsPlayJobVariablesAttributeBuilder();
    }

    public static GitLabProjectJobsPlayJobVariablesAttributeBuilder builder(final GitLabProjectJobsPlayJobVariablesAttribute from) {
        return new GitLabProjectJobsPlayJobVariablesAttributeBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitLabProjectJobsPlayJobVariablesAttributeBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabProjectJobsPlayJobVariablesAttributeBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectJobsPlayJobVariablesAttribute build() {
        return new GitLabProjectJobsPlayJobVariablesAttribute(key, value);
    }
}
