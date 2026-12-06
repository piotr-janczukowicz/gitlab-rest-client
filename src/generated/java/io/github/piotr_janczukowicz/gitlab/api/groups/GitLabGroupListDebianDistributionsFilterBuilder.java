package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupListDebianDistributionsFilterBuilder {

    private String codename;
    private String suite;
    private String origin;
    private String label;
    private String version;
    private String description;
    private Integer validTimeDurationSeconds;
    private List<String> components;
    private List<String> architectures;

    private GitLabGroupListDebianDistributionsFilterBuilder() {}

    public static GitLabGroupListDebianDistributionsFilterBuilder builder() {
        return new GitLabGroupListDebianDistributionsFilterBuilder();
    }

    public static GitLabGroupListDebianDistributionsFilterBuilder builder(final GitLabGroupListDebianDistributionsFilter from) {
        return new GitLabGroupListDebianDistributionsFilterBuilder()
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

    public GitLabGroupListDebianDistributionsFilterBuilder codename(final String codename) {
        this.codename = codename;
        return this;
    }

    public GitLabGroupListDebianDistributionsFilterBuilder suite(final String suite) {
        this.suite = suite;
        return this;
    }

    public GitLabGroupListDebianDistributionsFilterBuilder origin(final String origin) {
        this.origin = origin;
        return this;
    }

    public GitLabGroupListDebianDistributionsFilterBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitLabGroupListDebianDistributionsFilterBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabGroupListDebianDistributionsFilterBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupListDebianDistributionsFilterBuilder validTimeDurationSeconds(final Integer validTimeDurationSeconds) {
        this.validTimeDurationSeconds = validTimeDurationSeconds;
        return this;
    }

    public GitLabGroupListDebianDistributionsFilterBuilder components(final List<String> components) {
        this.components = components;
        return this;
    }

    public GitLabGroupListDebianDistributionsFilterBuilder architectures(final List<String> architectures) {
        this.architectures = architectures;
        return this;
    }

    public GitLabGroupListDebianDistributionsFilter build() {
        return new GitLabGroupListDebianDistributionsFilter(codename, suite, origin, label, version, description, validTimeDurationSeconds, components, architectures);
    }
}
