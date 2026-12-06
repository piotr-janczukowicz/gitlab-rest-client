package io.github.piotr_janczukowicz.gitlab.api.events;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNote;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabWikiPageBasic;
import java.time.Instant;

@Generated
public final class GitLabEventBuilder {

    private Long id;
    private Long projectId;
    private String actionName;
    private Long targetId;
    private Long targetIid;
    private String targetType;
    private Long authorId;
    private String targetTitle;
    private Instant createdAt;
    private GitLabNote note;
    private GitLabUserBasic author;
    private GitLabWikiPageBasic wikiPage;
    private Boolean imported;
    private String importedFrom;
    private GitLabPushEventPayload pushData;
    private String authorUsername;

    private GitLabEventBuilder() {}

    public static GitLabEventBuilder builder() {
        return new GitLabEventBuilder();
    }

    public static GitLabEventBuilder builder(final GitLabEvent from) {
        return new GitLabEventBuilder()
                .id(from.id())
                .projectId(from.projectId())
                .actionName(from.actionName())
                .targetId(from.targetId())
                .targetIid(from.targetIid())
                .targetType(from.targetType())
                .authorId(from.authorId())
                .targetTitle(from.targetTitle())
                .createdAt(from.createdAt())
                .note(from.note())
                .author(from.author())
                .wikiPage(from.wikiPage())
                .imported(from.imported())
                .importedFrom(from.importedFrom())
                .pushData(from.pushData())
                .authorUsername(from.authorUsername());
    }

    public GitLabEventBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabEventBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabEventBuilder actionName(final String actionName) {
        this.actionName = actionName;
        return this;
    }

    public GitLabEventBuilder targetId(final Long targetId) {
        this.targetId = targetId;
        return this;
    }

    public GitLabEventBuilder targetIid(final Long targetIid) {
        this.targetIid = targetIid;
        return this;
    }

    public GitLabEventBuilder targetType(final String targetType) {
        this.targetType = targetType;
        return this;
    }

    public GitLabEventBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabEventBuilder targetTitle(final String targetTitle) {
        this.targetTitle = targetTitle;
        return this;
    }

    public GitLabEventBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabEventBuilder note(final GitLabNote note) {
        this.note = note;
        return this;
    }

    public GitLabEventBuilder author(final GitLabUserBasic author) {
        this.author = author;
        return this;
    }

    public GitLabEventBuilder wikiPage(final GitLabWikiPageBasic wikiPage) {
        this.wikiPage = wikiPage;
        return this;
    }

    public GitLabEventBuilder imported(final Boolean imported) {
        this.imported = imported;
        return this;
    }

    public GitLabEventBuilder importedFrom(final String importedFrom) {
        this.importedFrom = importedFrom;
        return this;
    }

    public GitLabEventBuilder pushData(final GitLabPushEventPayload pushData) {
        this.pushData = pushData;
        return this;
    }

    public GitLabEventBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabEvent build() {
        return new GitLabEvent(id, projectId, actionName, targetId, targetIid, targetType, authorId, targetTitle, createdAt, note, author, wikiPage, imported, importedFrom, pushData, authorUsername);
    }
}
