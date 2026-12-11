package io.github.piotr_janczukowicz.gitlab.api.debiandistributions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectDebianDistributionsUpdatePayloadBuilder {

    private String suite;
    private String origin;
    private String label;
    private String version;
    private String description;
    private Integer validTimeDurationSeconds;
    private List<String> components;
    private List<String> architectures;

    private GitLabProjectDebianDistributionsUpdatePayloadBuilder() {}

    public static GitLabProjectDebianDistributionsUpdatePayloadBuilder builder() {
        return new GitLabProjectDebianDistributionsUpdatePayloadBuilder();
    }

    public static GitLabProjectDebianDistributionsUpdatePayloadBuilder builder(final GitLabProjectDebianDistributionsUpdatePayload from) {
        return new GitLabProjectDebianDistributionsUpdatePayloadBuilder()
                .suite(from.suite())
                .origin(from.origin())
                .label(from.label())
                .version(from.version())
                .description(from.description())
                .validTimeDurationSeconds(from.validTimeDurationSeconds())
                .components(from.components())
                .architectures(from.architectures());
    }

    public GitLabProjectDebianDistributionsUpdatePayloadBuilder suite(final String suite) {
        this.suite = suite;
        return this;
    }

    public GitLabProjectDebianDistributionsUpdatePayloadBuilder origin(final String origin) {
        this.origin = origin;
        return this;
    }

    public GitLabProjectDebianDistributionsUpdatePayloadBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitLabProjectDebianDistributionsUpdatePayloadBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabProjectDebianDistributionsUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectDebianDistributionsUpdatePayloadBuilder validTimeDurationSeconds(final Integer validTimeDurationSeconds) {
        this.validTimeDurationSeconds = validTimeDurationSeconds;
        return this;
    }

    public GitLabProjectDebianDistributionsUpdatePayloadBuilder components(final List<String> components) {
        this.components = components;
        return this;
    }

    public GitLabProjectDebianDistributionsUpdatePayloadBuilder architectures(final List<String> architectures) {
        this.architectures = architectures;
        return this;
    }

    public GitLabProjectDebianDistributionsUpdatePayload build() {
        return new GitLabProjectDebianDistributionsUpdatePayload(suite, origin, label, version, description, validTimeDurationSeconds, components, architectures);
    }
}
