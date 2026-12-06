package io.github.piotr_janczukowicz.gitlab.api.projectmilestones;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabProjectMilestonesCreatePayloadBuilder {

    private String title;
    private String description;
    private LocalDate dueDate;
    private LocalDate startDate;

    private GitLabProjectMilestonesCreatePayloadBuilder() {}

    public static GitLabProjectMilestonesCreatePayloadBuilder builder() {
        return new GitLabProjectMilestonesCreatePayloadBuilder();
    }

    public static GitLabProjectMilestonesCreatePayloadBuilder builder(final GitLabProjectMilestonesCreatePayload from) {
        return new GitLabProjectMilestonesCreatePayloadBuilder()
                .title(from.title())
                .description(from.description())
                .dueDate(from.dueDate())
                .startDate(from.startDate());
    }

    public GitLabProjectMilestonesCreatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabProjectMilestonesCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectMilestonesCreatePayloadBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabProjectMilestonesCreatePayloadBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabProjectMilestonesCreatePayload build() {
        return new GitLabProjectMilestonesCreatePayload(title, description, dueDate, startDate);
    }
}
