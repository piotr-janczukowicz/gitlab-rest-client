package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRepositoryFilesHeadFilterBuilder {

    private String ref;

    private GitLabProjectRepositoryFilesHeadFilterBuilder() {}

    public static GitLabProjectRepositoryFilesHeadFilterBuilder builder() {
        return new GitLabProjectRepositoryFilesHeadFilterBuilder();
    }

    public static GitLabProjectRepositoryFilesHeadFilterBuilder builder(final GitLabProjectRepositoryFilesHeadFilter from) {
        return new GitLabProjectRepositoryFilesHeadFilterBuilder()
                .ref(from.ref());
    }

    public GitLabProjectRepositoryFilesHeadFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectRepositoryFilesHeadFilter build() {
        return new GitLabProjectRepositoryFilesHeadFilter(ref);
    }
}
