package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;

@Generated
public final class GitLabCommitNoteBuilder {

    private String note;
    private String path;
    private Integer line;
    private String lineType;
    private GitLabUserBasic author;
    private Instant createdAt;

    private GitLabCommitNoteBuilder() {}

    public static GitLabCommitNoteBuilder builder() {
        return new GitLabCommitNoteBuilder();
    }

    public static GitLabCommitNoteBuilder builder(final GitLabCommitNote from) {
        return new GitLabCommitNoteBuilder()
                .note(from.note())
                .path(from.path())
                .line(from.line())
                .lineType(from.lineType())
                .author(from.author())
                .createdAt(from.createdAt());
    }

    public GitLabCommitNoteBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitLabCommitNoteBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabCommitNoteBuilder line(final Integer line) {
        this.line = line;
        return this;
    }

    public GitLabCommitNoteBuilder lineType(final String lineType) {
        this.lineType = lineType;
        return this;
    }

    public GitLabCommitNoteBuilder author(final GitLabUserBasic author) {
        this.author = author;
        return this;
    }

    public GitLabCommitNoteBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCommitNote build() {
        return new GitLabCommitNote(note, path, line, lineType, author, createdAt);
    }
}
