package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabEpicBuilder {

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
    private GitLabEpicLinks links;

    private GitLabEpicBuilder() {}

    public static GitLabEpicBuilder builder() {
        return new GitLabEpicBuilder();
    }

    public static GitLabEpicBuilder builder(final GitLabEpic from) {
        return new GitLabEpicBuilder()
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
                .links(from.links());
    }

    public GitLabEpicBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabEpicBuilder workItemId(final Long workItemId) {
        this.workItemId = workItemId;
        return this;
    }

    public GitLabEpicBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabEpicBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabEpicBuilder textColor(final String textColor) {
        this.textColor = textColor;
        return this;
    }

    public GitLabEpicBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabEpicBuilder parentId(final Long parentId) {
        this.parentId = parentId;
        return this;
    }

    public GitLabEpicBuilder parentIid(final Long parentIid) {
        this.parentIid = parentIid;
        return this;
    }

    public GitLabEpicBuilder imported(final Boolean imported) {
        this.imported = imported;
        return this;
    }

    public GitLabEpicBuilder importedFrom(final String importedFrom) {
        this.importedFrom = importedFrom;
        return this;
    }

    public GitLabEpicBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabEpicBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabEpicBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabEpicBuilder author(final GitLabUserBasic author) {
        this.author = author;
        return this;
    }

    public GitLabEpicBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabEpicBuilder startDateIsFixed(final Boolean startDateIsFixed) {
        this.startDateIsFixed = startDateIsFixed;
        return this;
    }

    public GitLabEpicBuilder startDateFixed(final LocalDate startDateFixed) {
        this.startDateFixed = startDateFixed;
        return this;
    }

    public GitLabEpicBuilder startDateFromInheritedSource(final Instant startDateFromInheritedSource) {
        this.startDateFromInheritedSource = startDateFromInheritedSource;
        return this;
    }

    public GitLabEpicBuilder startDateFromMilestones(final Instant startDateFromMilestones) {
        this.startDateFromMilestones = startDateFromMilestones;
        return this;
    }

    public GitLabEpicBuilder endDate(final LocalDate endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabEpicBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabEpicBuilder dueDateIsFixed(final Boolean dueDateIsFixed) {
        this.dueDateIsFixed = dueDateIsFixed;
        return this;
    }

    public GitLabEpicBuilder dueDateFixed(final LocalDate dueDateFixed) {
        this.dueDateFixed = dueDateFixed;
        return this;
    }

    public GitLabEpicBuilder dueDateFromInheritedSource(final Instant dueDateFromInheritedSource) {
        this.dueDateFromInheritedSource = dueDateFromInheritedSource;
        return this;
    }

    public GitLabEpicBuilder dueDateFromMilestones(final Instant dueDateFromMilestones) {
        this.dueDateFromMilestones = dueDateFromMilestones;
        return this;
    }

    public GitLabEpicBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabEpicBuilder webEditUrl(final String webEditUrl) {
        this.webEditUrl = webEditUrl;
        return this;
    }

    public GitLabEpicBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabEpicBuilder references(final GitLabIssuableReferences references) {
        this.references = references;
        return this;
    }

    public GitLabEpicBuilder reference(final String reference) {
        this.reference = reference;
        return this;
    }

    public GitLabEpicBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabEpicBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabEpicBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitLabEpicBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabEpicBuilder upvotes(final Integer upvotes) {
        this.upvotes = upvotes;
        return this;
    }

    public GitLabEpicBuilder downvotes(final Integer downvotes) {
        this.downvotes = downvotes;
        return this;
    }

    public GitLabEpicBuilder subscribed(final Boolean subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabEpicBuilder links(final GitLabEpicLinks links) {
        this.links = links;
        return this;
    }

    public GitLabEpic build() {
        return new GitLabEpic(id, workItemId, iid, color, textColor, groupId, parentId, parentIid, imported, importedFrom, title, description, confidential, author, startDate, startDateIsFixed, startDateFixed, startDateFromInheritedSource, startDateFromMilestones, endDate, dueDate, dueDateIsFixed, dueDateFixed, dueDateFromInheritedSource, dueDateFromMilestones, state, webEditUrl, webUrl, references, reference, createdAt, updatedAt, closedAt, labels, upvotes, downvotes, subscribed, links);
    }
}
