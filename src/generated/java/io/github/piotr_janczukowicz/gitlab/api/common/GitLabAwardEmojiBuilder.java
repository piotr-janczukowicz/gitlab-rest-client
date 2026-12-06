package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabAwardEmojiBuilder {

    private Long id;
    private String name;
    private GitLabUserBasic user;
    private Instant createdAt;
    private Instant updatedAt;
    private Long awardableId;
    private String awardableType;
    private String url;

    private GitLabAwardEmojiBuilder() {}

    public static GitLabAwardEmojiBuilder builder() {
        return new GitLabAwardEmojiBuilder();
    }

    public static GitLabAwardEmojiBuilder builder(final GitLabAwardEmoji from) {
        return new GitLabAwardEmojiBuilder()
                .id(from.id())
                .name(from.name())
                .user(from.user())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .awardableId(from.awardableId())
                .awardableType(from.awardableType())
                .url(from.url());
    }

    public GitLabAwardEmojiBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabAwardEmojiBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAwardEmojiBuilder user(final GitLabUserBasic user) {
        this.user = user;
        return this;
    }

    public GitLabAwardEmojiBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabAwardEmojiBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabAwardEmojiBuilder awardableId(final Long awardableId) {
        this.awardableId = awardableId;
        return this;
    }

    public GitLabAwardEmojiBuilder awardableType(final String awardableType) {
        this.awardableType = awardableType;
        return this;
    }

    public GitLabAwardEmojiBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabAwardEmoji build() {
        return new GitLabAwardEmoji(id, name, user, createdAt, updatedAt, awardableId, awardableType, url);
    }
}
