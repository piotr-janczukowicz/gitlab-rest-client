package io.github.piotr_janczukowicz.gitlab.api.debiandistributions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectDebianDistributionsCreatePayloadBuilder {

    private String codename;
    private String suite;
    private String origin;
    private String label;
    private String version;
    private String description;
    private Integer validTimeDurationSeconds;
    private List<String> components;
    private List<String> architectures;

    private GitLabProjectDebianDistributionsCreatePayloadBuilder() {}

    public static GitLabProjectDebianDistributionsCreatePayloadBuilder builder() {
        return new GitLabProjectDebianDistributionsCreatePayloadBuilder();
    }

    public static GitLabProjectDebianDistributionsCreatePayloadBuilder builder(final GitLabProjectDebianDistributionsCreatePayload from) {
        return new GitLabProjectDebianDistributionsCreatePayloadBuilder()
                .codename(from.codename())
                .suite(from.suite())
                .origin(from.origin())
                .label(from.label())
                .version(from.version())
                .description(from.description())
                .validTimeDurationSeconds(from.validTimeDurationSeconds())
                .components(from.components())
                .architectures(from.architectures());
    }

    public GitLabProjectDebianDistributionsCreatePayloadBuilder codename(final String codename) {
        this.codename = codename;
        return this;
    }

    public GitLabProjectDebianDistributionsCreatePayloadBuilder suite(final String suite) {
        this.suite = suite;
        return this;
    }

    public GitLabProjectDebianDistributionsCreatePayloadBuilder origin(final String origin) {
        this.origin = origin;
        return this;
    }

    public GitLabProjectDebianDistributionsCreatePayloadBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitLabProjectDebianDistributionsCreatePayloadBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabProjectDebianDistributionsCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectDebianDistributionsCreatePayloadBuilder validTimeDurationSeconds(final Integer validTimeDurationSeconds) {
        this.validTimeDurationSeconds = validTimeDurationSeconds;
        return this;
    }

    public GitLabProjectDebianDistributionsCreatePayloadBuilder components(final List<String> components) {
        this.components = components;
        return this;
    }

    public GitLabProjectDebianDistributionsCreatePayloadBuilder architectures(final List<String> architectures) {
        this.architectures = architectures;
        return this;
    }

    public GitLabProjectDebianDistributionsCreatePayload build() {
        return new GitLabProjectDebianDistributionsCreatePayload(codename, suite, origin, label, version, description, validTimeDurationSeconds, components, architectures);
    }
}
