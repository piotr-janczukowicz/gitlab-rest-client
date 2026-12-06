package io.github.piotr_janczukowicz.gitlab.api.events;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabInstanceEventsListUsersEventsFilterBuilder {

    private String action;
    private GitLabInstanceEventsListUsersEventsTargetType targetType;
    private LocalDate before;
    private LocalDate after;
    private GitLabInstanceEventsListUsersEventsSort sort;

    private GitLabInstanceEventsListUsersEventsFilterBuilder() {}

    public static GitLabInstanceEventsListUsersEventsFilterBuilder builder() {
        return new GitLabInstanceEventsListUsersEventsFilterBuilder();
    }

    public static GitLabInstanceEventsListUsersEventsFilterBuilder builder(final GitLabInstanceEventsListUsersEventsFilter from) {
        return new GitLabInstanceEventsListUsersEventsFilterBuilder()
                .action(from.action())
                .targetType(from.targetType())
                .before(from.before())
                .after(from.after())
                .sort(from.sort());
    }

    public GitLabInstanceEventsListUsersEventsFilterBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitLabInstanceEventsListUsersEventsFilterBuilder targetType(final GitLabInstanceEventsListUsersEventsTargetType targetType) {
        this.targetType = targetType;
        return this;
    }

    public GitLabInstanceEventsListUsersEventsFilterBuilder before(final LocalDate before) {
        this.before = before;
        return this;
    }

    public GitLabInstanceEventsListUsersEventsFilterBuilder after(final LocalDate after) {
        this.after = after;
        return this;
    }

    public GitLabInstanceEventsListUsersEventsFilterBuilder sort(final GitLabInstanceEventsListUsersEventsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabInstanceEventsListUsersEventsFilter build() {
        return new GitLabInstanceEventsListUsersEventsFilter(action, targetType, before, after, sort);
    }
}
