package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabPackageDebianDistributionBuilder {

    private Long id;
    private String codename;
    private String suite;
    private String origin;
    private String label;
    private String version;
    private String description;
    private Integer validTimeDurationSeconds;
    private List<String> components;
    private List<String> architectures;

    private GitLabPackageDebianDistributionBuilder() {}

    public static GitLabPackageDebianDistributionBuilder builder() {
        return new GitLabPackageDebianDistributionBuilder();
    }

    public static GitLabPackageDebianDistributionBuilder builder(final GitLabPackageDebianDistribution from) {
        return new GitLabPackageDebianDistributionBuilder()
                .id(from.id())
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

    public GitLabPackageDebianDistributionBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabPackageDebianDistributionBuilder codename(final String codename) {
        this.codename = codename;
        return this;
    }

    public GitLabPackageDebianDistributionBuilder suite(final String suite) {
        this.suite = suite;
        return this;
    }

    public GitLabPackageDebianDistributionBuilder origin(final String origin) {
        this.origin = origin;
        return this;
    }

    public GitLabPackageDebianDistributionBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitLabPackageDebianDistributionBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabPackageDebianDistributionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabPackageDebianDistributionBuilder validTimeDurationSeconds(final Integer validTimeDurationSeconds) {
        this.validTimeDurationSeconds = validTimeDurationSeconds;
        return this;
    }

    public GitLabPackageDebianDistributionBuilder components(final List<String> components) {
        this.components = components;
        return this;
    }

    public GitLabPackageDebianDistributionBuilder architectures(final List<String> architectures) {
        this.architectures = architectures;
        return this;
    }

    public GitLabPackageDebianDistribution build() {
        return new GitLabPackageDebianDistribution(id, codename, suite, origin, label, version, description, validTimeDurationSeconds, components, architectures);
    }
}
