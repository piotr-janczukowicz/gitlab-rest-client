package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestAuthorBuilder {

    private Long id;
    private String username;
    private String publicEmail;
    private String name;
    private String state;
    private Boolean locked;
    private String avatarUrl;
    private String avatarPath;
    private List<GitLabCustomAttribute> customAttributes;
    private String webUrl;
    private Boolean bot;

    private GitLabMergeRequestAuthorBuilder() {}

    public static GitLabMergeRequestAuthorBuilder builder() {
        return new GitLabMergeRequestAuthorBuilder();
    }

    public static GitLabMergeRequestAuthorBuilder builder(final GitLabMergeRequestAuthor from) {
        return new GitLabMergeRequestAuthorBuilder()
                .id(from.id())
                .username(from.username())
                .publicEmail(from.publicEmail())
                .name(from.name())
                .state(from.state())
                .locked(from.locked())
                .avatarUrl(from.avatarUrl())
                .avatarPath(from.avatarPath())
                .customAttributes(from.customAttributes())
                .webUrl(from.webUrl())
                .bot(from.bot());
    }

    public GitLabMergeRequestAuthorBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabMergeRequestAuthorBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabMergeRequestAuthorBuilder publicEmail(final String publicEmail) {
        this.publicEmail = publicEmail;
        return this;
    }

    public GitLabMergeRequestAuthorBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabMergeRequestAuthorBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabMergeRequestAuthorBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitLabMergeRequestAuthorBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabMergeRequestAuthorBuilder avatarPath(final String avatarPath) {
        this.avatarPath = avatarPath;
        return this;
    }

    public GitLabMergeRequestAuthorBuilder customAttributes(final List<GitLabCustomAttribute> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabMergeRequestAuthorBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabMergeRequestAuthorBuilder bot(final Boolean bot) {
        this.bot = bot;
        return this;
    }

    public GitLabMergeRequestAuthor build() {
        return new GitLabMergeRequestAuthor(id, username, publicEmail, name, state, locked, avatarUrl, avatarPath, customAttributes, webUrl, bot);
    }
}
