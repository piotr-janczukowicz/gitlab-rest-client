package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNamespaceBasic;
import java.time.Instant;

@Generated
public final class GitLabWorkItemsLinkedWorkItemBuilder {

    private Long id;
    private String globalId;
    private Long iid;
    private String title;
    private String state;
    private Boolean confidential;
    private Boolean imported;
    private Boolean hidden;
    private Integer lockVersion;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant closedAt;
    private String titleHtml;
    private GitLabWorkItemsAuthor author;
    private String externalAuthor;
    private GitLabWorkItemsAuthor closedBy;
    private GitLabWorkItemsType workItemType;
    private GitLabNamespaceBasic namespace;
    private String createNoteEmail;
    private String duplicatedToWorkItemUrl;
    private String movedToWorkItemUrl;
    private Long movedToId;
    private String reference;
    private String webUrl;
    private String webPath;
    private GitLabWorkItemsPermissions userPermissions;
    private Integer userDiscussionsCount;
    private Boolean hasChildren;
    private GitLabWorkItemsFeaturesEntity features;
    private Long linkId;
    private GitLabWorkItemsLinkedWorkItemLinkType linkType;
    private Instant linkCreatedAt;
    private Instant linkUpdatedAt;

    private GitLabWorkItemsLinkedWorkItemBuilder() {}

    public static GitLabWorkItemsLinkedWorkItemBuilder builder() {
        return new GitLabWorkItemsLinkedWorkItemBuilder();
    }

    public static GitLabWorkItemsLinkedWorkItemBuilder builder(final GitLabWorkItemsLinkedWorkItem from) {
        return new GitLabWorkItemsLinkedWorkItemBuilder()
                .id(from.id())
                .globalId(from.globalId())
                .iid(from.iid())
                .title(from.title())
                .state(from.state())
                .confidential(from.confidential())
                .imported(from.imported())
                .hidden(from.hidden())
                .lockVersion(from.lockVersion())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .closedAt(from.closedAt())
                .titleHtml(from.titleHtml())
                .author(from.author())
                .externalAuthor(from.externalAuthor())
                .closedBy(from.closedBy())
                .workItemType(from.workItemType())
                .namespace(from.namespace())
                .createNoteEmail(from.createNoteEmail())
                .duplicatedToWorkItemUrl(from.duplicatedToWorkItemUrl())
                .movedToWorkItemUrl(from.movedToWorkItemUrl())
                .movedToId(from.movedToId())
                .reference(from.reference())
                .webUrl(from.webUrl())
                .webPath(from.webPath())
                .userPermissions(from.userPermissions())
                .userDiscussionsCount(from.userDiscussionsCount())
                .hasChildren(from.hasChildren())
                .features(from.features())
                .linkId(from.linkId())
                .linkType(from.linkType())
                .linkCreatedAt(from.linkCreatedAt())
                .linkUpdatedAt(from.linkUpdatedAt());
    }

    public GitLabWorkItemsLinkedWorkItemBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder globalId(final String globalId) {
        this.globalId = globalId;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder imported(final Boolean imported) {
        this.imported = imported;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder hidden(final Boolean hidden) {
        this.hidden = hidden;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder lockVersion(final Integer lockVersion) {
        this.lockVersion = lockVersion;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder titleHtml(final String titleHtml) {
        this.titleHtml = titleHtml;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder author(final GitLabWorkItemsAuthor author) {
        this.author = author;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder externalAuthor(final String externalAuthor) {
        this.externalAuthor = externalAuthor;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder closedBy(final GitLabWorkItemsAuthor closedBy) {
        this.closedBy = closedBy;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder workItemType(final GitLabWorkItemsType workItemType) {
        this.workItemType = workItemType;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder namespace(final GitLabNamespaceBasic namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder createNoteEmail(final String createNoteEmail) {
        this.createNoteEmail = createNoteEmail;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder duplicatedToWorkItemUrl(final String duplicatedToWorkItemUrl) {
        this.duplicatedToWorkItemUrl = duplicatedToWorkItemUrl;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder movedToWorkItemUrl(final String movedToWorkItemUrl) {
        this.movedToWorkItemUrl = movedToWorkItemUrl;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder movedToId(final Long movedToId) {
        this.movedToId = movedToId;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder reference(final String reference) {
        this.reference = reference;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder webPath(final String webPath) {
        this.webPath = webPath;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder userPermissions(final GitLabWorkItemsPermissions userPermissions) {
        this.userPermissions = userPermissions;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder userDiscussionsCount(final Integer userDiscussionsCount) {
        this.userDiscussionsCount = userDiscussionsCount;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder hasChildren(final Boolean hasChildren) {
        this.hasChildren = hasChildren;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder features(final GitLabWorkItemsFeaturesEntity features) {
        this.features = features;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder linkId(final Long linkId) {
        this.linkId = linkId;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder linkType(final GitLabWorkItemsLinkedWorkItemLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder linkCreatedAt(final Instant linkCreatedAt) {
        this.linkCreatedAt = linkCreatedAt;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItemBuilder linkUpdatedAt(final Instant linkUpdatedAt) {
        this.linkUpdatedAt = linkUpdatedAt;
        return this;
    }

    public GitLabWorkItemsLinkedWorkItem build() {
        return new GitLabWorkItemsLinkedWorkItem(id, globalId, iid, title, state, confidential, imported, hidden, lockVersion, createdAt, updatedAt, closedAt, titleHtml, author, externalAuthor, closedBy, workItemType, namespace, createNoteEmail, duplicatedToWorkItemUrl, movedToWorkItemUrl, movedToId, reference, webUrl, webPath, userPermissions, userDiscussionsCount, hasChildren, features, linkId, linkType, linkCreatedAt, linkUpdatedAt);
    }
}
