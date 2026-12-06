package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceFeatureFlagsCreatePayloadBuilder {

    private GitLabInstanceFeatureFlagsCreateValue value;
    private GitLabInstanceFeatureFlagsCreateKey key;
    private String featureGroup;
    private String user;
    private String group;
    private String namespace;
    private String project;
    private String organization;
    private String repository;
    private String runner;
    private String endpoint;
    private Boolean force;

    private GitLabInstanceFeatureFlagsCreatePayloadBuilder() {}

    public static GitLabInstanceFeatureFlagsCreatePayloadBuilder builder() {
        return new GitLabInstanceFeatureFlagsCreatePayloadBuilder();
    }

    public static GitLabInstanceFeatureFlagsCreatePayloadBuilder builder(final GitLabInstanceFeatureFlagsCreatePayload from) {
        return new GitLabInstanceFeatureFlagsCreatePayloadBuilder()
                .value(from.value())
                .key(from.key())
                .featureGroup(from.featureGroup())
                .user(from.user())
                .group(from.group())
                .namespace(from.namespace())
                .project(from.project())
                .organization(from.organization())
                .repository(from.repository())
                .runner(from.runner())
                .endpoint(from.endpoint())
                .force(from.force());
    }

    public GitLabInstanceFeatureFlagsCreatePayloadBuilder value(final GitLabInstanceFeatureFlagsCreateValue value) {
        this.value = value;
        return this;
    }

    public GitLabInstanceFeatureFlagsCreatePayloadBuilder key(final GitLabInstanceFeatureFlagsCreateKey key) {
        this.key = key;
        return this;
    }

    public GitLabInstanceFeatureFlagsCreatePayloadBuilder featureGroup(final String featureGroup) {
        this.featureGroup = featureGroup;
        return this;
    }

    public GitLabInstanceFeatureFlagsCreatePayloadBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitLabInstanceFeatureFlagsCreatePayloadBuilder group(final String group) {
        this.group = group;
        return this;
    }

    public GitLabInstanceFeatureFlagsCreatePayloadBuilder namespace(final String namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitLabInstanceFeatureFlagsCreatePayloadBuilder project(final String project) {
        this.project = project;
        return this;
    }

    public GitLabInstanceFeatureFlagsCreatePayloadBuilder organization(final String organization) {
        this.organization = organization;
        return this;
    }

    public GitLabInstanceFeatureFlagsCreatePayloadBuilder repository(final String repository) {
        this.repository = repository;
        return this;
    }

    public GitLabInstanceFeatureFlagsCreatePayloadBuilder runner(final String runner) {
        this.runner = runner;
        return this;
    }

    public GitLabInstanceFeatureFlagsCreatePayloadBuilder endpoint(final String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public GitLabInstanceFeatureFlagsCreatePayloadBuilder force(final Boolean force) {
        this.force = force;
        return this;
    }

    public GitLabInstanceFeatureFlagsCreatePayload build() {
        return new GitLabInstanceFeatureFlagsCreatePayload(value, key, featureGroup, user, group, namespace, project, organization, repository, runner, endpoint, force);
    }
}
