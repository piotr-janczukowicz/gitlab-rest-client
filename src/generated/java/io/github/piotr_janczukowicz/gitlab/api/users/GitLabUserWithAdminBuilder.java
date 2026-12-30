package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCustomAttribute;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIdentity;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabScimIdentity;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabUserWithAdminBuilder {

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
    private Boolean isAdmin;
    private String note;
    private Long namespaceId;
    private Long provisionedByProjectId;
    private GitLabUserBasic createdBy;
    private Boolean usingLicenseSeat;
    private Boolean isAuditor;
    private Long provisionedByGroupId;
    private Long enterpriseGroupId;
    private Instant enterpriseGroupAssociatedAt;

    private GitLabUserWithAdminBuilder() {}

    public static GitLabUserWithAdminBuilder builder() {
        return new GitLabUserWithAdminBuilder();
    }

    public static GitLabUserWithAdminBuilder builder(final GitLabUserWithAdmin from) {
        return new GitLabUserWithAdminBuilder()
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
                .scimIdentities(from.scimIdentities())
                .isAdmin(from.isAdmin())
                .note(from.note())
                .namespaceId(from.namespaceId())
                .provisionedByProjectId(from.provisionedByProjectId())
                .createdBy(from.createdBy())
                .usingLicenseSeat(from.usingLicenseSeat())
                .isAuditor(from.isAuditor())
                .provisionedByGroupId(from.provisionedByGroupId())
                .enterpriseGroupId(from.enterpriseGroupId())
                .enterpriseGroupAssociatedAt(from.enterpriseGroupAssociatedAt());
    }

    public GitLabUserWithAdminBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabUserWithAdminBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabUserWithAdminBuilder publicEmail(final String publicEmail) {
        this.publicEmail = publicEmail;
        return this;
    }

    public GitLabUserWithAdminBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabUserWithAdminBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabUserWithAdminBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitLabUserWithAdminBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabUserWithAdminBuilder avatarPath(final String avatarPath) {
        this.avatarPath = avatarPath;
        return this;
    }

    public GitLabUserWithAdminBuilder customAttributes(final List<GitLabCustomAttribute> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabUserWithAdminBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabUserWithAdminBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabUserWithAdminBuilder bio(final String bio) {
        this.bio = bio;
        return this;
    }

    public GitLabUserWithAdminBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitLabUserWithAdminBuilder linkedin(final String linkedin) {
        this.linkedin = linkedin;
        return this;
    }

    public GitLabUserWithAdminBuilder twitter(final String twitter) {
        this.twitter = twitter;
        return this;
    }

    public GitLabUserWithAdminBuilder discord(final String discord) {
        this.discord = discord;
        return this;
    }

    public GitLabUserWithAdminBuilder websiteUrl(final String websiteUrl) {
        this.websiteUrl = websiteUrl;
        return this;
    }

    public GitLabUserWithAdminBuilder github(final String github) {
        this.github = github;
        return this;
    }

    public GitLabUserWithAdminBuilder jobTitle(final String jobTitle) {
        this.jobTitle = jobTitle;
        return this;
    }

    public GitLabUserWithAdminBuilder pronouns(final String pronouns) {
        this.pronouns = pronouns;
        return this;
    }

    public GitLabUserWithAdminBuilder organization(final String organization) {
        this.organization = organization;
        return this;
    }

    public GitLabUserWithAdminBuilder bot(final Boolean bot) {
        this.bot = bot;
        return this;
    }

    public GitLabUserWithAdminBuilder workInformation(final String workInformation) {
        this.workInformation = workInformation;
        return this;
    }

    public GitLabUserWithAdminBuilder followers(final Integer followers) {
        this.followers = followers;
        return this;
    }

    public GitLabUserWithAdminBuilder following(final Integer following) {
        this.following = following;
        return this;
    }

    public GitLabUserWithAdminBuilder isFollowed(final Boolean isFollowed) {
        this.isFollowed = isFollowed;
        return this;
    }

    public GitLabUserWithAdminBuilder localTime(final String localTime) {
        this.localTime = localTime;
        return this;
    }

    public GitLabUserWithAdminBuilder lastSignInAt(final Instant lastSignInAt) {
        this.lastSignInAt = lastSignInAt;
        return this;
    }

    public GitLabUserWithAdminBuilder confirmedAt(final Instant confirmedAt) {
        this.confirmedAt = confirmedAt;
        return this;
    }

    public GitLabUserWithAdminBuilder lastActivityOn(final LocalDate lastActivityOn) {
        this.lastActivityOn = lastActivityOn;
        return this;
    }

    public GitLabUserWithAdminBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabUserWithAdminBuilder themeId(final Long themeId) {
        this.themeId = themeId;
        return this;
    }

    public GitLabUserWithAdminBuilder colorSchemeId(final Long colorSchemeId) {
        this.colorSchemeId = colorSchemeId;
        return this;
    }

    public GitLabUserWithAdminBuilder projectsLimit(final Integer projectsLimit) {
        this.projectsLimit = projectsLimit;
        return this;
    }

    public GitLabUserWithAdminBuilder currentSignInAt(final Instant currentSignInAt) {
        this.currentSignInAt = currentSignInAt;
        return this;
    }

    public GitLabUserWithAdminBuilder identities(final List<GitLabIdentity> identities) {
        this.identities = identities;
        return this;
    }

    public GitLabUserWithAdminBuilder canCreateGroup(final Boolean canCreateGroup) {
        this.canCreateGroup = canCreateGroup;
        return this;
    }

    public GitLabUserWithAdminBuilder canCreateProject(final Boolean canCreateProject) {
        this.canCreateProject = canCreateProject;
        return this;
    }

    public GitLabUserWithAdminBuilder twoFactorEnabled(final Boolean twoFactorEnabled) {
        this.twoFactorEnabled = twoFactorEnabled;
        return this;
    }

    public GitLabUserWithAdminBuilder external(final Boolean external) {
        this.external = external;
        return this;
    }

    public GitLabUserWithAdminBuilder privateProfile(final Boolean privateProfile) {
        this.privateProfile = privateProfile;
        return this;
    }

    public GitLabUserWithAdminBuilder commitEmail(final String commitEmail) {
        this.commitEmail = commitEmail;
        return this;
    }

    public GitLabUserWithAdminBuilder preferredLanguage(final String preferredLanguage) {
        this.preferredLanguage = preferredLanguage;
        return this;
    }

    public GitLabUserWithAdminBuilder sharedRunnersMinutesLimit(final Integer sharedRunnersMinutesLimit) {
        this.sharedRunnersMinutesLimit = sharedRunnersMinutesLimit;
        return this;
    }

    public GitLabUserWithAdminBuilder extraSharedRunnersMinutesLimit(final Integer extraSharedRunnersMinutesLimit) {
        this.extraSharedRunnersMinutesLimit = extraSharedRunnersMinutesLimit;
        return this;
    }

    public GitLabUserWithAdminBuilder scimIdentities(final List<GitLabScimIdentity> scimIdentities) {
        this.scimIdentities = scimIdentities;
        return this;
    }

    public GitLabUserWithAdminBuilder isAdmin(final Boolean isAdmin) {
        this.isAdmin = isAdmin;
        return this;
    }

    public GitLabUserWithAdminBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitLabUserWithAdminBuilder namespaceId(final Long namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabUserWithAdminBuilder provisionedByProjectId(final Long provisionedByProjectId) {
        this.provisionedByProjectId = provisionedByProjectId;
        return this;
    }

    public GitLabUserWithAdminBuilder createdBy(final GitLabUserBasic createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public GitLabUserWithAdminBuilder usingLicenseSeat(final Boolean usingLicenseSeat) {
        this.usingLicenseSeat = usingLicenseSeat;
        return this;
    }

    public GitLabUserWithAdminBuilder isAuditor(final Boolean isAuditor) {
        this.isAuditor = isAuditor;
        return this;
    }

    public GitLabUserWithAdminBuilder provisionedByGroupId(final Long provisionedByGroupId) {
        this.provisionedByGroupId = provisionedByGroupId;
        return this;
    }

    public GitLabUserWithAdminBuilder enterpriseGroupId(final Long enterpriseGroupId) {
        this.enterpriseGroupId = enterpriseGroupId;
        return this;
    }

    public GitLabUserWithAdminBuilder enterpriseGroupAssociatedAt(final Instant enterpriseGroupAssociatedAt) {
        this.enterpriseGroupAssociatedAt = enterpriseGroupAssociatedAt;
        return this;
    }

    public GitLabUserWithAdmin build() {
        return new GitLabUserWithAdmin(id, username, publicEmail, name, state, locked, avatarUrl, avatarPath, customAttributes, webUrl, createdAt, bio, location, linkedin, twitter, discord, websiteUrl, github, jobTitle, pronouns, organization, bot, workInformation, followers, following, isFollowed, localTime, lastSignInAt, confirmedAt, lastActivityOn, email, themeId, colorSchemeId, projectsLimit, currentSignInAt, identities, canCreateGroup, canCreateProject, twoFactorEnabled, external, privateProfile, commitEmail, preferredLanguage, sharedRunnersMinutesLimit, extraSharedRunnersMinutesLimit, scimIdentities, isAdmin, note, namespaceId, provisionedByProjectId, createdBy, usingLicenseSeat, isAuditor, provisionedByGroupId, enterpriseGroupId, enterpriseGroupAssociatedAt);
    }
}
