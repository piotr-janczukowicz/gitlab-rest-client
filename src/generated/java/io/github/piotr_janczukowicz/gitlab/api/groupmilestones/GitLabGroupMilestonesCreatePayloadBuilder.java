package io.github.piotr_janczukowicz.gitlab.api.groupmilestones;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabGroupMilestonesCreatePayloadBuilder {

    private String title;
    private String description;
    private LocalDate dueDate;
    private LocalDate startDate;

    private GitLabGroupMilestonesCreatePayloadBuilder() {}

    public static GitLabGroupMilestonesCreatePayloadBuilder builder() {
        return new GitLabGroupMilestonesCreatePayloadBuilder();
    }

    public static GitLabGroupMilestonesCreatePayloadBuilder builder(final GitLabGroupMilestonesCreatePayload from) {
        return new GitLabGroupMilestonesCreatePayloadBuilder()
                .title(from.title())
                .description(from.description())
                .dueDate(from.dueDate())
                .startDate(from.startDate());
    }

    public GitLabGroupMilestonesCreatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabGroupMilestonesCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupMilestonesCreatePayloadBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabGroupMilestonesCreatePayloadBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabGroupMilestonesCreatePayload build() {
        return new GitLabGroupMilestonesCreatePayload(title, description, dueDate, startDate);
    }
}
