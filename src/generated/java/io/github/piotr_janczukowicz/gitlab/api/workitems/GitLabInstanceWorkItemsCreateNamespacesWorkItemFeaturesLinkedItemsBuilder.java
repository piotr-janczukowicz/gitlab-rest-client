package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsBuilder {

    private List<Long> workItemsIds;
    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsLinkType linkType;

    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsBuilder() {}

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsBuilder builder() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsBuilder();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsBuilder builder(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItems from) {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsBuilder()
                .workItemsIds(from.workItemsIds())
                .linkType(from.linkType());
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsBuilder workItemsIds(final List<Long> workItemsIds) {
        this.workItemsIds = workItemsIds;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsBuilder linkType(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItems build() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItems(workItemsIds, linkType);
    }
}
