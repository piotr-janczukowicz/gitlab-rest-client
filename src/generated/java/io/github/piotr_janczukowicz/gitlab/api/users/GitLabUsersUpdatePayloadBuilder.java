package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUsersUpdatePayloadBuilder {

    private String email;
    private String password;
    private Boolean skipReconfirmation;
    private String name;
    private String username;
    private String linkedin;
    private String twitter;
    private String discord;
    private String websiteUrl;
    private String github;
    private String organization;
    private Integer projectsLimit;
    private String externUid;
    private String provider;
    private String bio;
    private String location;
    private String jobTitle;
    private String pronouns;
    private String publicEmail;
    private String commitEmail;
    private Boolean admin;
    private Boolean canCreateGroup;
    private Boolean external;
    private Long themeId;
    private Long colorSchemeId;
    private Boolean privateProfile;
    private String note;
    private Boolean viewDiffsFileByFile;
    private Boolean policyAdvancedEditor;
    private Integer sharedRunnersMinutesLimit;
    private Integer extraSharedRunnersMinutesLimit;
    private Integer groupIdForSaml;
    private Boolean auditor;

    private GitLabUsersUpdatePayloadBuilder() {}

    public static GitLabUsersUpdatePayloadBuilder builder() {
        return new GitLabUsersUpdatePayloadBuilder();
    }

    public static GitLabUsersUpdatePayloadBuilder builder(final GitLabUsersUpdatePayload from) {
        return new GitLabUsersUpdatePayloadBuilder()
                .email(from.email())
                .password(from.password())
                .skipReconfirmation(from.skipReconfirmation())
                .name(from.name())
                .username(from.username())
                .linkedin(from.linkedin())
                .twitter(from.twitter())
                .discord(from.discord())
                .websiteUrl(from.websiteUrl())
                .github(from.github())
                .organization(from.organization())
                .projectsLimit(from.projectsLimit())
                .externUid(from.externUid())
                .provider(from.provider())
                .bio(from.bio())
                .location(from.location())
                .jobTitle(from.jobTitle())
                .pronouns(from.pronouns())
                .publicEmail(from.publicEmail())
                .commitEmail(from.commitEmail())
                .admin(from.admin())
                .canCreateGroup(from.canCreateGroup())
                .external(from.external())
                .themeId(from.themeId())
                .colorSchemeId(from.colorSchemeId())
                .privateProfile(from.privateProfile())
                .note(from.note())
                .viewDiffsFileByFile(from.viewDiffsFileByFile())
                .policyAdvancedEditor(from.policyAdvancedEditor())
                .sharedRunnersMinutesLimit(from.sharedRunnersMinutesLimit())
                .extraSharedRunnersMinutesLimit(from.extraSharedRunnersMinutesLimit())
                .groupIdForSaml(from.groupIdForSaml())
                .auditor(from.auditor());
    }

    public GitLabUsersUpdatePayloadBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder skipReconfirmation(final Boolean skipReconfirmation) {
        this.skipReconfirmation = skipReconfirmation;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder linkedin(final String linkedin) {
        this.linkedin = linkedin;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder twitter(final String twitter) {
        this.twitter = twitter;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder discord(final String discord) {
        this.discord = discord;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder websiteUrl(final String websiteUrl) {
        this.websiteUrl = websiteUrl;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder github(final String github) {
        this.github = github;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder organization(final String organization) {
        this.organization = organization;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder projectsLimit(final Integer projectsLimit) {
        this.projectsLimit = projectsLimit;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder externUid(final String externUid) {
        this.externUid = externUid;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder provider(final String provider) {
        this.provider = provider;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder bio(final String bio) {
        this.bio = bio;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder jobTitle(final String jobTitle) {
        this.jobTitle = jobTitle;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder pronouns(final String pronouns) {
        this.pronouns = pronouns;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder publicEmail(final String publicEmail) {
        this.publicEmail = publicEmail;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder commitEmail(final String commitEmail) {
        this.commitEmail = commitEmail;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder admin(final Boolean admin) {
        this.admin = admin;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder canCreateGroup(final Boolean canCreateGroup) {
        this.canCreateGroup = canCreateGroup;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder external(final Boolean external) {
        this.external = external;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder themeId(final Long themeId) {
        this.themeId = themeId;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder colorSchemeId(final Long colorSchemeId) {
        this.colorSchemeId = colorSchemeId;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder privateProfile(final Boolean privateProfile) {
        this.privateProfile = privateProfile;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder viewDiffsFileByFile(final Boolean viewDiffsFileByFile) {
        this.viewDiffsFileByFile = viewDiffsFileByFile;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder policyAdvancedEditor(final Boolean policyAdvancedEditor) {
        this.policyAdvancedEditor = policyAdvancedEditor;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder sharedRunnersMinutesLimit(final Integer sharedRunnersMinutesLimit) {
        this.sharedRunnersMinutesLimit = sharedRunnersMinutesLimit;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder extraSharedRunnersMinutesLimit(final Integer extraSharedRunnersMinutesLimit) {
        this.extraSharedRunnersMinutesLimit = extraSharedRunnersMinutesLimit;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder groupIdForSaml(final Integer groupIdForSaml) {
        this.groupIdForSaml = groupIdForSaml;
        return this;
    }

    public GitLabUsersUpdatePayloadBuilder auditor(final Boolean auditor) {
        this.auditor = auditor;
        return this;
    }

    public GitLabUsersUpdatePayload build() {
        return new GitLabUsersUpdatePayload(email, password, skipReconfirmation, name, username, linkedin, twitter, discord, websiteUrl, github, organization, projectsLimit, externUid, provider, bio, location, jobTitle, pronouns, publicEmail, commitEmail, admin, canCreateGroup, external, themeId, colorSchemeId, privateProfile, note, viewDiffsFileByFile, policyAdvancedEditor, sharedRunnersMinutesLimit, extraSharedRunnersMinutesLimit, groupIdForSaml, auditor);
    }
}
