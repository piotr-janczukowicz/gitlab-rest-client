package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabGroupGetFilterBuilder {

    private Boolean withCustomAttributes;
    private Map<String, Object> customAttributes;
    private Boolean withProjects;

    private GitLabGroupGetFilterBuilder() {}

    public static GitLabGroupGetFilterBuilder builder() {
        return new GitLabGroupGetFilterBuilder();
    }

    public static GitLabGroupGetFilterBuilder builder(final GitLabGroupGetFilter from) {
        return new GitLabGroupGetFilterBuilder()
                .withCustomAttributes(from.withCustomAttributes())
                .customAttributes(from.customAttributes())
                .withProjects(from.withProjects());
    }

    public GitLabGroupGetFilterBuilder withCustomAttributes(final Boolean withCustomAttributes) {
        this.withCustomAttributes = withCustomAttributes;
        return this;
    }

    public GitLabGroupGetFilterBuilder customAttributes(final Map<String, Object> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabGroupGetFilterBuilder withProjects(final Boolean withProjects) {
        this.withProjects = withProjects;
        return this;
    }

    public GitLabGroupGetFilter build() {
        return new GitLabGroupGetFilter(withCustomAttributes, customAttributes, withProjects);
    }
}
