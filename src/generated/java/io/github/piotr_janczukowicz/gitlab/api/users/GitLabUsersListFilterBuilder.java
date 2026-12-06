package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class GitLabUsersListFilterBuilder {

    private String username;
    private String externUid;
    private String publicEmail;
    private String provider;
    private String search;
    private Boolean active;
    private Boolean humans;
    private Boolean external;
    private Boolean blocked;
    private Instant createdAfter;
    private Instant createdBefore;
    private Boolean withoutProjects;
    private Boolean withoutProjectBots;
    private Boolean admins;
    private String twoFactor;
    private Boolean excludeActive;
    private Boolean excludeExternal;
    private Boolean excludeHumans;
    private Boolean excludeInternal;
    private Boolean withCustomAttributes;
    private Map<String, Object> customAttributes;
    private Boolean skipLdap;
    private Boolean auditors;

    private GitLabUsersListFilterBuilder() {}

    public static GitLabUsersListFilterBuilder builder() {
        return new GitLabUsersListFilterBuilder();
    }

    public static GitLabUsersListFilterBuilder builder(final GitLabUsersListFilter from) {
        return new GitLabUsersListFilterBuilder()
                .username(from.username())
                .externUid(from.externUid())
                .publicEmail(from.publicEmail())
                .provider(from.provider())
                .search(from.search())
                .active(from.active())
                .humans(from.humans())
                .external(from.external())
                .blocked(from.blocked())
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .withoutProjects(from.withoutProjects())
                .withoutProjectBots(from.withoutProjectBots())
                .admins(from.admins())
                .twoFactor(from.twoFactor())
                .excludeActive(from.excludeActive())
                .excludeExternal(from.excludeExternal())
                .excludeHumans(from.excludeHumans())
                .excludeInternal(from.excludeInternal())
                .withCustomAttributes(from.withCustomAttributes())
                .customAttributes(from.customAttributes())
                .skipLdap(from.skipLdap())
                .auditors(from.auditors());
    }

    public GitLabUsersListFilterBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabUsersListFilterBuilder externUid(final String externUid) {
        this.externUid = externUid;
        return this;
    }

    public GitLabUsersListFilterBuilder publicEmail(final String publicEmail) {
        this.publicEmail = publicEmail;
        return this;
    }

    public GitLabUsersListFilterBuilder provider(final String provider) {
        this.provider = provider;
        return this;
    }

    public GitLabUsersListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabUsersListFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabUsersListFilterBuilder humans(final Boolean humans) {
        this.humans = humans;
        return this;
    }

    public GitLabUsersListFilterBuilder external(final Boolean external) {
        this.external = external;
        return this;
    }

    public GitLabUsersListFilterBuilder blocked(final Boolean blocked) {
        this.blocked = blocked;
        return this;
    }

    public GitLabUsersListFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabUsersListFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabUsersListFilterBuilder withoutProjects(final Boolean withoutProjects) {
        this.withoutProjects = withoutProjects;
        return this;
    }

    public GitLabUsersListFilterBuilder withoutProjectBots(final Boolean withoutProjectBots) {
        this.withoutProjectBots = withoutProjectBots;
        return this;
    }

    public GitLabUsersListFilterBuilder admins(final Boolean admins) {
        this.admins = admins;
        return this;
    }

    public GitLabUsersListFilterBuilder twoFactor(final String twoFactor) {
        this.twoFactor = twoFactor;
        return this;
    }

    public GitLabUsersListFilterBuilder excludeActive(final Boolean excludeActive) {
        this.excludeActive = excludeActive;
        return this;
    }

    public GitLabUsersListFilterBuilder excludeExternal(final Boolean excludeExternal) {
        this.excludeExternal = excludeExternal;
        return this;
    }

    public GitLabUsersListFilterBuilder excludeHumans(final Boolean excludeHumans) {
        this.excludeHumans = excludeHumans;
        return this;
    }

    public GitLabUsersListFilterBuilder excludeInternal(final Boolean excludeInternal) {
        this.excludeInternal = excludeInternal;
        return this;
    }

    public GitLabUsersListFilterBuilder withCustomAttributes(final Boolean withCustomAttributes) {
        this.withCustomAttributes = withCustomAttributes;
        return this;
    }

    public GitLabUsersListFilterBuilder customAttributes(final Map<String, Object> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabUsersListFilterBuilder skipLdap(final Boolean skipLdap) {
        this.skipLdap = skipLdap;
        return this;
    }

    public GitLabUsersListFilterBuilder auditors(final Boolean auditors) {
        this.auditors = auditors;
        return this;
    }

    public GitLabUsersListFilter build() {
        return new GitLabUsersListFilter(username, externUid, publicEmail, provider, search, active, humans, external, blocked, createdAfter, createdBefore, withoutProjects, withoutProjectBots, admins, twoFactor, excludeActive, excludeExternal, excludeHumans, excludeInternal, withCustomAttributes, customAttributes, skipLdap, auditors);
    }
}
