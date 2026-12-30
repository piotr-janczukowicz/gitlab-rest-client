package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupCreateFoundationalAgentsStatuseBuilder {

    private String reference;
    private boolean enabled;

    private GitLabGroupCreateFoundationalAgentsStatuseBuilder() {}

    public static GitLabGroupCreateFoundationalAgentsStatuseBuilder builder() {
        return new GitLabGroupCreateFoundationalAgentsStatuseBuilder();
    }

    public static GitLabGroupCreateFoundationalAgentsStatuseBuilder builder(final GitLabGroupCreateFoundationalAgentsStatuse from) {
        return new GitLabGroupCreateFoundationalAgentsStatuseBuilder()
                .reference(from.reference())
                .enabled(from.enabled());
    }

    public GitLabGroupCreateFoundationalAgentsStatuseBuilder reference(final String reference) {
        this.reference = reference;
        return this;
    }

    public GitLabGroupCreateFoundationalAgentsStatuseBuilder enabled(final boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabGroupCreateFoundationalAgentsStatuse build() {
        return new GitLabGroupCreateFoundationalAgentsStatuse(reference, enabled);
    }
}
