package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLabelsBuilder {

    private List<Long> labelIds;

    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLabelsBuilder() {}

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLabelsBuilder builder() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLabelsBuilder();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLabelsBuilder builder(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLabels from) {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLabelsBuilder()
                .labelIds(from.labelIds());
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLabelsBuilder labelIds(final List<Long> labelIds) {
        this.labelIds = labelIds;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLabels build() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLabels(labelIds);
    }
}
