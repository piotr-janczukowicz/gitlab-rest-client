package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsFeaturesDesignsDesignCollectionBuilder {

    private GitLabWorkItemsFeaturesDesignsDesignCollectionCopyState copyState;

    private GitLabWorkItemsFeaturesDesignsDesignCollectionBuilder() {}

    public static GitLabWorkItemsFeaturesDesignsDesignCollectionBuilder builder() {
        return new GitLabWorkItemsFeaturesDesignsDesignCollectionBuilder();
    }

    public static GitLabWorkItemsFeaturesDesignsDesignCollectionBuilder builder(final GitLabWorkItemsFeaturesDesignsDesignCollection from) {
        return new GitLabWorkItemsFeaturesDesignsDesignCollectionBuilder()
                .copyState(from.copyState());
    }

    public GitLabWorkItemsFeaturesDesignsDesignCollectionBuilder copyState(final GitLabWorkItemsFeaturesDesignsDesignCollectionCopyState copyState) {
        this.copyState = copyState;
        return this;
    }

    public GitLabWorkItemsFeaturesDesignsDesignCollection build() {
        return new GitLabWorkItemsFeaturesDesignsDesignCollection(copyState);
    }
}
