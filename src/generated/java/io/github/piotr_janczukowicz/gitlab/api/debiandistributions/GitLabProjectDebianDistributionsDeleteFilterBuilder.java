package io.github.piotr_janczukowicz.gitlab.api.debiandistributions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectDebianDistributionsDeleteFilterBuilder {

    private String suite;
    private String origin;
    private String label;
    private String version;
    private String description;
    private Integer validTimeDurationSeconds;
    private List<String> components;
    private List<String> architectures;

    private GitLabProjectDebianDistributionsDeleteFilterBuilder() {}

    public static GitLabProjectDebianDistributionsDeleteFilterBuilder builder() {
        return new GitLabProjectDebianDistributionsDeleteFilterBuilder();
    }

    public static GitLabProjectDebianDistributionsDeleteFilterBuilder builder(final GitLabProjectDebianDistributionsDeleteFilter from) {
        return new GitLabProjectDebianDistributionsDeleteFilterBuilder()
                .suite(from.suite())
                .origin(from.origin())
                .label(from.label())
                .version(from.version())
                .description(from.description())
                .validTimeDurationSeconds(from.validTimeDurationSeconds())
                .components(from.components())
                .architectures(from.architectures());
    }

    public GitLabProjectDebianDistributionsDeleteFilterBuilder suite(final String suite) {
        this.suite = suite;
        return this;
    }

    public GitLabProjectDebianDistributionsDeleteFilterBuilder origin(final String origin) {
        this.origin = origin;
        return this;
    }

    public GitLabProjectDebianDistributionsDeleteFilterBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitLabProjectDebianDistributionsDeleteFilterBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabProjectDebianDistributionsDeleteFilterBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectDebianDistributionsDeleteFilterBuilder validTimeDurationSeconds(final Integer validTimeDurationSeconds) {
        this.validTimeDurationSeconds = validTimeDurationSeconds;
        return this;
    }

    public GitLabProjectDebianDistributionsDeleteFilterBuilder components(final List<String> components) {
        this.components = components;
        return this;
    }

    public GitLabProjectDebianDistributionsDeleteFilterBuilder architectures(final List<String> architectures) {
        this.architectures = architectures;
        return this;
    }

    public GitLabProjectDebianDistributionsDeleteFilter build() {
        return new GitLabProjectDebianDistributionsDeleteFilter(suite, origin, label, version, description, validTimeDurationSeconds, components, architectures);
    }
}
