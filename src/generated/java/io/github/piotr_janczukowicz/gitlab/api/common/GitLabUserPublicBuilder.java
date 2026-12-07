package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabUserPublicBuilder {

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
    private Instant lastSignInAt;
    private Instant confirmedAt;
    private LocalDate lastActivityOn;
    private String email;
    private Long themeId;
    private Long colorSchemeId;
    private Integer projectsLimit;
    private Instant currentSignInAt;
    private List<GitLabIdentity> identities;
    private Boolean canCreateGroup;
    private Boolean canCreateProject;
    private Boolean twoFactorEnabled;
    private Boolean external;
    private Boolean privateProfile;
    private String commitEmail;
    private String preferredLanguage;
    private Integer sharedRunnersMinutesLimit;
    private Integer extraSharedRunnersMinutesLimit;
    private List<GitLabScimIdentity> scimIdentities;

    private GitLabUserPublicBuilder() {}

    public static GitLabUserPublicBuilder builder() {
        return new GitLabUserPublicBuilder();
    }

    public static GitLabUserPublicBuilder builder(final GitLabUserPublic from) {
        return new GitLabUserPublicBuilder()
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
                .lastSignInAt(from.lastSignInAt())
                .confirmedAt(from.confirmedAt())
                .lastActivityOn(from.lastActivityOn())
                .email(from.email())
                .themeId(from.themeId())
                .colorSchemeId(from.colorSchemeId())
                .projectsLimit(from.projectsLimit())
                .currentSignInAt(from.currentSignInAt())
                .identities(from.identities())
                .canCreateGroup(from.canCreateGroup())
                .canCreateProject(from.canCreateProject())
                .twoFactorEnabled(from.twoFactorEnabled())
                .external(from.external())
                .privateProfile(from.privateProfile())
                .commitEmail(from.commitEmail())
                .preferredLanguage(from.preferredLanguage())
                .sharedRunnersMinutesLimit(from.sharedRunnersMinutesLimit())
                .extraSharedRunnersMinutesLimit(from.extraSharedRunnersMinutesLimit())
                .scimIdentities(from.scimIdentities());
    }

    public GitLabUserPublicBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabUserPublicBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabUserPublicBuilder publicEmail(final String publicEmail) {
        this.publicEmail = publicEmail;
        return this;
    }

    public GitLabUserPublicBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabUserPublicBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabUserPublicBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitLabUserPublicBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabUserPublicBuilder avatarPath(final String avatarPath) {
        this.avatarPath = avatarPath;
        return this;
    }

    public GitLabUserPublicBuilder customAttributes(final List<GitLabCustomAttribute> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabUserPublicBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabUserPublicBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabUserPublicBuilder bio(final String bio) {
        this.bio = bio;
        return this;
    }

    public GitLabUserPublicBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitLabUserPublicBuilder linkedin(final String linkedin) {
        this.linkedin = linkedin;
        return this;
    }

    public GitLabUserPublicBuilder twitter(final String twitter) {
        this.twitter = twitter;
        return this;
    }

    public GitLabUserPublicBuilder discord(final String discord) {
        this.discord = discord;
        return this;
    }

    public GitLabUserPublicBuilder websiteUrl(final String websiteUrl) {
        this.websiteUrl = websiteUrl;
        return this;
    }

    public GitLabUserPublicBuilder github(final String github) {
        this.github = github;
        return this;
    }

    public GitLabUserPublicBuilder jobTitle(final String jobTitle) {
        this.jobTitle = jobTitle;
        return this;
    }

    public GitLabUserPublicBuilder pronouns(final String pronouns) {
        this.pronouns = pronouns;
        return this;
    }

    public GitLabUserPublicBuilder organization(final String organization) {
        this.organization = organization;
        return this;
    }

    public GitLabUserPublicBuilder bot(final Boolean bot) {
        this.bot = bot;
        return this;
    }

    public GitLabUserPublicBuilder workInformation(final String workInformation) {
        this.workInformation = workInformation;
        return this;
    }

    public GitLabUserPublicBuilder followers(final Integer followers) {
        this.followers = followers;
        return this;
    }

    public GitLabUserPublicBuilder following(final Integer following) {
        this.following = following;
        return this;
    }

    public GitLabUserPublicBuilder isFollowed(final Boolean isFollowed) {
        this.isFollowed = isFollowed;
        return this;
    }

    public GitLabUserPublicBuilder localTime(final String localTime) {
        this.localTime = localTime;
        return this;
    }

    public GitLabUserPublicBuilder lastSignInAt(final Instant lastSignInAt) {
        this.lastSignInAt = lastSignInAt;
        return this;
    }

    public GitLabUserPublicBuilder confirmedAt(final Instant confirmedAt) {
        this.confirmedAt = confirmedAt;
        return this;
    }

    public GitLabUserPublicBuilder lastActivityOn(final LocalDate lastActivityOn) {
        this.lastActivityOn = lastActivityOn;
        return this;
    }

    public GitLabUserPublicBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabUserPublicBuilder themeId(final Long themeId) {
        this.themeId = themeId;
        return this;
    }

    public GitLabUserPublicBuilder colorSchemeId(final Long colorSchemeId) {
        this.colorSchemeId = colorSchemeId;
        return this;
    }

    public GitLabUserPublicBuilder projectsLimit(final Integer projectsLimit) {
        this.projectsLimit = projectsLimit;
        return this;
    }

    public GitLabUserPublicBuilder currentSignInAt(final Instant currentSignInAt) {
        this.currentSignInAt = currentSignInAt;
        return this;
    }

    public GitLabUserPublicBuilder identities(final List<GitLabIdentity> identities) {
        this.identities = identities;
        return this;
    }

    public GitLabUserPublicBuilder canCreateGroup(final Boolean canCreateGroup) {
        this.canCreateGroup = canCreateGroup;
        return this;
    }

    public GitLabUserPublicBuilder canCreateProject(final Boolean canCreateProject) {
        this.canCreateProject = canCreateProject;
        return this;
    }

    public GitLabUserPublicBuilder twoFactorEnabled(final Boolean twoFactorEnabled) {
        this.twoFactorEnabled = twoFactorEnabled;
        return this;
    }

    public GitLabUserPublicBuilder external(final Boolean external) {
        this.external = external;
        return this;
    }

    public GitLabUserPublicBuilder privateProfile(final Boolean privateProfile) {
        this.privateProfile = privateProfile;
        return this;
    }

    public GitLabUserPublicBuilder commitEmail(final String commitEmail) {
        this.commitEmail = commitEmail;
        return this;
    }

    public GitLabUserPublicBuilder preferredLanguage(final String preferredLanguage) {
        this.preferredLanguage = preferredLanguage;
        return this;
    }

    public GitLabUserPublicBuilder sharedRunnersMinutesLimit(final Integer sharedRunnersMinutesLimit) {
        this.sharedRunnersMinutesLimit = sharedRunnersMinutesLimit;
        return this;
    }

    public GitLabUserPublicBuilder extraSharedRunnersMinutesLimit(final Integer extraSharedRunnersMinutesLimit) {
        this.extraSharedRunnersMinutesLimit = extraSharedRunnersMinutesLimit;
        return this;
    }

    public GitLabUserPublicBuilder scimIdentities(final List<GitLabScimIdentity> scimIdentities) {
        this.scimIdentities = scimIdentities;
        return this;
    }

    public GitLabUserPublic build() {
        return new GitLabUserPublic(id, username, publicEmail, name, state, locked, avatarUrl, avatarPath, customAttributes, webUrl, createdAt, bio, location, linkedin, twitter, discord, websiteUrl, github, jobTitle, pronouns, organization, bot, workInformation, followers, following, isFollowed, localTime, lastSignInAt, confirmedAt, lastActivityOn, email, themeId, colorSchemeId, projectsLimit, currentSignInAt, identities, canCreateGroup, canCreateProject, twoFactorEnabled, external, privateProfile, commitEmail, preferredLanguage, sharedRunnersMinutesLimit, extraSharedRunnersMinutesLimit, scimIdentities);
    }
}
