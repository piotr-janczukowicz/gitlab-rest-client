package io.github.piotr_janczukowicz.gitlab.api.epics;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabGroupEpicsCreatePayloadBuilder {

    private String title;
    private String description;
    private String color;
    private Boolean confidential;
    private Instant createdAt;
    private LocalDate startDate;
    private LocalDate startDateFixed;
    private Boolean startDateIsFixed;
    private LocalDate endDate;
    private LocalDate dueDateFixed;
    private Boolean dueDateIsFixed;
    private List<String> labels;
    private Long parentId;

    private GitLabGroupEpicsCreatePayloadBuilder() {}

    public static GitLabGroupEpicsCreatePayloadBuilder builder() {
        return new GitLabGroupEpicsCreatePayloadBuilder();
    }

    public static GitLabGroupEpicsCreatePayloadBuilder builder(final GitLabGroupEpicsCreatePayload from) {
        return new GitLabGroupEpicsCreatePayloadBuilder()
                .title(from.title())
                .description(from.description())
                .color(from.color())
                .confidential(from.confidential())
                .createdAt(from.createdAt())
                .startDate(from.startDate())
                .startDateFixed(from.startDateFixed())
                .startDateIsFixed(from.startDateIsFixed())
                .endDate(from.endDate())
                .dueDateFixed(from.dueDateFixed())
                .dueDateIsFixed(from.dueDateIsFixed())
                .labels(from.labels())
                .parentId(from.parentId());
    }

    public GitLabGroupEpicsCreatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabGroupEpicsCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupEpicsCreatePayloadBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabGroupEpicsCreatePayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabGroupEpicsCreatePayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabGroupEpicsCreatePayloadBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabGroupEpicsCreatePayloadBuilder startDateFixed(final LocalDate startDateFixed) {
        this.startDateFixed = startDateFixed;
        return this;
    }

    public GitLabGroupEpicsCreatePayloadBuilder startDateIsFixed(final Boolean startDateIsFixed) {
        this.startDateIsFixed = startDateIsFixed;
        return this;
    }

    public GitLabGroupEpicsCreatePayloadBuilder endDate(final LocalDate endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabGroupEpicsCreatePayloadBuilder dueDateFixed(final LocalDate dueDateFixed) {
        this.dueDateFixed = dueDateFixed;
        return this;
    }

    public GitLabGroupEpicsCreatePayloadBuilder dueDateIsFixed(final Boolean dueDateIsFixed) {
        this.dueDateIsFixed = dueDateIsFixed;
        return this;
    }

    public GitLabGroupEpicsCreatePayloadBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabGroupEpicsCreatePayloadBuilder parentId(final Long parentId) {
        this.parentId = parentId;
        return this;
    }

    public GitLabGroupEpicsCreatePayload build() {
        return new GitLabGroupEpicsCreatePayload(title, description, color, confidential, createdAt, startDate, startDateFixed, startDateIsFixed, endDate, dueDateFixed, dueDateIsFixed, labels, parentId);
    }
}
