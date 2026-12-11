package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupCreateDebianDistributionPayloadBuilder {

    private String codename;
    private String suite;
    private String origin;
    private String label;
    private String version;
    private String description;
    private Integer validTimeDurationSeconds;
    private List<String> components;
    private List<String> architectures;

    private GitLabGroupCreateDebianDistributionPayloadBuilder() {}

    public static GitLabGroupCreateDebianDistributionPayloadBuilder builder() {
        return new GitLabGroupCreateDebianDistributionPayloadBuilder();
    }

    public static GitLabGroupCreateDebianDistributionPayloadBuilder builder(final GitLabGroupCreateDebianDistributionPayload from) {
        return new GitLabGroupCreateDebianDistributionPayloadBuilder()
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

    public GitLabGroupCreateDebianDistributionPayloadBuilder codename(final String codename) {
        this.codename = codename;
        return this;
    }

    public GitLabGroupCreateDebianDistributionPayloadBuilder suite(final String suite) {
        this.suite = suite;
        return this;
    }

    public GitLabGroupCreateDebianDistributionPayloadBuilder origin(final String origin) {
        this.origin = origin;
        return this;
    }

    public GitLabGroupCreateDebianDistributionPayloadBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitLabGroupCreateDebianDistributionPayloadBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabGroupCreateDebianDistributionPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupCreateDebianDistributionPayloadBuilder validTimeDurationSeconds(final Integer validTimeDurationSeconds) {
        this.validTimeDurationSeconds = validTimeDurationSeconds;
        return this;
    }

    public GitLabGroupCreateDebianDistributionPayloadBuilder components(final List<String> components) {
        this.components = components;
        return this;
    }

    public GitLabGroupCreateDebianDistributionPayloadBuilder architectures(final List<String> architectures) {
        this.architectures = architectures;
        return this;
    }

    public GitLabGroupCreateDebianDistributionPayload build() {
        return new GitLabGroupCreateDebianDistributionPayload(codename, suite, origin, label, version, description, validTimeDurationSeconds, components, architectures);
    }
}
