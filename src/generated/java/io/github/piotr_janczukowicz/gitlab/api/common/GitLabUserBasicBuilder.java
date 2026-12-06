package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUserBasicBuilder {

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

    private GitLabUserBasicBuilder() {}

    public static GitLabUserBasicBuilder builder() {
        return new GitLabUserBasicBuilder();
    }

    public static GitLabUserBasicBuilder builder(final GitLabUserBasic from) {
        return new GitLabUserBasicBuilder()
                .id(from.id())
                .username(from.username())
                .publicEmail(from.publicEmail())
                .name(from.name())
                .state(from.state())
                .locked(from.locked())
                .avatarUrl(from.avatarUrl())
                .avatarPath(from.avatarPath())
                .customAttributes(from.customAttributes())
                .webUrl(from.webUrl());
    }

    public GitLabUserBasicBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabUserBasicBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabUserBasicBuilder publicEmail(final String publicEmail) {
        this.publicEmail = publicEmail;
        return this;
    }

    public GitLabUserBasicBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabUserBasicBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabUserBasicBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitLabUserBasicBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabUserBasicBuilder avatarPath(final String avatarPath) {
        this.avatarPath = avatarPath;
        return this;
    }

    public GitLabUserBasicBuilder customAttributes(final List<GitLabCustomAttribute> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabUserBasicBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabUserBasic build() {
        return new GitLabUserBasic(id, username, publicEmail, name, state, locked, avatarUrl, avatarPath, customAttributes, webUrl);
    }
}
