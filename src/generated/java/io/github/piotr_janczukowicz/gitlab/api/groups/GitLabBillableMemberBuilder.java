package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCustomAttribute;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabBillableMemberBuilder {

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
    private String email;
    private LocalDate lastActivityOn;
    private String membershipType;
    private Boolean removable;
    private Instant createdAt;
    private Boolean isLastOwner;
    private Instant lastLoginAt;

    private GitLabBillableMemberBuilder() {}

    public static GitLabBillableMemberBuilder builder() {
        return new GitLabBillableMemberBuilder();
    }

    public static GitLabBillableMemberBuilder builder(final GitLabBillableMember from) {
        return new GitLabBillableMemberBuilder()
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
                .email(from.email())
                .lastActivityOn(from.lastActivityOn())
                .membershipType(from.membershipType())
                .removable(from.removable())
                .createdAt(from.createdAt())
                .isLastOwner(from.isLastOwner())
                .lastLoginAt(from.lastLoginAt());
    }

    public GitLabBillableMemberBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabBillableMemberBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabBillableMemberBuilder publicEmail(final String publicEmail) {
        this.publicEmail = publicEmail;
        return this;
    }

    public GitLabBillableMemberBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabBillableMemberBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabBillableMemberBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitLabBillableMemberBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabBillableMemberBuilder avatarPath(final String avatarPath) {
        this.avatarPath = avatarPath;
        return this;
    }

    public GitLabBillableMemberBuilder customAttributes(final List<GitLabCustomAttribute> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabBillableMemberBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabBillableMemberBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabBillableMemberBuilder lastActivityOn(final LocalDate lastActivityOn) {
        this.lastActivityOn = lastActivityOn;
        return this;
    }

    public GitLabBillableMemberBuilder membershipType(final String membershipType) {
        this.membershipType = membershipType;
        return this;
    }

    public GitLabBillableMemberBuilder removable(final Boolean removable) {
        this.removable = removable;
        return this;
    }

    public GitLabBillableMemberBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabBillableMemberBuilder isLastOwner(final Boolean isLastOwner) {
        this.isLastOwner = isLastOwner;
        return this;
    }

    public GitLabBillableMemberBuilder lastLoginAt(final Instant lastLoginAt) {
        this.lastLoginAt = lastLoginAt;
        return this;
    }

    public GitLabBillableMember build() {
        return new GitLabBillableMember(id, username, publicEmail, name, state, locked, avatarUrl, avatarPath, customAttributes, webUrl, email, lastActivityOn, membershipType, removable, createdAt, isLastOwner, lastLoginAt);
    }
}
