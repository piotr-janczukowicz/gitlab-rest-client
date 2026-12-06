package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabUsersGetFilterBuilder {

    private Boolean withCustomAttributes;
    private Map<String, Object> customAttributes;

    private GitLabUsersGetFilterBuilder() {}

    public static GitLabUsersGetFilterBuilder builder() {
        return new GitLabUsersGetFilterBuilder();
    }

    public static GitLabUsersGetFilterBuilder builder(final GitLabUsersGetFilter from) {
        return new GitLabUsersGetFilterBuilder()
                .withCustomAttributes(from.withCustomAttributes())
                .customAttributes(from.customAttributes());
    }

    public GitLabUsersGetFilterBuilder withCustomAttributes(final Boolean withCustomAttributes) {
        this.withCustomAttributes = withCustomAttributes;
        return this;
    }

    public GitLabUsersGetFilterBuilder customAttributes(final Map<String, Object> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabUsersGetFilter build() {
        return new GitLabUsersGetFilter(withCustomAttributes, customAttributes);
    }
}
