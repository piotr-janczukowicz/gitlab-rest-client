package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMlMlflowSearchRunsBuilder {

    private List<GitLabMlMlflowRun> runs;
    private String nextPageToken;

    private GitLabMlMlflowSearchRunsBuilder() {}

    public static GitLabMlMlflowSearchRunsBuilder builder() {
        return new GitLabMlMlflowSearchRunsBuilder();
    }

    public static GitLabMlMlflowSearchRunsBuilder builder(final GitLabMlMlflowSearchRuns from) {
        return new GitLabMlMlflowSearchRunsBuilder()
                .runs(from.runs())
                .nextPageToken(from.nextPageToken());
    }

    public GitLabMlMlflowSearchRunsBuilder runs(final List<GitLabMlMlflowRun> runs) {
        this.runs = runs;
        return this;
    }

    public GitLabMlMlflowSearchRunsBuilder nextPageToken(final String nextPageToken) {
        this.nextPageToken = nextPageToken;
        return this;
    }

    public GitLabMlMlflowSearchRuns build() {
        return new GitLabMlMlflowSearchRuns(runs, nextPageToken);
    }
}
