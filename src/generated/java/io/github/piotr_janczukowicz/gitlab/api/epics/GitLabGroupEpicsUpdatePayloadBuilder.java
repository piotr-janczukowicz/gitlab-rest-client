package io.github.piotr_janczukowicz.gitlab.api.epics;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabGroupEpicsUpdatePayloadBuilder {

    private String title;
    private String color;
    private String description;
    private Boolean confidential;
    private Instant updatedAt;
    private LocalDate startDate;
    private LocalDate startDateFixed;
    private Boolean startDateIsFixed;
    private LocalDate endDate;
    private LocalDate dueDateFixed;
    private Boolean dueDateIsFixed;
    private List<String> labels;
    private List<String> addLabels;
    private List<String> removeLabels;
    private GitLabGroupEpicsUpdateStateEvent stateEvent;
    private Long parentId;

    private GitLabGroupEpicsUpdatePayloadBuilder() {}

    public static GitLabGroupEpicsUpdatePayloadBuilder builder() {
        return new GitLabGroupEpicsUpdatePayloadBuilder();
    }

    public static GitLabGroupEpicsUpdatePayloadBuilder builder(final GitLabGroupEpicsUpdatePayload from) {
        return new GitLabGroupEpicsUpdatePayloadBuilder()
                .title(from.title())
                .color(from.color())
                .description(from.description())
                .confidential(from.confidential())
                .updatedAt(from.updatedAt())
                .startDate(from.startDate())
                .startDateFixed(from.startDateFixed())
                .startDateIsFixed(from.startDateIsFixed())
                .endDate(from.endDate())
                .dueDateFixed(from.dueDateFixed())
                .dueDateIsFixed(from.dueDateIsFixed())
                .labels(from.labels())
                .addLabels(from.addLabels())
                .removeLabels(from.removeLabels())
                .stateEvent(from.stateEvent())
                .parentId(from.parentId());
    }

    public GitLabGroupEpicsUpdatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabGroupEpicsUpdatePayloadBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabGroupEpicsUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupEpicsUpdatePayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabGroupEpicsUpdatePayloadBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabGroupEpicsUpdatePayloadBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabGroupEpicsUpdatePayloadBuilder startDateFixed(final LocalDate startDateFixed) {
        this.startDateFixed = startDateFixed;
        return this;
    }

    public GitLabGroupEpicsUpdatePayloadBuilder startDateIsFixed(final Boolean startDateIsFixed) {
        this.startDateIsFixed = startDateIsFixed;
        return this;
    }

    public GitLabGroupEpicsUpdatePayloadBuilder endDate(final LocalDate endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabGroupEpicsUpdatePayloadBuilder dueDateFixed(final LocalDate dueDateFixed) {
        this.dueDateFixed = dueDateFixed;
        return this;
    }

    public GitLabGroupEpicsUpdatePayloadBuilder dueDateIsFixed(final Boolean dueDateIsFixed) {
        this.dueDateIsFixed = dueDateIsFixed;
        return this;
    }

    public GitLabGroupEpicsUpdatePayloadBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabGroupEpicsUpdatePayloadBuilder addLabels(final List<String> addLabels) {
        this.addLabels = addLabels;
        return this;
    }

    public GitLabGroupEpicsUpdatePayloadBuilder removeLabels(final List<String> removeLabels) {
        this.removeLabels = removeLabels;
        return this;
    }

    public GitLabGroupEpicsUpdatePayloadBuilder stateEvent(final GitLabGroupEpicsUpdateStateEvent stateEvent) {
        this.stateEvent = stateEvent;
        return this;
    }

    public GitLabGroupEpicsUpdatePayloadBuilder parentId(final Long parentId) {
        this.parentId = parentId;
        return this;
    }

    public GitLabGroupEpicsUpdatePayload build() {
        return new GitLabGroupEpicsUpdatePayload(title, color, description, confidential, updatedAt, startDate, startDateFixed, startDateIsFixed, endDate, dueDateFixed, dueDateIsFixed, labels, addLabels, removeLabels, stateEvent, parentId);
    }
}
