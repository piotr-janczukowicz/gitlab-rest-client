package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupUpdateDebianDistributionPayloadBuilder {

    private String suite;
    private String origin;
    private String label;
    private String version;
    private String description;
    private Integer validTimeDurationSeconds;
    private List<String> components;
    private List<String> architectures;

    private GitLabGroupUpdateDebianDistributionPayloadBuilder() {}

    public static GitLabGroupUpdateDebianDistributionPayloadBuilder builder() {
        return new GitLabGroupUpdateDebianDistributionPayloadBuilder();
    }

    public static GitLabGroupUpdateDebianDistributionPayloadBuilder builder(final GitLabGroupUpdateDebianDistributionPayload from) {
        return new GitLabGroupUpdateDebianDistributionPayloadBuilder()
                .suite(from.suite())
                .origin(from.origin())
                .label(from.label())
                .version(from.version())
                .description(from.description())
                .validTimeDurationSeconds(from.validTimeDurationSeconds())
                .components(from.components())
                .architectures(from.architectures());
    }

    public GitLabGroupUpdateDebianDistributionPayloadBuilder suite(final String suite) {
        this.suite = suite;
        return this;
    }

    public GitLabGroupUpdateDebianDistributionPayloadBuilder origin(final String origin) {
        this.origin = origin;
        return this;
    }

    public GitLabGroupUpdateDebianDistributionPayloadBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitLabGroupUpdateDebianDistributionPayloadBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabGroupUpdateDebianDistributionPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupUpdateDebianDistributionPayloadBuilder validTimeDurationSeconds(final Integer validTimeDurationSeconds) {
        this.validTimeDurationSeconds = validTimeDurationSeconds;
        return this;
    }

    public GitLabGroupUpdateDebianDistributionPayloadBuilder components(final List<String> components) {
        this.components = components;
        return this;
    }

    public GitLabGroupUpdateDebianDistributionPayloadBuilder architectures(final List<String> architectures) {
        this.architectures = architectures;
        return this;
    }

    public GitLabGroupUpdateDebianDistributionPayload build() {
        return new GitLabGroupUpdateDebianDistributionPayload(suite, origin, label, version, description, validTimeDurationSeconds, components, architectures);
    }
}
