package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupWebhooksListEventsFilterBuilder {

    private List<GitLabGroupWebhooksListEventsStatus> status;

    private GitLabGroupWebhooksListEventsFilterBuilder() {}

    public static GitLabGroupWebhooksListEventsFilterBuilder builder() {
        return new GitLabGroupWebhooksListEventsFilterBuilder();
    }

    public static GitLabGroupWebhooksListEventsFilterBuilder builder(final GitLabGroupWebhooksListEventsFilter from) {
        return new GitLabGroupWebhooksListEventsFilterBuilder()
                .status(from.status());
    }

    public GitLabGroupWebhooksListEventsFilterBuilder status(final List<GitLabGroupWebhooksListEventsStatus> status) {
        this.status = status;
        return this;
    }

    public GitLabGroupWebhooksListEventsFilter build() {
        return new GitLabGroupWebhooksListEventsFilter(status);
    }
}
