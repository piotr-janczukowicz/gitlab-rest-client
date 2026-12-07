package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCustomAttribute;
import java.util.List;

@Generated
public final class GitLabWorkItemsAuthorBuilder {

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
    private String webPath;

    private GitLabWorkItemsAuthorBuilder() {}

    public static GitLabWorkItemsAuthorBuilder builder() {
        return new GitLabWorkItemsAuthorBuilder();
    }

    public static GitLabWorkItemsAuthorBuilder builder(final GitLabWorkItemsAuthor from) {
        return new GitLabWorkItemsAuthorBuilder()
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
                .webPath(from.webPath());
    }

    public GitLabWorkItemsAuthorBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemsAuthorBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabWorkItemsAuthorBuilder publicEmail(final String publicEmail) {
        this.publicEmail = publicEmail;
        return this;
    }

    public GitLabWorkItemsAuthorBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWorkItemsAuthorBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabWorkItemsAuthorBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitLabWorkItemsAuthorBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabWorkItemsAuthorBuilder avatarPath(final String avatarPath) {
        this.avatarPath = avatarPath;
        return this;
    }

    public GitLabWorkItemsAuthorBuilder customAttributes(final List<GitLabCustomAttribute> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabWorkItemsAuthorBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabWorkItemsAuthorBuilder webPath(final String webPath) {
        this.webPath = webPath;
        return this;
    }

    public GitLabWorkItemsAuthor build() {
        return new GitLabWorkItemsAuthor(id, username, publicEmail, name, state, locked, avatarUrl, avatarPath, customAttributes, webUrl, webPath);
    }
}
