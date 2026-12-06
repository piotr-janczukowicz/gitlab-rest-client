package io.github.piotr_janczukowicz.gitlab.api.groupmilestones;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabGroupMilestonesUpdatePayloadBuilder {

    private String title;
    private GitLabGroupMilestonesUpdateStateEvent stateEvent;
    private String description;
    private LocalDate dueDate;
    private LocalDate startDate;

    private GitLabGroupMilestonesUpdatePayloadBuilder() {}

    public static GitLabGroupMilestonesUpdatePayloadBuilder builder() {
        return new GitLabGroupMilestonesUpdatePayloadBuilder();
    }

    public static GitLabGroupMilestonesUpdatePayloadBuilder builder(final GitLabGroupMilestonesUpdatePayload from) {
        return new GitLabGroupMilestonesUpdatePayloadBuilder()
                .title(from.title())
                .stateEvent(from.stateEvent())
                .description(from.description())
                .dueDate(from.dueDate())
                .startDate(from.startDate());
    }

    public GitLabGroupMilestonesUpdatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabGroupMilestonesUpdatePayloadBuilder stateEvent(final GitLabGroupMilestonesUpdateStateEvent stateEvent) {
        this.stateEvent = stateEvent;
        return this;
    }

    public GitLabGroupMilestonesUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupMilestonesUpdatePayloadBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabGroupMilestonesUpdatePayloadBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabGroupMilestonesUpdatePayload build() {
        return new GitLabGroupMilestonesUpdatePayload(title, stateEvent, description, dueDate, startDate);
    }
}
