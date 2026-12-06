package io.github.piotr_janczukowicz.gitlab.api.events;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabProjectEventsListFilterBuilder {

    private String action;
    private GitLabProjectEventsListTargetType targetType;
    private LocalDate before;
    private LocalDate after;
    private GitLabProjectEventsListSort sort;

    private GitLabProjectEventsListFilterBuilder() {}

    public static GitLabProjectEventsListFilterBuilder builder() {
        return new GitLabProjectEventsListFilterBuilder();
    }

    public static GitLabProjectEventsListFilterBuilder builder(final GitLabProjectEventsListFilter from) {
        return new GitLabProjectEventsListFilterBuilder()
                .action(from.action())
                .targetType(from.targetType())
                .before(from.before())
                .after(from.after())
                .sort(from.sort());
    }

    public GitLabProjectEventsListFilterBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitLabProjectEventsListFilterBuilder targetType(final GitLabProjectEventsListTargetType targetType) {
        this.targetType = targetType;
        return this;
    }

    public GitLabProjectEventsListFilterBuilder before(final LocalDate before) {
        this.before = before;
        return this;
    }

    public GitLabProjectEventsListFilterBuilder after(final LocalDate after) {
        this.after = after;
        return this;
    }

    public GitLabProjectEventsListFilterBuilder sort(final GitLabProjectEventsListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectEventsListFilter build() {
        return new GitLabProjectEventsListFilter(action, targetType, before, after, sort);
    }
}
