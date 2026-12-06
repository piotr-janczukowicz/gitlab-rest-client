package io.github.piotr_janczukowicz.gitlab.api.debiandistributions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectDebianDistributionsListFilterBuilder {

    private String codename;
    private String suite;
    private String origin;
    private String label;
    private String version;
    private String description;
    private Integer validTimeDurationSeconds;
    private List<String> components;
    private List<String> architectures;

    private GitLabProjectDebianDistributionsListFilterBuilder() {}

    public static GitLabProjectDebianDistributionsListFilterBuilder builder() {
        return new GitLabProjectDebianDistributionsListFilterBuilder();
    }

    public static GitLabProjectDebianDistributionsListFilterBuilder builder(final GitLabProjectDebianDistributionsListFilter from) {
        return new GitLabProjectDebianDistributionsListFilterBuilder()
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

    public GitLabProjectDebianDistributionsListFilterBuilder codename(final String codename) {
        this.codename = codename;
        return this;
    }

    public GitLabProjectDebianDistributionsListFilterBuilder suite(final String suite) {
        this.suite = suite;
        return this;
    }

    public GitLabProjectDebianDistributionsListFilterBuilder origin(final String origin) {
        this.origin = origin;
        return this;
    }

    public GitLabProjectDebianDistributionsListFilterBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitLabProjectDebianDistributionsListFilterBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabProjectDebianDistributionsListFilterBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectDebianDistributionsListFilterBuilder validTimeDurationSeconds(final Integer validTimeDurationSeconds) {
        this.validTimeDurationSeconds = validTimeDurationSeconds;
        return this;
    }

    public GitLabProjectDebianDistributionsListFilterBuilder components(final List<String> components) {
        this.components = components;
        return this;
    }

    public GitLabProjectDebianDistributionsListFilterBuilder architectures(final List<String> architectures) {
        this.architectures = architectures;
        return this;
    }

    public GitLabProjectDebianDistributionsListFilter build() {
        return new GitLabProjectDebianDistributionsListFilter(codename, suite, origin, label, version, description, validTimeDurationSeconds, components, architectures);
    }
}
