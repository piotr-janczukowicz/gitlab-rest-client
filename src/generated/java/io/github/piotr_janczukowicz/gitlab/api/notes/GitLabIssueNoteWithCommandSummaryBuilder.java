package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabSuggestion;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabIssueNoteWithCommandSummaryBuilder {

    private Long id;
    private String type;
    private String body;
    private GitLabUserBasic author;
    private Instant createdAt;
    private Instant updatedAt;
    private Boolean system;
    private Long noteableId;
    private String noteableType;
    private Long projectId;
    private String commitId;
    private Map<String, Object> position;
    private Boolean resolvable;
    private Boolean resolved;
    private GitLabUserBasic resolvedBy;
    private Instant resolvedAt;
    private List<GitLabSuggestion> suggestions;
    private Boolean confidential;
    private Boolean internal;
    private Boolean imported;
    private String importedFrom;
    private Long noteableIid;
    private Map<String, Object> commandsChanges;
    private List<String> summary;

    private GitLabIssueNoteWithCommandSummaryBuilder() {}

    public static GitLabIssueNoteWithCommandSummaryBuilder builder() {
        return new GitLabIssueNoteWithCommandSummaryBuilder();
    }

    public static GitLabIssueNoteWithCommandSummaryBuilder builder(final GitLabIssueNoteWithCommandSummary from) {
        return new GitLabIssueNoteWithCommandSummaryBuilder()
                .id(from.id())
                .type(from.type())
                .body(from.body())
                .author(from.author())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .system(from.system())
                .noteableId(from.noteableId())
                .noteableType(from.noteableType())
                .projectId(from.projectId())
                .commitId(from.commitId())
                .position(from.position())
                .resolvable(from.resolvable())
                .resolved(from.resolved())
                .resolvedBy(from.resolvedBy())
                .resolvedAt(from.resolvedAt())
                .suggestions(from.suggestions())
                .confidential(from.confidential())
                .internal(from.internal())
                .imported(from.imported())
                .importedFrom(from.importedFrom())
                .noteableIid(from.noteableIid())
                .commandsChanges(from.commandsChanges())
                .summary(from.summary());
    }

    public GitLabIssueNoteWithCommandSummaryBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabIssueNoteWithCommandSummaryBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabIssueNoteWithCommandSummaryBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabIssueNoteWithCommandSummaryBuilder author(final GitLabUserBasic author) {
        this.author = author;
        return this;
    }

    public GitLabIssueNoteWithCommandSummaryBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabIssueNoteWithCommandSummaryBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabIssueNoteWithCommandSummaryBuilder system(final Boolean system) {
        this.system = system;
        return this;
    }

    public GitLabIssueNoteWithCommandSummaryBuilder noteableId(final Long noteableId) {
        this.noteableId = noteableId;
        return this;
    }

    public GitLabIssueNoteWithCommandSummaryBuilder noteableType(final String noteableType) {
        this.noteableType = noteableType;
        return this;
    }

    public GitLabIssueNoteWithCommandSummaryBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabIssueNoteWithCommandSummaryBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitLabIssueNoteWithCommandSummaryBuilder position(final Map<String, Object> position) {
        this.position = position;
        return this;
    }

    public GitLabIssueNoteWithCommandSummaryBuilder resolvable(final Boolean resolvable) {
        this.resolvable = resolvable;
        return this;
    }

    public GitLabIssueNoteWithCommandSummaryBuilder resolved(final Boolean resolved) {
        this.resolved = resolved;
        return this;
    }

    public GitLabIssueNoteWithCommandSummaryBuilder resolvedBy(final GitLabUserBasic resolvedBy) {
        this.resolvedBy = resolvedBy;
        return this;
    }

    public GitLabIssueNoteWithCommandSummaryBuilder resolvedAt(final Instant resolvedAt) {
        this.resolvedAt = resolvedAt;
        return this;
    }

    public GitLabIssueNoteWithCommandSummaryBuilder suggestions(final List<GitLabSuggestion> suggestions) {
        this.suggestions = suggestions;
        return this;
    }

    public GitLabIssueNoteWithCommandSummaryBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabIssueNoteWithCommandSummaryBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabIssueNoteWithCommandSummaryBuilder imported(final Boolean imported) {
        this.imported = imported;
        return this;
    }

    public GitLabIssueNoteWithCommandSummaryBuilder importedFrom(final String importedFrom) {
        this.importedFrom = importedFrom;
        return this;
    }

    public GitLabIssueNoteWithCommandSummaryBuilder noteableIid(final Long noteableIid) {
        this.noteableIid = noteableIid;
        return this;
    }

    public GitLabIssueNoteWithCommandSummaryBuilder commandsChanges(final Map<String, Object> commandsChanges) {
        this.commandsChanges = commandsChanges;
        return this;
    }

    public GitLabIssueNoteWithCommandSummaryBuilder summary(final List<String> summary) {
        this.summary = summary;
        return this;
    }

    public GitLabIssueNoteWithCommandSummary build() {
        return new GitLabIssueNoteWithCommandSummary(id, type, body, author, createdAt, updatedAt, system, noteableId, noteableType, projectId, commitId, position, resolvable, resolved, resolvedBy, resolvedAt, suggestions, confidential, internal, imported, importedFrom, noteableIid, commandsChanges, summary);
    }
}
