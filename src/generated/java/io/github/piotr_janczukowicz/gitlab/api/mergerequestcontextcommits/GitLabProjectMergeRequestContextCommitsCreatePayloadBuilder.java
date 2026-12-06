package io.github.piotr_janczukowicz.gitlab.api.mergerequestcontextcommits;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectMergeRequestContextCommitsCreatePayloadBuilder {

    private List<String> commits;

    private GitLabProjectMergeRequestContextCommitsCreatePayloadBuilder() {}

    public static GitLabProjectMergeRequestContextCommitsCreatePayloadBuilder builder() {
        return new GitLabProjectMergeRequestContextCommitsCreatePayloadBuilder();
    }

    public static GitLabProjectMergeRequestContextCommitsCreatePayloadBuilder builder(final GitLabProjectMergeRequestContextCommitsCreatePayload from) {
        return new GitLabProjectMergeRequestContextCommitsCreatePayloadBuilder()
                .commits(from.commits());
    }

    public GitLabProjectMergeRequestContextCommitsCreatePayloadBuilder commits(final List<String> commits) {
        this.commits = commits;
        return this;
    }

    public GitLabProjectMergeRequestContextCommitsCreatePayload build() {
        return new GitLabProjectMergeRequestContextCommitsCreatePayload(commits);
    }
}
