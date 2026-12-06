package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabProjectGetFilterBuilder {

    private Boolean statistics;
    private Boolean withCustomAttributes;
    private Map<String, Object> customAttributes;
    private Boolean license;

    private GitLabProjectGetFilterBuilder() {}

    public static GitLabProjectGetFilterBuilder builder() {
        return new GitLabProjectGetFilterBuilder();
    }

    public static GitLabProjectGetFilterBuilder builder(final GitLabProjectGetFilter from) {
        return new GitLabProjectGetFilterBuilder()
                .statistics(from.statistics())
                .withCustomAttributes(from.withCustomAttributes())
                .customAttributes(from.customAttributes())
                .license(from.license());
    }

    public GitLabProjectGetFilterBuilder statistics(final Boolean statistics) {
        this.statistics = statistics;
        return this;
    }

    public GitLabProjectGetFilterBuilder withCustomAttributes(final Boolean withCustomAttributes) {
        this.withCustomAttributes = withCustomAttributes;
        return this;
    }

    public GitLabProjectGetFilterBuilder customAttributes(final Map<String, Object> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabProjectGetFilterBuilder license(final Boolean license) {
        this.license = license;
        return this;
    }

    public GitLabProjectGetFilter build() {
        return new GitLabProjectGetFilter(statistics, withCustomAttributes, customAttributes, license);
    }
}
