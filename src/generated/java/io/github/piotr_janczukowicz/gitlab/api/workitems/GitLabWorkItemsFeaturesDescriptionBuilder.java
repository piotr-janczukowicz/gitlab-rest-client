package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabTaskCompletionStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;

@Generated
public final class GitLabWorkItemsFeaturesDescriptionBuilder {

    private String description;
    private String descriptionHtml;
    private Boolean edited;
    private Instant lastEditedAt;
    private GitLabUserBasic lastEditedBy;
    private GitLabTaskCompletionStatus taskCompletionStatus;

    private GitLabWorkItemsFeaturesDescriptionBuilder() {}

    public static GitLabWorkItemsFeaturesDescriptionBuilder builder() {
        return new GitLabWorkItemsFeaturesDescriptionBuilder();
    }

    public static GitLabWorkItemsFeaturesDescriptionBuilder builder(final GitLabWorkItemsFeaturesDescription from) {
        return new GitLabWorkItemsFeaturesDescriptionBuilder()
                .description(from.description())
                .descriptionHtml(from.descriptionHtml())
                .edited(from.edited())
                .lastEditedAt(from.lastEditedAt())
                .lastEditedBy(from.lastEditedBy())
                .taskCompletionStatus(from.taskCompletionStatus());
    }

    public GitLabWorkItemsFeaturesDescriptionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWorkItemsFeaturesDescriptionBuilder descriptionHtml(final String descriptionHtml) {
        this.descriptionHtml = descriptionHtml;
        return this;
    }

    public GitLabWorkItemsFeaturesDescriptionBuilder edited(final Boolean edited) {
        this.edited = edited;
        return this;
    }

    public GitLabWorkItemsFeaturesDescriptionBuilder lastEditedAt(final Instant lastEditedAt) {
        this.lastEditedAt = lastEditedAt;
        return this;
    }

    public GitLabWorkItemsFeaturesDescriptionBuilder lastEditedBy(final GitLabUserBasic lastEditedBy) {
        this.lastEditedBy = lastEditedBy;
        return this;
    }

    public GitLabWorkItemsFeaturesDescriptionBuilder taskCompletionStatus(final GitLabTaskCompletionStatus taskCompletionStatus) {
        this.taskCompletionStatus = taskCompletionStatus;
        return this;
    }

    public GitLabWorkItemsFeaturesDescription build() {
        return new GitLabWorkItemsFeaturesDescription(description, descriptionHtml, edited, lastEditedAt, lastEditedBy, taskCompletionStatus);
    }
}
