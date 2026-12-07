package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabWorkItemsEmailParticipantBuilder {

    private Long id;
    private String email;
    private Instant createdAt;
    private Instant updatedAt;

    private GitLabWorkItemsEmailParticipantBuilder() {}

    public static GitLabWorkItemsEmailParticipantBuilder builder() {
        return new GitLabWorkItemsEmailParticipantBuilder();
    }

    public static GitLabWorkItemsEmailParticipantBuilder builder(final GitLabWorkItemsEmailParticipant from) {
        return new GitLabWorkItemsEmailParticipantBuilder()
                .id(from.id())
                .email(from.email())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitLabWorkItemsEmailParticipantBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemsEmailParticipantBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabWorkItemsEmailParticipantBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWorkItemsEmailParticipantBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWorkItemsEmailParticipant build() {
        return new GitLabWorkItemsEmailParticipant(id, email, createdAt, updatedAt);
    }
}
