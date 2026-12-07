package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsFeaturesDesignsBuilder {

    private GitLabWorkItemsFeaturesDesignsDesignCollection designCollection;

    private GitLabWorkItemsFeaturesDesignsBuilder() {}

    public static GitLabWorkItemsFeaturesDesignsBuilder builder() {
        return new GitLabWorkItemsFeaturesDesignsBuilder();
    }

    public static GitLabWorkItemsFeaturesDesignsBuilder builder(final GitLabWorkItemsFeaturesDesigns from) {
        return new GitLabWorkItemsFeaturesDesignsBuilder()
                .designCollection(from.designCollection());
    }

    public GitLabWorkItemsFeaturesDesignsBuilder designCollection(final GitLabWorkItemsFeaturesDesignsDesignCollection designCollection) {
        this.designCollection = designCollection;
        return this;
    }

    public GitLabWorkItemsFeaturesDesigns build() {
        return new GitLabWorkItemsFeaturesDesigns(designCollection);
    }
}
