package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupDeleteDebianDistributionFilterBuilder {

    private String suite;
    private String origin;
    private String label;
    private String version;
    private String description;
    private Integer validTimeDurationSeconds;
    private List<String> components;
    private List<String> architectures;

    private GitLabGroupDeleteDebianDistributionFilterBuilder() {}

    public static GitLabGroupDeleteDebianDistributionFilterBuilder builder() {
        return new GitLabGroupDeleteDebianDistributionFilterBuilder();
    }

    public static GitLabGroupDeleteDebianDistributionFilterBuilder builder(final GitLabGroupDeleteDebianDistributionFilter from) {
        return new GitLabGroupDeleteDebianDistributionFilterBuilder()
                .suite(from.suite())
                .origin(from.origin())
                .label(from.label())
                .version(from.version())
                .description(from.description())
                .validTimeDurationSeconds(from.validTimeDurationSeconds())
                .components(from.components())
                .architectures(from.architectures());
    }

    public GitLabGroupDeleteDebianDistributionFilterBuilder suite(final String suite) {
        this.suite = suite;
        return this;
    }

    public GitLabGroupDeleteDebianDistributionFilterBuilder origin(final String origin) {
        this.origin = origin;
        return this;
    }

    public GitLabGroupDeleteDebianDistributionFilterBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitLabGroupDeleteDebianDistributionFilterBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabGroupDeleteDebianDistributionFilterBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupDeleteDebianDistributionFilterBuilder validTimeDurationSeconds(final Integer validTimeDurationSeconds) {
        this.validTimeDurationSeconds = validTimeDurationSeconds;
        return this;
    }

    public GitLabGroupDeleteDebianDistributionFilterBuilder components(final List<String> components) {
        this.components = components;
        return this;
    }

    public GitLabGroupDeleteDebianDistributionFilterBuilder architectures(final List<String> architectures) {
        this.architectures = architectures;
        return this;
    }

    public GitLabGroupDeleteDebianDistributionFilter build() {
        return new GitLabGroupDeleteDebianDistributionFilter(suite, origin, label, version, description, validTimeDurationSeconds, components, architectures);
    }
}
