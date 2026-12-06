package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectPipelinesListBridgesFilterBuilder {

    private List<String> scope;

    private GitLabProjectPipelinesListBridgesFilterBuilder() {}

    public static GitLabProjectPipelinesListBridgesFilterBuilder builder() {
        return new GitLabProjectPipelinesListBridgesFilterBuilder();
    }

    public static GitLabProjectPipelinesListBridgesFilterBuilder builder(final GitLabProjectPipelinesListBridgesFilter from) {
        return new GitLabProjectPipelinesListBridgesFilterBuilder()
                .scope(from.scope());
    }

    public GitLabProjectPipelinesListBridgesFilterBuilder scope(final List<String> scope) {
        this.scope = scope;
        return this;
    }

    public GitLabProjectPipelinesListBridgesFilter build() {
        return new GitLabProjectPipelinesListBridgesFilter(scope);
    }
}
