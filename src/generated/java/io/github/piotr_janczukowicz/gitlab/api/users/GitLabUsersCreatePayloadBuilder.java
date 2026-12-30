package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUsersCreatePayloadBuilder {

    private String email;
    private String password;
    private Boolean resetPassword;
    private Boolean skipConfirmation;
    private Boolean forceRandomPassword;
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

    private GitLabUsersCreatePayloadBuilder() {}

    public static GitLabUsersCreatePayloadBuilder builder() {
        return new GitLabUsersCreatePayloadBuilder();
    }

    public static GitLabUsersCreatePayloadBuilder builder(final GitLabUsersCreatePayload from) {
        return new GitLabUsersCreatePayloadBuilder()
                .email(from.email())
                .password(from.password())
                .resetPassword(from.resetPassword())
                .skipConfirmation(from.skipConfirmation())
                .forceRandomPassword(from.forceRandomPassword())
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

    public GitLabUsersCreatePayloadBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder resetPassword(final Boolean resetPassword) {
        this.resetPassword = resetPassword;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder skipConfirmation(final Boolean skipConfirmation) {
        this.skipConfirmation = skipConfirmation;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder forceRandomPassword(final Boolean forceRandomPassword) {
        this.forceRandomPassword = forceRandomPassword;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder linkedin(final String linkedin) {
        this.linkedin = linkedin;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder twitter(final String twitter) {
        this.twitter = twitter;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder discord(final String discord) {
        this.discord = discord;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder websiteUrl(final String websiteUrl) {
        this.websiteUrl = websiteUrl;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder github(final String github) {
        this.github = github;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder organization(final String organization) {
        this.organization = organization;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder projectsLimit(final Integer projectsLimit) {
        this.projectsLimit = projectsLimit;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder externUid(final String externUid) {
        this.externUid = externUid;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder provider(final String provider) {
        this.provider = provider;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder bio(final String bio) {
        this.bio = bio;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder jobTitle(final String jobTitle) {
        this.jobTitle = jobTitle;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder pronouns(final String pronouns) {
        this.pronouns = pronouns;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder publicEmail(final String publicEmail) {
        this.publicEmail = publicEmail;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder commitEmail(final String commitEmail) {
        this.commitEmail = commitEmail;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder admin(final Boolean admin) {
        this.admin = admin;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder canCreateGroup(final Boolean canCreateGroup) {
        this.canCreateGroup = canCreateGroup;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder external(final Boolean external) {
        this.external = external;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder themeId(final Long themeId) {
        this.themeId = themeId;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder colorSchemeId(final Long colorSchemeId) {
        this.colorSchemeId = colorSchemeId;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder privateProfile(final Boolean privateProfile) {
        this.privateProfile = privateProfile;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder viewDiffsFileByFile(final Boolean viewDiffsFileByFile) {
        this.viewDiffsFileByFile = viewDiffsFileByFile;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder policyAdvancedEditor(final Boolean policyAdvancedEditor) {
        this.policyAdvancedEditor = policyAdvancedEditor;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder sharedRunnersMinutesLimit(final Integer sharedRunnersMinutesLimit) {
        this.sharedRunnersMinutesLimit = sharedRunnersMinutesLimit;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder extraSharedRunnersMinutesLimit(final Integer extraSharedRunnersMinutesLimit) {
        this.extraSharedRunnersMinutesLimit = extraSharedRunnersMinutesLimit;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder groupIdForSaml(final Integer groupIdForSaml) {
        this.groupIdForSaml = groupIdForSaml;
        return this;
    }

    public GitLabUsersCreatePayloadBuilder auditor(final Boolean auditor) {
        this.auditor = auditor;
        return this;
    }

    public GitLabUsersCreatePayload build() {
        return new GitLabUsersCreatePayload(email, password, resetPassword, skipConfirmation, forceRandomPassword, name, username, linkedin, twitter, discord, websiteUrl, github, organization, projectsLimit, externUid, provider, bio, location, jobTitle, pronouns, publicEmail, commitEmail, admin, canCreateGroup, external, themeId, colorSchemeId, privateProfile, note, viewDiffsFileByFile, policyAdvancedEditor, sharedRunnersMinutesLimit, extraSharedRunnersMinutesLimit, groupIdForSaml, auditor);
    }
}
