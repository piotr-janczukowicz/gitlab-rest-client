package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabMemberBuilder {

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
    private GitLabAccessLevel accessLevel;
    private Instant createdAt;
    private GitLabUserBasic createdBy;
    private LocalDate expiresAt;
    private Boolean twoFactorEnabled;
    private GitLabIdentity groupSamlIdentity;
    private GitLabScimIdentity groupScimIdentity;
    private String email;
    private Boolean isUsingSeat;
    private Boolean override;
    private String membershipState;
    private GitLabMemberRole memberRole;

    private GitLabMemberBuilder() {}

    public static GitLabMemberBuilder builder() {
        return new GitLabMemberBuilder();
    }

    public static GitLabMemberBuilder builder(final GitLabMember from) {
        return new GitLabMemberBuilder()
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
                .accessLevel(from.accessLevel())
                .createdAt(from.createdAt())
                .createdBy(from.createdBy())
                .expiresAt(from.expiresAt())
                .twoFactorEnabled(from.twoFactorEnabled())
                .groupSamlIdentity(from.groupSamlIdentity())
                .groupScimIdentity(from.groupScimIdentity())
                .email(from.email())
                .isUsingSeat(from.isUsingSeat())
                .override(from.override())
                .membershipState(from.membershipState())
                .memberRole(from.memberRole());
    }

    public GitLabMemberBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabMemberBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabMemberBuilder publicEmail(final String publicEmail) {
        this.publicEmail = publicEmail;
        return this;
    }

    public GitLabMemberBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabMemberBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabMemberBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitLabMemberBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabMemberBuilder avatarPath(final String avatarPath) {
        this.avatarPath = avatarPath;
        return this;
    }

    public GitLabMemberBuilder customAttributes(final List<GitLabCustomAttribute> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabMemberBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabMemberBuilder accessLevel(final GitLabAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabMemberBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabMemberBuilder createdBy(final GitLabUserBasic createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public GitLabMemberBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabMemberBuilder twoFactorEnabled(final Boolean twoFactorEnabled) {
        this.twoFactorEnabled = twoFactorEnabled;
        return this;
    }

    public GitLabMemberBuilder groupSamlIdentity(final GitLabIdentity groupSamlIdentity) {
        this.groupSamlIdentity = groupSamlIdentity;
        return this;
    }

    public GitLabMemberBuilder groupScimIdentity(final GitLabScimIdentity groupScimIdentity) {
        this.groupScimIdentity = groupScimIdentity;
        return this;
    }

    public GitLabMemberBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabMemberBuilder isUsingSeat(final Boolean isUsingSeat) {
        this.isUsingSeat = isUsingSeat;
        return this;
    }

    public GitLabMemberBuilder override(final Boolean override) {
        this.override = override;
        return this;
    }

    public GitLabMemberBuilder membershipState(final String membershipState) {
        this.membershipState = membershipState;
        return this;
    }

    public GitLabMemberBuilder memberRole(final GitLabMemberRole memberRole) {
        this.memberRole = memberRole;
        return this;
    }

    public GitLabMember build() {
        return new GitLabMember(id, username, publicEmail, name, state, locked, avatarUrl, avatarPath, customAttributes, webUrl, accessLevel, createdAt, createdBy, expiresAt, twoFactorEnabled, groupSamlIdentity, groupScimIdentity, email, isUsingSeat, override, membershipState, memberRole);
    }
}
