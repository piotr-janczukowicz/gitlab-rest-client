package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPipelinesGetLatestFilterBuilder {

    private String ref;

    private GitLabProjectPipelinesGetLatestFilterBuilder() {}

    public static GitLabProjectPipelinesGetLatestFilterBuilder builder() {
        return new GitLabProjectPipelinesGetLatestFilterBuilder();
    }

    public static GitLabProjectPipelinesGetLatestFilterBuilder builder(final GitLabProjectPipelinesGetLatestFilter from) {
        return new GitLabProjectPipelinesGetLatestFilterBuilder()
                .ref(from.ref());
    }

    public GitLabProjectPipelinesGetLatestFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectPipelinesGetLatestFilter build() {
        return new GitLabProjectPipelinesGetLatestFilter(ref);
    }
}
