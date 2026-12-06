package io.github.piotr_janczukowicz.gitlab.api.projectmilestones;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabProjectMilestonesUpdatePayloadBuilder {

    private String title;
    private GitLabProjectMilestonesUpdateStateEvent stateEvent;
    private String description;
    private LocalDate dueDate;
    private LocalDate startDate;

    private GitLabProjectMilestonesUpdatePayloadBuilder() {}

    public static GitLabProjectMilestonesUpdatePayloadBuilder builder() {
        return new GitLabProjectMilestonesUpdatePayloadBuilder();
    }

    public static GitLabProjectMilestonesUpdatePayloadBuilder builder(final GitLabProjectMilestonesUpdatePayload from) {
        return new GitLabProjectMilestonesUpdatePayloadBuilder()
                .title(from.title())
                .stateEvent(from.stateEvent())
                .description(from.description())
                .dueDate(from.dueDate())
                .startDate(from.startDate());
    }

    public GitLabProjectMilestonesUpdatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabProjectMilestonesUpdatePayloadBuilder stateEvent(final GitLabProjectMilestonesUpdateStateEvent stateEvent) {
        this.stateEvent = stateEvent;
        return this;
    }

    public GitLabProjectMilestonesUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectMilestonesUpdatePayloadBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabProjectMilestonesUpdatePayloadBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabProjectMilestonesUpdatePayload build() {
        return new GitLabProjectMilestonesUpdatePayload(title, stateEvent, description, dueDate, startDate);
    }
}
