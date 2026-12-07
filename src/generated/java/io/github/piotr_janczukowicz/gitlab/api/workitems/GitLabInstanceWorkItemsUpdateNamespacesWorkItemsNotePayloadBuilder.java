package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemsNotePayloadBuilder {

    private String body;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemsNotePayloadBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemsNotePayloadBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemsNotePayloadBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemsNotePayloadBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemsNotePayload from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemsNotePayloadBuilder()
                .body(from.body());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemsNotePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemsNotePayload build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemsNotePayload(body);
    }
}
