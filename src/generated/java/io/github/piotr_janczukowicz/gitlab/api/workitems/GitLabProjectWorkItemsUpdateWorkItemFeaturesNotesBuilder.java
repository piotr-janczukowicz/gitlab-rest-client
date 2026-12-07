package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemFeaturesNotesBuilder {

    private boolean discussionLocked;

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesNotesBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesNotesBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesNotesBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesNotesBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemFeaturesNotes from) {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesNotesBuilder()
                .discussionLocked(from.discussionLocked());
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesNotesBuilder discussionLocked(final boolean discussionLocked) {
        this.discussionLocked = discussionLocked;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesNotes build() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesNotes(discussionLocked);
    }
}
