package io.github.piotr_janczukowicz.gitlab.api.discussions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeBuilder {

    private GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeStart start;
    private GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeEnd end;

    private GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeBuilder() {}

    public static GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeBuilder builder() {
        return new GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeBuilder();
    }

    public static GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeBuilder builder(final GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRange from) {
        return new GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeBuilder()
                .start(from.start())
                .end(from.end());
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeBuilder start(final GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeStart start) {
        this.start = start;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeBuilder end(final GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeEnd end) {
        this.end = end;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRange build() {
        return new GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRange(start, end);
    }
}
