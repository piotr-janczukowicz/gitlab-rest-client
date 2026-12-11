package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsPermissionsBuilder {

    private Boolean readWorkItem;
    private Boolean updateWorkItem;
    private Boolean deleteWorkItem;
    private Boolean adminWorkItem;
    private Boolean updateWorkItemHierarchy;
    private Boolean setWorkItemMetadata;
    private Boolean createNote;
    private Boolean adminWorkItemLink;
    private Boolean markNoteAsInternal;
    private Boolean reportSpam;
    private Boolean moveWorkItem;
    private Boolean cloneWorkItem;
    private Boolean summarizeComments;

    private GitLabWorkItemsPermissionsBuilder() {}

    public static GitLabWorkItemsPermissionsBuilder builder() {
        return new GitLabWorkItemsPermissionsBuilder();
    }

    public static GitLabWorkItemsPermissionsBuilder builder(final GitLabWorkItemsPermissions from) {
        return new GitLabWorkItemsPermissionsBuilder()
                .readWorkItem(from.readWorkItem())
                .updateWorkItem(from.updateWorkItem())
                .deleteWorkItem(from.deleteWorkItem())
                .adminWorkItem(from.adminWorkItem())
                .updateWorkItemHierarchy(from.updateWorkItemHierarchy())
                .setWorkItemMetadata(from.setWorkItemMetadata())
                .createNote(from.createNote())
                .adminWorkItemLink(from.adminWorkItemLink())
                .markNoteAsInternal(from.markNoteAsInternal())
                .reportSpam(from.reportSpam())
                .moveWorkItem(from.moveWorkItem())
                .cloneWorkItem(from.cloneWorkItem())
                .summarizeComments(from.summarizeComments());
    }

    public GitLabWorkItemsPermissionsBuilder readWorkItem(final Boolean readWorkItem) {
        this.readWorkItem = readWorkItem;
        return this;
    }

    public GitLabWorkItemsPermissionsBuilder updateWorkItem(final Boolean updateWorkItem) {
        this.updateWorkItem = updateWorkItem;
        return this;
    }

    public GitLabWorkItemsPermissionsBuilder deleteWorkItem(final Boolean deleteWorkItem) {
        this.deleteWorkItem = deleteWorkItem;
        return this;
    }

    public GitLabWorkItemsPermissionsBuilder adminWorkItem(final Boolean adminWorkItem) {
        this.adminWorkItem = adminWorkItem;
        return this;
    }

    public GitLabWorkItemsPermissionsBuilder updateWorkItemHierarchy(final Boolean updateWorkItemHierarchy) {
        this.updateWorkItemHierarchy = updateWorkItemHierarchy;
        return this;
    }

    public GitLabWorkItemsPermissionsBuilder setWorkItemMetadata(final Boolean setWorkItemMetadata) {
        this.setWorkItemMetadata = setWorkItemMetadata;
        return this;
    }

    public GitLabWorkItemsPermissionsBuilder createNote(final Boolean createNote) {
        this.createNote = createNote;
        return this;
    }

    public GitLabWorkItemsPermissionsBuilder adminWorkItemLink(final Boolean adminWorkItemLink) {
        this.adminWorkItemLink = adminWorkItemLink;
        return this;
    }

    public GitLabWorkItemsPermissionsBuilder markNoteAsInternal(final Boolean markNoteAsInternal) {
        this.markNoteAsInternal = markNoteAsInternal;
        return this;
    }

    public GitLabWorkItemsPermissionsBuilder reportSpam(final Boolean reportSpam) {
        this.reportSpam = reportSpam;
        return this;
    }

    public GitLabWorkItemsPermissionsBuilder moveWorkItem(final Boolean moveWorkItem) {
        this.moveWorkItem = moveWorkItem;
        return this;
    }

    public GitLabWorkItemsPermissionsBuilder cloneWorkItem(final Boolean cloneWorkItem) {
        this.cloneWorkItem = cloneWorkItem;
        return this;
    }

    public GitLabWorkItemsPermissionsBuilder summarizeComments(final Boolean summarizeComments) {
        this.summarizeComments = summarizeComments;
        return this;
    }

    public GitLabWorkItemsPermissions build() {
        return new GitLabWorkItemsPermissions(readWorkItem, updateWorkItem, deleteWorkItem, adminWorkItem, updateWorkItemHierarchy, setWorkItemMetadata, createNote, adminWorkItemLink, markNoteAsInternal, reportSpam, moveWorkItem, cloneWorkItem, summarizeComments);
    }
}
