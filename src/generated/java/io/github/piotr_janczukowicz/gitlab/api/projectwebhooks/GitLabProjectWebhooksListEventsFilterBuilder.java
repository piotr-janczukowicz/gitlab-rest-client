package io.github.piotr_janczukowicz.gitlab.api.projectwebhooks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectWebhooksListEventsFilterBuilder {

    private List<GitLabProjectWebhooksListEventsStatus> status;

    private GitLabProjectWebhooksListEventsFilterBuilder() {}

    public static GitLabProjectWebhooksListEventsFilterBuilder builder() {
        return new GitLabProjectWebhooksListEventsFilterBuilder();
    }

    public static GitLabProjectWebhooksListEventsFilterBuilder builder(final GitLabProjectWebhooksListEventsFilter from) {
        return new GitLabProjectWebhooksListEventsFilterBuilder()
                .status(from.status());
    }

    public GitLabProjectWebhooksListEventsFilterBuilder status(final List<GitLabProjectWebhooksListEventsStatus> status) {
        this.status = status;
        return this;
    }

    public GitLabProjectWebhooksListEventsFilter build() {
        return new GitLabProjectWebhooksListEventsFilter(status);
    }
}
