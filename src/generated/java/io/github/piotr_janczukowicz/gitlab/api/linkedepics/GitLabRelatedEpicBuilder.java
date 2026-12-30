package io.github.piotr_janczukowicz.gitlab.api.linkedepics;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIssuableReferences;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabRelatedEpicBuilder {

    private Long id;
    private Long workItemId;
    private Long iid;
    private String color;
    private String textColor;
    private Long groupId;
    private Long parentId;
    private Long parentIid;
    private Boolean imported;
    private String importedFrom;
    private String title;
    private String description;
    private Boolean confidential;
    private GitLabUserBasic author;
    private LocalDate startDate;
    private Boolean startDateIsFixed;
    private LocalDate startDateFixed;
    private Instant startDateFromInheritedSource;
    private Instant startDateFromMilestones;
    private LocalDate endDate;
    private LocalDate dueDate;
    private Boolean dueDateIsFixed;
    private LocalDate dueDateFixed;
    private Instant dueDateFromInheritedSource;
    private Instant dueDateFromMilestones;
    private String state;
    private String webEditUrl;
    private String webUrl;
    private GitLabIssuableReferences references;
    private String reference;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant closedAt;
    private List<String> labels;
    private Integer upvotes;
    private Integer downvotes;
    private Boolean subscribed;
    private GitLabRelatedEpicLinks links;
    private Long relatedEpicLinkId;
    private String linkType;
    private Instant linkCreatedAt;
    private Instant linkUpdatedAt;

    private GitLabRelatedEpicBuilder() {}

    public static GitLabRelatedEpicBuilder builder() {
        return new GitLabRelatedEpicBuilder();
    }

    public static GitLabRelatedEpicBuilder builder(final GitLabRelatedEpic from) {
        return new GitLabRelatedEpicBuilder()
                .id(from.id())
                .workItemId(from.workItemId())
                .iid(from.iid())
                .color(from.color())
                .textColor(from.textColor())
                .groupId(from.groupId())
                .parentId(from.parentId())
                .parentIid(from.parentIid())
                .imported(from.imported())
                .importedFrom(from.importedFrom())
                .title(from.title())
                .description(from.description())
                .confidential(from.confidential())
                .author(from.author())
                .startDate(from.startDate())
                .startDateIsFixed(from.startDateIsFixed())
                .startDateFixed(from.startDateFixed())
                .startDateFromInheritedSource(from.startDateFromInheritedSource())
                .startDateFromMilestones(from.startDateFromMilestones())
                .endDate(from.endDate())
                .dueDate(from.dueDate())
                .dueDateIsFixed(from.dueDateIsFixed())
                .dueDateFixed(from.dueDateFixed())
                .dueDateFromInheritedSource(from.dueDateFromInheritedSource())
                .dueDateFromMilestones(from.dueDateFromMilestones())
                .state(from.state())
                .webEditUrl(from.webEditUrl())
                .webUrl(from.webUrl())
                .references(from.references())
                .reference(from.reference())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .closedAt(from.closedAt())
                .labels(from.labels())
                .upvotes(from.upvotes())
                .downvotes(from.downvotes())
                .subscribed(from.subscribed())
                .links(from.links())
                .relatedEpicLinkId(from.relatedEpicLinkId())
                .linkType(from.linkType())
                .linkCreatedAt(from.linkCreatedAt())
                .linkUpdatedAt(from.linkUpdatedAt());
    }

    public GitLabRelatedEpicBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabRelatedEpicBuilder workItemId(final Long workItemId) {
        this.workItemId = workItemId;
        return this;
    }

    public GitLabRelatedEpicBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabRelatedEpicBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabRelatedEpicBuilder textColor(final String textColor) {
        this.textColor = textColor;
        return this;
    }

    public GitLabRelatedEpicBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabRelatedEpicBuilder parentId(final Long parentId) {
        this.parentId = parentId;
        return this;
    }

    public GitLabRelatedEpicBuilder parentIid(final Long parentIid) {
        this.parentIid = parentIid;
        return this;
    }

    public GitLabRelatedEpicBuilder imported(final Boolean imported) {
        this.imported = imported;
        return this;
    }

    public GitLabRelatedEpicBuilder importedFrom(final String importedFrom) {
        this.importedFrom = importedFrom;
        return this;
    }

    public GitLabRelatedEpicBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabRelatedEpicBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabRelatedEpicBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabRelatedEpicBuilder author(final GitLabUserBasic author) {
        this.author = author;
        return this;
    }

    public GitLabRelatedEpicBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabRelatedEpicBuilder startDateIsFixed(final Boolean startDateIsFixed) {
        this.startDateIsFixed = startDateIsFixed;
        return this;
    }

    public GitLabRelatedEpicBuilder startDateFixed(final LocalDate startDateFixed) {
        this.startDateFixed = startDateFixed;
        return this;
    }

    public GitLabRelatedEpicBuilder startDateFromInheritedSource(final Instant startDateFromInheritedSource) {
        this.startDateFromInheritedSource = startDateFromInheritedSource;
        return this;
    }

    public GitLabRelatedEpicBuilder startDateFromMilestones(final Instant startDateFromMilestones) {
        this.startDateFromMilestones = startDateFromMilestones;
        return this;
    }

    public GitLabRelatedEpicBuilder endDate(final LocalDate endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabRelatedEpicBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabRelatedEpicBuilder dueDateIsFixed(final Boolean dueDateIsFixed) {
        this.dueDateIsFixed = dueDateIsFixed;
        return this;
    }

    public GitLabRelatedEpicBuilder dueDateFixed(final LocalDate dueDateFixed) {
        this.dueDateFixed = dueDateFixed;
        return this;
    }

    public GitLabRelatedEpicBuilder dueDateFromInheritedSource(final Instant dueDateFromInheritedSource) {
        this.dueDateFromInheritedSource = dueDateFromInheritedSource;
        return this;
    }

    public GitLabRelatedEpicBuilder dueDateFromMilestones(final Instant dueDateFromMilestones) {
        this.dueDateFromMilestones = dueDateFromMilestones;
        return this;
    }

    public GitLabRelatedEpicBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabRelatedEpicBuilder webEditUrl(final String webEditUrl) {
        this.webEditUrl = webEditUrl;
        return this;
    }

    public GitLabRelatedEpicBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabRelatedEpicBuilder references(final GitLabIssuableReferences references) {
        this.references = references;
        return this;
    }

    public GitLabRelatedEpicBuilder reference(final String reference) {
        this.reference = reference;
        return this;
    }

    public GitLabRelatedEpicBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabRelatedEpicBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabRelatedEpicBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitLabRelatedEpicBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabRelatedEpicBuilder upvotes(final Integer upvotes) {
        this.upvotes = upvotes;
        return this;
    }

    public GitLabRelatedEpicBuilder downvotes(final Integer downvotes) {
        this.downvotes = downvotes;
        return this;
    }

    public GitLabRelatedEpicBuilder subscribed(final Boolean subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabRelatedEpicBuilder links(final GitLabRelatedEpicLinks links) {
        this.links = links;
        return this;
    }

    public GitLabRelatedEpicBuilder relatedEpicLinkId(final Long relatedEpicLinkId) {
        this.relatedEpicLinkId = relatedEpicLinkId;
        return this;
    }

    public GitLabRelatedEpicBuilder linkType(final String linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabRelatedEpicBuilder linkCreatedAt(final Instant linkCreatedAt) {
        this.linkCreatedAt = linkCreatedAt;
        return this;
    }

    public GitLabRelatedEpicBuilder linkUpdatedAt(final Instant linkUpdatedAt) {
        this.linkUpdatedAt = linkUpdatedAt;
        return this;
    }

    public GitLabRelatedEpic build() {
        return new GitLabRelatedEpic(id, workItemId, iid, color, textColor, groupId, parentId, parentIid, imported, importedFrom, title, description, confidential, author, startDate, startDateIsFixed, startDateFixed, startDateFromInheritedSource, startDateFromMilestones, endDate, dueDate, dueDateIsFixed, dueDateFixed, dueDateFromInheritedSource, dueDateFromMilestones, state, webEditUrl, webUrl, references, reference, createdAt, updatedAt, closedAt, labels, upvotes, downvotes, subscribed, links, relatedEpicLinkId, linkType, linkCreatedAt, linkUpdatedAt);
    }
}
