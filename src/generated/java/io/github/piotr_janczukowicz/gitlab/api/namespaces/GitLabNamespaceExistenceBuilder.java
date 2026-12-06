package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabNamespaceExistenceBuilder {

    private Boolean exists;
    private List<String> suggests;

    private GitLabNamespaceExistenceBuilder() {}

    public static GitLabNamespaceExistenceBuilder builder() {
        return new GitLabNamespaceExistenceBuilder();
    }

    public static GitLabNamespaceExistenceBuilder builder(final GitLabNamespaceExistence from) {
        return new GitLabNamespaceExistenceBuilder()
                .exists(from.exists())
                .suggests(from.suggests());
    }

    public GitLabNamespaceExistenceBuilder exists(final Boolean exists) {
        this.exists = exists;
        return this;
    }

    public GitLabNamespaceExistenceBuilder suggests(final List<String> suggests) {
        this.suggests = suggests;
        return this;
    }

    public GitLabNamespaceExistence build() {
        return new GitLabNamespaceExistence(exists, suggests);
    }
}
