package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItemsBuilder {

    private List<Long> workItemsIds;
    private GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItemsLinkType linkType;

    private GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItemsBuilder() {}

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItemsBuilder builder() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItemsBuilder();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItemsBuilder builder(final GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItems from) {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItemsBuilder()
                .workItemsIds(from.workItemsIds())
                .linkType(from.linkType());
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItemsBuilder workItemsIds(final List<Long> workItemsIds) {
        this.workItemsIds = workItemsIds;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItemsBuilder linkType(final GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItemsLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItems build() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItems(workItemsIds, linkType);
    }
}
