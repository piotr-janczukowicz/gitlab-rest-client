package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItemsBuilder {

    private List<Long> workItemsIds;
    private GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItemsLinkType linkType;

    private GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItemsBuilder() {}

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItemsBuilder builder() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItemsBuilder();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItemsBuilder builder(final GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItems from) {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItemsBuilder()
                .workItemsIds(from.workItemsIds())
                .linkType(from.linkType());
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItemsBuilder workItemsIds(final List<Long> workItemsIds) {
        this.workItemsIds = workItemsIds;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItemsBuilder linkType(final GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItemsLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItems build() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItems(workItemsIds, linkType);
    }
}
