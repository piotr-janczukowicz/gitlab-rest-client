package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupUpdateFoundationalAgentsStatuseBuilder {

    private String reference;
    private boolean enabled;

    private GitLabGroupUpdateFoundationalAgentsStatuseBuilder() {}

    public static GitLabGroupUpdateFoundationalAgentsStatuseBuilder builder() {
        return new GitLabGroupUpdateFoundationalAgentsStatuseBuilder();
    }

    public static GitLabGroupUpdateFoundationalAgentsStatuseBuilder builder(final GitLabGroupUpdateFoundationalAgentsStatuse from) {
        return new GitLabGroupUpdateFoundationalAgentsStatuseBuilder()
                .reference(from.reference())
                .enabled(from.enabled());
    }

    public GitLabGroupUpdateFoundationalAgentsStatuseBuilder reference(final String reference) {
        this.reference = reference;
        return this;
    }

    public GitLabGroupUpdateFoundationalAgentsStatuseBuilder enabled(final boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabGroupUpdateFoundationalAgentsStatuse build() {
        return new GitLabGroupUpdateFoundationalAgentsStatuse(reference, enabled);
    }
}
