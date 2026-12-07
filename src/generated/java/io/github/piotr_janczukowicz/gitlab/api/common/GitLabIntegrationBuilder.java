package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class GitLabIntegrationBuilder {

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
    private Map<String, Object> properties;
    private Map<String, Object> filter;

    private GitLabIntegrationBuilder() {}

    public static GitLabIntegrationBuilder builder() {
        return new GitLabIntegrationBuilder();
    }

    public static GitLabIntegrationBuilder builder(final GitLabIntegration from) {
        return new GitLabIntegrationBuilder()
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
                .vulnerabilityEvents(from.vulnerabilityEvents())
                .properties(from.properties())
                .filter(from.filter());
    }

    public GitLabIntegrationBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabIntegrationBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabIntegrationBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitLabIntegrationBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabIntegrationBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabIntegrationBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabIntegrationBuilder commitEvents(final Boolean commitEvents) {
        this.commitEvents = commitEvents;
        return this;
    }

    public GitLabIntegrationBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabIntegrationBuilder issuesEvents(final Boolean issuesEvents) {
        this.issuesEvents = issuesEvents;
        return this;
    }

    public GitLabIntegrationBuilder incidentEvents(final Boolean incidentEvents) {
        this.incidentEvents = incidentEvents;
        return this;
    }

    public GitLabIntegrationBuilder alertEvents(final Boolean alertEvents) {
        this.alertEvents = alertEvents;
        return this;
    }

    public GitLabIntegrationBuilder confidentialIssuesEvents(final Boolean confidentialIssuesEvents) {
        this.confidentialIssuesEvents = confidentialIssuesEvents;
        return this;
    }

    public GitLabIntegrationBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabIntegrationBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabIntegrationBuilder deploymentEvents(final Boolean deploymentEvents) {
        this.deploymentEvents = deploymentEvents;
        return this;
    }

    public GitLabIntegrationBuilder noteEvents(final Boolean noteEvents) {
        this.noteEvents = noteEvents;
        return this;
    }

    public GitLabIntegrationBuilder confidentialNoteEvents(final Boolean confidentialNoteEvents) {
        this.confidentialNoteEvents = confidentialNoteEvents;
        return this;
    }

    public GitLabIntegrationBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabIntegrationBuilder wikiPageEvents(final Boolean wikiPageEvents) {
        this.wikiPageEvents = wikiPageEvents;
        return this;
    }

    public GitLabIntegrationBuilder jobEvents(final Boolean jobEvents) {
        this.jobEvents = jobEvents;
        return this;
    }

    public GitLabIntegrationBuilder commentOnEventEnabled(final Boolean commentOnEventEnabled) {
        this.commentOnEventEnabled = commentOnEventEnabled;
        return this;
    }

    public GitLabIntegrationBuilder inherited(final Boolean inherited) {
        this.inherited = inherited;
        return this;
    }

    public GitLabIntegrationBuilder vulnerabilityEvents(final Boolean vulnerabilityEvents) {
        this.vulnerabilityEvents = vulnerabilityEvents;
        return this;
    }

    public GitLabIntegrationBuilder properties(final Map<String, Object> properties) {
        this.properties = properties;
        return this;
    }

    public GitLabIntegrationBuilder filter(final Map<String, Object> filter) {
        this.filter = filter;
        return this;
    }

    public GitLabIntegration build() {
        return new GitLabIntegration(id, title, slug, createdAt, updatedAt, active, commitEvents, pushEvents, issuesEvents, incidentEvents, alertEvents, confidentialIssuesEvents, mergeRequestsEvents, tagPushEvents, deploymentEvents, noteEvents, confidentialNoteEvents, pipelineEvents, wikiPageEvents, jobEvents, commentOnEventEnabled, inherited, vulnerabilityEvents, properties, filter);
    }
}
