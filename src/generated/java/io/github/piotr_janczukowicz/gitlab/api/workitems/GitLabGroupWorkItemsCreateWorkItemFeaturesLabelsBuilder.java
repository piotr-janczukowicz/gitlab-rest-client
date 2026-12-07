package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupWorkItemsCreateWorkItemFeaturesLabelsBuilder {

    private List<Long> labelIds;

    private GitLabGroupWorkItemsCreateWorkItemFeaturesLabelsBuilder() {}

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesLabelsBuilder builder() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesLabelsBuilder();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesLabelsBuilder builder(final GitLabGroupWorkItemsCreateWorkItemFeaturesLabels from) {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesLabelsBuilder()
                .labelIds(from.labelIds());
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesLabelsBuilder labelIds(final List<Long> labelIds) {
        this.labelIds = labelIds;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesLabels build() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesLabels(labelIds);
    }
}
