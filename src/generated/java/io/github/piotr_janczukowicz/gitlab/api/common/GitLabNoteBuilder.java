package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabNoteBuilder {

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

    private GitLabNoteBuilder() {}

    public static GitLabNoteBuilder builder() {
        return new GitLabNoteBuilder();
    }

    public static GitLabNoteBuilder builder(final GitLabNote from) {
        return new GitLabNoteBuilder()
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
                .commandsChanges(from.commandsChanges());
    }

    public GitLabNoteBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabNoteBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabNoteBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabNoteBuilder author(final GitLabUserBasic author) {
        this.author = author;
        return this;
    }

    public GitLabNoteBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabNoteBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabNoteBuilder system(final Boolean system) {
        this.system = system;
        return this;
    }

    public GitLabNoteBuilder noteableId(final Long noteableId) {
        this.noteableId = noteableId;
        return this;
    }

    public GitLabNoteBuilder noteableType(final String noteableType) {
        this.noteableType = noteableType;
        return this;
    }

    public GitLabNoteBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabNoteBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitLabNoteBuilder position(final Map<String, Object> position) {
        this.position = position;
        return this;
    }

    public GitLabNoteBuilder resolvable(final Boolean resolvable) {
        this.resolvable = resolvable;
        return this;
    }

    public GitLabNoteBuilder resolved(final Boolean resolved) {
        this.resolved = resolved;
        return this;
    }

    public GitLabNoteBuilder resolvedBy(final GitLabUserBasic resolvedBy) {
        this.resolvedBy = resolvedBy;
        return this;
    }

    public GitLabNoteBuilder resolvedAt(final Instant resolvedAt) {
        this.resolvedAt = resolvedAt;
        return this;
    }

    public GitLabNoteBuilder suggestions(final List<GitLabSuggestion> suggestions) {
        this.suggestions = suggestions;
        return this;
    }

    public GitLabNoteBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabNoteBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabNoteBuilder imported(final Boolean imported) {
        this.imported = imported;
        return this;
    }

    public GitLabNoteBuilder importedFrom(final String importedFrom) {
        this.importedFrom = importedFrom;
        return this;
    }

    public GitLabNoteBuilder noteableIid(final Long noteableIid) {
        this.noteableIid = noteableIid;
        return this;
    }

    public GitLabNoteBuilder commandsChanges(final Map<String, Object> commandsChanges) {
        this.commandsChanges = commandsChanges;
        return this;
    }

    public GitLabNote build() {
        return new GitLabNote(id, type, body, author, createdAt, updatedAt, system, noteableId, noteableType, projectId, commitId, position, resolvable, resolved, resolvedBy, resolvedAt, suggestions, confidential, internal, imported, importedFrom, noteableIid, commandsChanges);
    }
}
