package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabReleaseLinksBuilder {

    private String closedIssuesUrl;
    private String closedMergeRequestsUrl;
    private String editUrl;
    private String mergedMergeRequestsUrl;
    private String openedIssuesUrl;
    private String openedMergeRequestsUrl;
    private String self;

    private GitLabReleaseLinksBuilder() {}

    public static GitLabReleaseLinksBuilder builder() {
        return new GitLabReleaseLinksBuilder();
    }

    public static GitLabReleaseLinksBuilder builder(final GitLabReleaseLinks from) {
        return new GitLabReleaseLinksBuilder()
                .closedIssuesUrl(from.closedIssuesUrl())
                .closedMergeRequestsUrl(from.closedMergeRequestsUrl())
                .editUrl(from.editUrl())
                .mergedMergeRequestsUrl(from.mergedMergeRequestsUrl())
                .openedIssuesUrl(from.openedIssuesUrl())
                .openedMergeRequestsUrl(from.openedMergeRequestsUrl())
                .self(from.self());
    }

    public GitLabReleaseLinksBuilder closedIssuesUrl(final String closedIssuesUrl) {
        this.closedIssuesUrl = closedIssuesUrl;
        return this;
    }

    public GitLabReleaseLinksBuilder closedMergeRequestsUrl(final String closedMergeRequestsUrl) {
        this.closedMergeRequestsUrl = closedMergeRequestsUrl;
        return this;
    }

    public GitLabReleaseLinksBuilder editUrl(final String editUrl) {
        this.editUrl = editUrl;
        return this;
    }

    public GitLabReleaseLinksBuilder mergedMergeRequestsUrl(final String mergedMergeRequestsUrl) {
        this.mergedMergeRequestsUrl = mergedMergeRequestsUrl;
        return this;
    }

    public GitLabReleaseLinksBuilder openedIssuesUrl(final String openedIssuesUrl) {
        this.openedIssuesUrl = openedIssuesUrl;
        return this;
    }

    public GitLabReleaseLinksBuilder openedMergeRequestsUrl(final String openedMergeRequestsUrl) {
        this.openedMergeRequestsUrl = openedMergeRequestsUrl;
        return this;
    }

    public GitLabReleaseLinksBuilder self(final String self) {
        this.self = self;
        return this;
    }

    public GitLabReleaseLinks build() {
        return new GitLabReleaseLinks(closedIssuesUrl, closedMergeRequestsUrl, editUrl, mergedMergeRequestsUrl, openedIssuesUrl, openedMergeRequestsUrl, self);
    }
}
