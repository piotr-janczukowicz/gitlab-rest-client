package io.github.piotr_janczukowicz.gitlab.api.mergerequestcontextcommits;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectMergeRequestContextCommitsDeleteFilterBuilder {

    private List<String> commits;

    private GitLabProjectMergeRequestContextCommitsDeleteFilterBuilder() {}

    public static GitLabProjectMergeRequestContextCommitsDeleteFilterBuilder builder() {
        return new GitLabProjectMergeRequestContextCommitsDeleteFilterBuilder();
    }

    public static GitLabProjectMergeRequestContextCommitsDeleteFilterBuilder builder(final GitLabProjectMergeRequestContextCommitsDeleteFilter from) {
        return new GitLabProjectMergeRequestContextCommitsDeleteFilterBuilder()
                .commits(from.commits());
    }

    public GitLabProjectMergeRequestContextCommitsDeleteFilterBuilder commits(final List<String> commits) {
        this.commits = commits;
        return this;
    }

    public GitLabProjectMergeRequestContextCommitsDeleteFilter build() {
        return new GitLabProjectMergeRequestContextCommitsDeleteFilter(commits);
    }
}
