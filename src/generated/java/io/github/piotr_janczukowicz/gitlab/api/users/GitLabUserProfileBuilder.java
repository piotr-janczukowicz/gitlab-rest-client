package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCustomAttribute;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabUserProfileBuilder {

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
    private String bioHtml;
    private String localTimeIso8601;

    private GitLabUserProfileBuilder() {}

    public static GitLabUserProfileBuilder builder() {
        return new GitLabUserProfileBuilder();
    }

    public static GitLabUserProfileBuilder builder(final GitLabUserProfile from) {
        return new GitLabUserProfileBuilder()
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
                .localTime(from.localTime())
                .bioHtml(from.bioHtml())
                .localTimeIso8601(from.localTimeIso8601());
    }

    public GitLabUserProfileBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabUserProfileBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabUserProfileBuilder publicEmail(final String publicEmail) {
        this.publicEmail = publicEmail;
        return this;
    }

    public GitLabUserProfileBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabUserProfileBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabUserProfileBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitLabUserProfileBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabUserProfileBuilder avatarPath(final String avatarPath) {
        this.avatarPath = avatarPath;
        return this;
    }

    public GitLabUserProfileBuilder customAttributes(final List<GitLabCustomAttribute> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabUserProfileBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabUserProfileBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabUserProfileBuilder bio(final String bio) {
        this.bio = bio;
        return this;
    }

    public GitLabUserProfileBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitLabUserProfileBuilder linkedin(final String linkedin) {
        this.linkedin = linkedin;
        return this;
    }

    public GitLabUserProfileBuilder twitter(final String twitter) {
        this.twitter = twitter;
        return this;
    }

    public GitLabUserProfileBuilder discord(final String discord) {
        this.discord = discord;
        return this;
    }

    public GitLabUserProfileBuilder websiteUrl(final String websiteUrl) {
        this.websiteUrl = websiteUrl;
        return this;
    }

    public GitLabUserProfileBuilder github(final String github) {
        this.github = github;
        return this;
    }

    public GitLabUserProfileBuilder jobTitle(final String jobTitle) {
        this.jobTitle = jobTitle;
        return this;
    }

    public GitLabUserProfileBuilder pronouns(final String pronouns) {
        this.pronouns = pronouns;
        return this;
    }

    public GitLabUserProfileBuilder organization(final String organization) {
        this.organization = organization;
        return this;
    }

    public GitLabUserProfileBuilder bot(final Boolean bot) {
        this.bot = bot;
        return this;
    }

    public GitLabUserProfileBuilder workInformation(final String workInformation) {
        this.workInformation = workInformation;
        return this;
    }

    public GitLabUserProfileBuilder followers(final Integer followers) {
        this.followers = followers;
        return this;
    }

    public GitLabUserProfileBuilder following(final Integer following) {
        this.following = following;
        return this;
    }

    public GitLabUserProfileBuilder isFollowed(final Boolean isFollowed) {
        this.isFollowed = isFollowed;
        return this;
    }

    public GitLabUserProfileBuilder localTime(final String localTime) {
        this.localTime = localTime;
        return this;
    }

    public GitLabUserProfileBuilder bioHtml(final String bioHtml) {
        this.bioHtml = bioHtml;
        return this;
    }

    public GitLabUserProfileBuilder localTimeIso8601(final String localTimeIso8601) {
        this.localTimeIso8601 = localTimeIso8601;
        return this;
    }

    public GitLabUserProfile build() {
        return new GitLabUserProfile(id, username, publicEmail, name, state, locked, avatarUrl, avatarPath, customAttributes, webUrl, createdAt, bio, location, linkedin, twitter, discord, websiteUrl, github, jobTitle, pronouns, organization, bot, workInformation, followers, following, isFollowed, localTime, bioHtml, localTimeIso8601);
    }
}
