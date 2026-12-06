package io.github.piotr_janczukowicz.gitlab.api.events;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabInstanceEventsListEventsFilterBuilder {

    private String scope;
    private String action;
    private GitLabInstanceEventsListEventsTargetType targetType;
    private LocalDate before;
    private LocalDate after;
    private GitLabInstanceEventsListEventsSort sort;

    private GitLabInstanceEventsListEventsFilterBuilder() {}

    public static GitLabInstanceEventsListEventsFilterBuilder builder() {
        return new GitLabInstanceEventsListEventsFilterBuilder();
    }

    public static GitLabInstanceEventsListEventsFilterBuilder builder(final GitLabInstanceEventsListEventsFilter from) {
        return new GitLabInstanceEventsListEventsFilterBuilder()
                .scope(from.scope())
                .action(from.action())
                .targetType(from.targetType())
                .before(from.before())
                .after(from.after())
                .sort(from.sort());
    }

    public GitLabInstanceEventsListEventsFilterBuilder scope(final String scope) {
        this.scope = scope;
        return this;
    }

    public GitLabInstanceEventsListEventsFilterBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitLabInstanceEventsListEventsFilterBuilder targetType(final GitLabInstanceEventsListEventsTargetType targetType) {
        this.targetType = targetType;
        return this;
    }

    public GitLabInstanceEventsListEventsFilterBuilder before(final LocalDate before) {
        this.before = before;
        return this;
    }

    public GitLabInstanceEventsListEventsFilterBuilder after(final LocalDate after) {
        this.after = after;
        return this;
    }

    public GitLabInstanceEventsListEventsFilterBuilder sort(final GitLabInstanceEventsListEventsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabInstanceEventsListEventsFilter build() {
        return new GitLabInstanceEventsListEventsFilter(scope, action, targetType, before, after, sort);
    }
}
