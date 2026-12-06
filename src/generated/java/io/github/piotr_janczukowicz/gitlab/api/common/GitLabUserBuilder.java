package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabUserBuilder {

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
    private Instant createdAt;
    private String bio;
    private String location;
    private String linkedin;
    private String twitter;
    private String discord;
    private String websiteUrl;
    private String github;
    private String jobTitle;
    private String pronouns;
    private String organization;
    private Boolean bot;
    private String workInformation;
    private Integer followers;
    private Integer following;
    private Boolean isFollowed;
    private String localTime;

    private GitLabUserBuilder() {}

    public static GitLabUserBuilder builder() {
        return new GitLabUserBuilder();
    }

    public static GitLabUserBuilder builder(final GitLabUser from) {
        return new GitLabUserBuilder()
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
                .createdAt(from.createdAt())
                .bio(from.bio())
                .location(from.location())
                .linkedin(from.linkedin())
                .twitter(from.twitter())
                .discord(from.discord())
                .websiteUrl(from.websiteUrl())
                .github(from.github())
                .jobTitle(from.jobTitle())
                .pronouns(from.pronouns())
                .organization(from.organization())
                .bot(from.bot())
                .workInformation(from.workInformation())
                .followers(from.followers())
                .following(from.following())
                .isFollowed(from.isFollowed())
                .localTime(from.localTime());
    }

    public GitLabUserBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabUserBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabUserBuilder publicEmail(final String publicEmail) {
        this.publicEmail = publicEmail;
        return this;
    }

    public GitLabUserBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabUserBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabUserBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitLabUserBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabUserBuilder avatarPath(final String avatarPath) {
        this.avatarPath = avatarPath;
        return this;
    }

    public GitLabUserBuilder customAttributes(final List<GitLabCustomAttribute> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabUserBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabUserBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabUserBuilder bio(final String bio) {
        this.bio = bio;
        return this;
    }

    public GitLabUserBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitLabUserBuilder linkedin(final String linkedin) {
        this.linkedin = linkedin;
        return this;
    }

    public GitLabUserBuilder twitter(final String twitter) {
        this.twitter = twitter;
        return this;
    }

    public GitLabUserBuilder discord(final String discord) {
        this.discord = discord;
        return this;
    }

    public GitLabUserBuilder websiteUrl(final String websiteUrl) {
        this.websiteUrl = websiteUrl;
        return this;
    }

    public GitLabUserBuilder github(final String github) {
        this.github = github;
        return this;
    }

    public GitLabUserBuilder jobTitle(final String jobTitle) {
        this.jobTitle = jobTitle;
        return this;
    }

    public GitLabUserBuilder pronouns(final String pronouns) {
        this.pronouns = pronouns;
        return this;
    }

    public GitLabUserBuilder organization(final String organization) {
        this.organization = organization;
        return this;
    }

    public GitLabUserBuilder bot(final Boolean bot) {
        this.bot = bot;
        return this;
    }

    public GitLabUserBuilder workInformation(final String workInformation) {
        this.workInformation = workInformation;
        return this;
    }

    public GitLabUserBuilder followers(final Integer followers) {
        this.followers = followers;
        return this;
    }

    public GitLabUserBuilder following(final Integer following) {
        this.following = following;
        return this;
    }

    public GitLabUserBuilder isFollowed(final Boolean isFollowed) {
        this.isFollowed = isFollowed;
        return this;
    }

    public GitLabUserBuilder localTime(final String localTime) {
        this.localTime = localTime;
        return this;
    }

    public GitLabUser build() {
        return new GitLabUser(id, username, publicEmail, name, state, locked, avatarUrl, avatarPath, customAttributes, webUrl, createdAt, bio, location, linkedin, twitter, discord, websiteUrl, github, jobTitle, pronouns, organization, bot, workInformation, followers, following, isFollowed, localTime);
    }
}
