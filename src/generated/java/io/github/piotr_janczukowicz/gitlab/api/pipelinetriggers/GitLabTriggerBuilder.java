package io.github.piotr_janczukowicz.gitlab.api.pipelinetriggers;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;

@Generated
public final class GitLabTriggerBuilder {

    private Long id;
    private String token;
    private String description;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant lastUsed;
    private Instant expiresAt;
    private GitLabUserBasic owner;

    private GitLabTriggerBuilder() {}

    public static GitLabTriggerBuilder builder() {
        return new GitLabTriggerBuilder();
    }

    public static GitLabTriggerBuilder builder(final GitLabTrigger from) {
        return new GitLabTriggerBuilder()
                .id(from.id())
                .token(from.token())
                .description(from.description())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .lastUsed(from.lastUsed())
                .expiresAt(from.expiresAt())
                .owner(from.owner());
    }

    public GitLabTriggerBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabTriggerBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabTriggerBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabTriggerBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabTriggerBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabTriggerBuilder lastUsed(final Instant lastUsed) {
        this.lastUsed = lastUsed;
        return this;
    }

    public GitLabTriggerBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabTriggerBuilder owner(final GitLabUserBasic owner) {
        this.owner = owner;
        return this;
    }

    public GitLabTrigger build() {
        return new GitLabTrigger(id, token, description, createdAt, updatedAt, lastUsed, expiresAt, owner);
    }
}
