package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectWorkItemsCreateWorkItemFeaturesLabelsBuilder {

    private List<Long> labelIds;

    private GitLabProjectWorkItemsCreateWorkItemFeaturesLabelsBuilder() {}

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesLabelsBuilder builder() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesLabelsBuilder();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesLabelsBuilder builder(final GitLabProjectWorkItemsCreateWorkItemFeaturesLabels from) {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesLabelsBuilder()
                .labelIds(from.labelIds());
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesLabelsBuilder labelIds(final List<Long> labelIds) {
        this.labelIds = labelIds;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesLabels build() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesLabels(labelIds);
    }
}
