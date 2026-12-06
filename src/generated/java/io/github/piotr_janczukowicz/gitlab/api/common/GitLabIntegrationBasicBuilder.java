package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabIntegrationBasicBuilder {

    private Long id;
    private String title;
    private String slug;
    private Instant createdAt;
    private Instant updatedAt;
    private Boolean active;
    private Boolean commitEvents;
    private Boolean pushEvents;
    private Boolean issuesEvents;
    private Boolean incidentEvents;
    private Boolean alertEvents;
    private Boolean confidentialIssuesEvents;
    private Boolean mergeRequestsEvents;
    private Boolean tagPushEvents;
    private Boolean deploymentEvents;
    private Boolean noteEvents;
    private Boolean confidentialNoteEvents;
    private Boolean pipelineEvents;
    private Boolean wikiPageEvents;
    private Boolean jobEvents;
    private Boolean commentOnEventEnabled;
    private Boolean inherited;
    private Boolean vulnerabilityEvents;

    private GitLabIntegrationBasicBuilder() {}

    public static GitLabIntegrationBasicBuilder builder() {
        return new GitLabIntegrationBasicBuilder();
    }

    public static GitLabIntegrationBasicBuilder builder(final GitLabIntegrationBasic from) {
        return new GitLabIntegrationBasicBuilder()
                .id(from.id())
                .title(from.title())
                .slug(from.slug())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .active(from.active())
                .commitEvents(from.commitEvents())
                .pushEvents(from.pushEvents())
                .issuesEvents(from.issuesEvents())
                .incidentEvents(from.incidentEvents())
                .alertEvents(from.alertEvents())
                .confidentialIssuesEvents(from.confidentialIssuesEvents())
                .mergeRequestsEvents(from.mergeRequestsEvents())
                .tagPushEvents(from.tagPushEvents())
                .deploymentEvents(from.deploymentEvents())
                .noteEvents(from.noteEvents())
                .confidentialNoteEvents(from.confidentialNoteEvents())
                .pipelineEvents(from.pipelineEvents())
                .wikiPageEvents(from.wikiPageEvents())
                .jobEvents(from.jobEvents())
                .commentOnEventEnabled(from.commentOnEventEnabled())
                .inherited(from.inherited())
                .vulnerabilityEvents(from.vulnerabilityEvents());
    }

    public GitLabIntegrationBasicBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabIntegrationBasicBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabIntegrationBasicBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitLabIntegrationBasicBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabIntegrationBasicBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabIntegrationBasicBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabIntegrationBasicBuilder commitEvents(final Boolean commitEvents) {
        this.commitEvents = commitEvents;
        return this;
    }

    public GitLabIntegrationBasicBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabIntegrationBasicBuilder issuesEvents(final Boolean issuesEvents) {
        this.issuesEvents = issuesEvents;
        return this;
    }

    public GitLabIntegrationBasicBuilder incidentEvents(final Boolean incidentEvents) {
        this.incidentEvents = incidentEvents;
        return this;
    }

    public GitLabIntegrationBasicBuilder alertEvents(final Boolean alertEvents) {
        this.alertEvents = alertEvents;
        return this;
    }

    public GitLabIntegrationBasicBuilder confidentialIssuesEvents(final Boolean confidentialIssuesEvents) {
        this.confidentialIssuesEvents = confidentialIssuesEvents;
        return this;
    }

    public GitLabIntegrationBasicBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabIntegrationBasicBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabIntegrationBasicBuilder deploymentEvents(final Boolean deploymentEvents) {
        this.deploymentEvents = deploymentEvents;
        return this;
    }

    public GitLabIntegrationBasicBuilder noteEvents(final Boolean noteEvents) {
        this.noteEvents = noteEvents;
        return this;
    }

    public GitLabIntegrationBasicBuilder confidentialNoteEvents(final Boolean confidentialNoteEvents) {
        this.confidentialNoteEvents = confidentialNoteEvents;
        return this;
    }

    public GitLabIntegrationBasicBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabIntegrationBasicBuilder wikiPageEvents(final Boolean wikiPageEvents) {
        this.wikiPageEvents = wikiPageEvents;
        return this;
    }

    public GitLabIntegrationBasicBuilder jobEvents(final Boolean jobEvents) {
        this.jobEvents = jobEvents;
        return this;
    }

    public GitLabIntegrationBasicBuilder commentOnEventEnabled(final Boolean commentOnEventEnabled) {
        this.commentOnEventEnabled = commentOnEventEnabled;
        return this;
    }

    public GitLabIntegrationBasicBuilder inherited(final Boolean inherited) {
        this.inherited = inherited;
        return this;
    }

    public GitLabIntegrationBasicBuilder vulnerabilityEvents(final Boolean vulnerabilityEvents) {
        this.vulnerabilityEvents = vulnerabilityEvents;
        return this;
    }

    public GitLabIntegrationBasic build() {
        return new GitLabIntegrationBasic(id, title, slug, createdAt, updatedAt, active, commitEvents, pushEvents, issuesEvents, incidentEvents, alertEvents, confidentialIssuesEvents, mergeRequestsEvents, tagPushEvents, deploymentEvents, noteEvents, confidentialNoteEvents, pipelineEvents, wikiPageEvents, jobEvents, commentOnEventEnabled, inherited, vulnerabilityEvents);
    }
}
