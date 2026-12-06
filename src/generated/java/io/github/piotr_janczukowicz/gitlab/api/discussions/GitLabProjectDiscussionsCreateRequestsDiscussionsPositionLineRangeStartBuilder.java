package io.github.piotr_janczukowicz.gitlab.api.discussions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeStartBuilder {

    private String lineCode;
    private String type;
    private Integer oldLine;
    private Integer newLine;

    private GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeStartBuilder() {}

    public static GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeStartBuilder builder() {
        return new GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeStartBuilder();
    }

    public static GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeStartBuilder builder(final GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeStart from) {
        return new GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeStartBuilder()
                .lineCode(from.lineCode())
                .type(from.type())
                .oldLine(from.oldLine())
                .newLine(from.newLine());
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeStartBuilder lineCode(final String lineCode) {
        this.lineCode = lineCode;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeStartBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeStartBuilder oldLine(final Integer oldLine) {
        this.oldLine = oldLine;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeStartBuilder newLine(final Integer newLine) {
        this.newLine = newLine;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeStart build() {
        return new GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeStart(lineCode, type, oldLine, newLine);
    }
}
