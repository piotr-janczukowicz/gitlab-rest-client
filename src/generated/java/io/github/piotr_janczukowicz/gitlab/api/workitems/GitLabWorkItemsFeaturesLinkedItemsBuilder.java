package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsFeaturesLinkedItemsBuilder {

    private Integer blockingCount;
    private Integer blockedByCount;

    private GitLabWorkItemsFeaturesLinkedItemsBuilder() {}

    public static GitLabWorkItemsFeaturesLinkedItemsBuilder builder() {
        return new GitLabWorkItemsFeaturesLinkedItemsBuilder();
    }

    public static GitLabWorkItemsFeaturesLinkedItemsBuilder builder(final GitLabWorkItemsFeaturesLinkedItems from) {
        return new GitLabWorkItemsFeaturesLinkedItemsBuilder()
                .blockingCount(from.blockingCount())
                .blockedByCount(from.blockedByCount());
    }

    public GitLabWorkItemsFeaturesLinkedItemsBuilder blockingCount(final Integer blockingCount) {
        this.blockingCount = blockingCount;
        return this;
    }

    public GitLabWorkItemsFeaturesLinkedItemsBuilder blockedByCount(final Integer blockedByCount) {
        this.blockedByCount = blockedByCount;
        return this;
    }

    public GitLabWorkItemsFeaturesLinkedItems build() {
        return new GitLabWorkItemsFeaturesLinkedItems(blockingCount, blockedByCount);
    }
}
