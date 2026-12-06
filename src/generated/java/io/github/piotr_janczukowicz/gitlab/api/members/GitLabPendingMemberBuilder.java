package io.github.piotr_janczukowicz.gitlab.api.members;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPendingMemberBuilder {

    private Long id;
    private String name;
    private String username;
    private String email;
    private String webUrl;
    private Boolean invited;
    private String avatarUrl;
    private Boolean approved;

    private GitLabPendingMemberBuilder() {}

    public static GitLabPendingMemberBuilder builder() {
        return new GitLabPendingMemberBuilder();
    }

    public static GitLabPendingMemberBuilder builder(final GitLabPendingMember from) {
        return new GitLabPendingMemberBuilder()
                .id(from.id())
                .name(from.name())
                .username(from.username())
                .email(from.email())
                .webUrl(from.webUrl())
                .invited(from.invited())
                .avatarUrl(from.avatarUrl())
                .approved(from.approved());
    }

    public GitLabPendingMemberBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabPendingMemberBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabPendingMemberBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabPendingMemberBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabPendingMemberBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabPendingMemberBuilder invited(final Boolean invited) {
        this.invited = invited;
        return this;
    }

    public GitLabPendingMemberBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabPendingMemberBuilder approved(final Boolean approved) {
        this.approved = approved;
        return this;
    }

    public GitLabPendingMember build() {
        return new GitLabPendingMember(id, name, username, email, webUrl, invited, avatarUrl, approved);
    }
}
