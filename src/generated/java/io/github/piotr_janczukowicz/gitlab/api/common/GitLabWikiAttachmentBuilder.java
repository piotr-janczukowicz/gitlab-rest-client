package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWikiAttachmentBuilder {

    private String fileName;
    private String filePath;
    private String branch;
    private GitLabWikiAttachmentLink link;

    private GitLabWikiAttachmentBuilder() {}

    public static GitLabWikiAttachmentBuilder builder() {
        return new GitLabWikiAttachmentBuilder();
    }

    public static GitLabWikiAttachmentBuilder builder(final GitLabWikiAttachment from) {
        return new GitLabWikiAttachmentBuilder()
                .fileName(from.fileName())
                .filePath(from.filePath())
                .branch(from.branch())
                .link(from.link());
    }

    public GitLabWikiAttachmentBuilder fileName(final String fileName) {
        this.fileName = fileName;
        return this;
    }

    public GitLabWikiAttachmentBuilder filePath(final String filePath) {
        this.filePath = filePath;
        return this;
    }

    public GitLabWikiAttachmentBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitLabWikiAttachmentBuilder link(final GitLabWikiAttachmentLink link) {
        this.link = link;
        return this;
    }

    public GitLabWikiAttachment build() {
        return new GitLabWikiAttachment(fileName, filePath, branch, link);
    }
}
