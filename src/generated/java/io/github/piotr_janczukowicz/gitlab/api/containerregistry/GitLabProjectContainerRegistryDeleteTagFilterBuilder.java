package io.github.piotr_janczukowicz.gitlab.api.containerregistry;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectContainerRegistryDeleteTagFilterBuilder {

    private String nameRegexDelete;
    private String nameRegex;
    private String nameRegexKeep;
    private Integer keepN;
    private String olderThan;

    private GitLabProjectContainerRegistryDeleteTagFilterBuilder() {}

    public static GitLabProjectContainerRegistryDeleteTagFilterBuilder builder() {
        return new GitLabProjectContainerRegistryDeleteTagFilterBuilder();
    }

    public static GitLabProjectContainerRegistryDeleteTagFilterBuilder builder(final GitLabProjectContainerRegistryDeleteTagFilter from) {
        return new GitLabProjectContainerRegistryDeleteTagFilterBuilder()
                .nameRegexDelete(from.nameRegexDelete())
                .nameRegex(from.nameRegex())
                .nameRegexKeep(from.nameRegexKeep())
                .keepN(from.keepN())
                .olderThan(from.olderThan());
    }

    public GitLabProjectContainerRegistryDeleteTagFilterBuilder nameRegexDelete(final String nameRegexDelete) {
        this.nameRegexDelete = nameRegexDelete;
        return this;
    }

    public GitLabProjectContainerRegistryDeleteTagFilterBuilder nameRegex(final String nameRegex) {
        this.nameRegex = nameRegex;
        return this;
    }

    public GitLabProjectContainerRegistryDeleteTagFilterBuilder nameRegexKeep(final String nameRegexKeep) {
        this.nameRegexKeep = nameRegexKeep;
        return this;
    }

    public GitLabProjectContainerRegistryDeleteTagFilterBuilder keepN(final Integer keepN) {
        this.keepN = keepN;
        return this;
    }

    public GitLabProjectContainerRegistryDeleteTagFilterBuilder olderThan(final String olderThan) {
        this.olderThan = olderThan;
        return this;
    }

    public GitLabProjectContainerRegistryDeleteTagFilter build() {
        return new GitLabProjectContainerRegistryDeleteTagFilter(nameRegexDelete, nameRegex, nameRegexKeep, keepN, olderThan);
    }
}
