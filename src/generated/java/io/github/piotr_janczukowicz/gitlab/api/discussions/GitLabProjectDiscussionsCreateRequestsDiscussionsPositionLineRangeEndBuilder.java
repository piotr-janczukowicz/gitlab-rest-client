package io.github.piotr_janczukowicz.gitlab.api.discussions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeEndBuilder {

    private String lineCode;
    private String type;
    private Integer oldLine;
    private Integer newLine;

    private GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeEndBuilder() {}

    public static GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeEndBuilder builder() {
        return new GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeEndBuilder();
    }

    public static GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeEndBuilder builder(final GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeEnd from) {
        return new GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeEndBuilder()
                .lineCode(from.lineCode())
                .type(from.type())
                .oldLine(from.oldLine())
                .newLine(from.newLine());
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeEndBuilder lineCode(final String lineCode) {
        this.lineCode = lineCode;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeEndBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeEndBuilder oldLine(final Integer oldLine) {
        this.oldLine = oldLine;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeEndBuilder newLine(final Integer newLine) {
        this.newLine = newLine;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeEnd build() {
        return new GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeEnd(lineCode, type, oldLine, newLine);
    }
}
