package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayloadBuilder {

    private String body;
    private Boolean resolved;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayloadBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayloadBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayloadBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayloadBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayload from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayloadBuilder()
                .body(from.body())
                .resolved(from.resolved());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayloadBuilder resolved(final Boolean resolved) {
        this.resolved = resolved;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayload build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayload(body, resolved);
    }
}
