package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabBlameRangeBuilder {

    private GitLabBlameRangeCommit commit;
    private List<String> lines;

    private GitLabBlameRangeBuilder() {}

    public static GitLabBlameRangeBuilder builder() {
        return new GitLabBlameRangeBuilder();
    }

    public static GitLabBlameRangeBuilder builder(final GitLabBlameRange from) {
        return new GitLabBlameRangeBuilder()
                .commit(from.commit())
                .lines(from.lines());
    }

    public GitLabBlameRangeBuilder commit(final GitLabBlameRangeCommit commit) {
        this.commit = commit;
        return this;
    }

    public GitLabBlameRangeBuilder lines(final List<String> lines) {
        this.lines = lines;
        return this;
    }

    public GitLabBlameRange build() {
        return new GitLabBlameRange(commit, lines);
    }
}
