package io.github.piotr_janczukowicz.gitlab.api.accessrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCustomAttribute;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabAccessRequesterBuilder {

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
    private Instant requestedAt;

    private GitLabAccessRequesterBuilder() {}

    public static GitLabAccessRequesterBuilder builder() {
        return new GitLabAccessRequesterBuilder();
    }

    public static GitLabAccessRequesterBuilder builder(final GitLabAccessRequester from) {
        return new GitLabAccessRequesterBuilder()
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
                .requestedAt(from.requestedAt());
    }

    public GitLabAccessRequesterBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabAccessRequesterBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabAccessRequesterBuilder publicEmail(final String publicEmail) {
        this.publicEmail = publicEmail;
        return this;
    }

    public GitLabAccessRequesterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAccessRequesterBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabAccessRequesterBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitLabAccessRequesterBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabAccessRequesterBuilder avatarPath(final String avatarPath) {
        this.avatarPath = avatarPath;
        return this;
    }

    public GitLabAccessRequesterBuilder customAttributes(final List<GitLabCustomAttribute> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabAccessRequesterBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabAccessRequesterBuilder requestedAt(final Instant requestedAt) {
        this.requestedAt = requestedAt;
        return this;
    }

    public GitLabAccessRequester build() {
        return new GitLabAccessRequester(id, username, publicEmail, name, state, locked, avatarUrl, avatarPath, customAttributes, webUrl, requestedAt);
    }
}
