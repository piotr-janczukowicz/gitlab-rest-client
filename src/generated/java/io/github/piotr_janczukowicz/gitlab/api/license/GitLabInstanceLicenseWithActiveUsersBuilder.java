package io.github.piotr_janczukowicz.gitlab.api.license;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Map;

@Generated
public final class GitLabInstanceLicenseWithActiveUsersBuilder {

    private Long id;
    private String plan;
    private Instant createdAt;
    private LocalDate startsAt;
    private LocalDate expiresAt;
    private Integer historicalMax;
    private Integer maximumUserCount;
    private Map<String, Object> licensee;
    private Map<String, Object> addOns;
    private Boolean expired;
    private Integer overage;
    private Integer userLimit;
    private Integer activeUsers;

    private GitLabInstanceLicenseWithActiveUsersBuilder() {}

    public static GitLabInstanceLicenseWithActiveUsersBuilder builder() {
        return new GitLabInstanceLicenseWithActiveUsersBuilder();
    }

    public static GitLabInstanceLicenseWithActiveUsersBuilder builder(final GitLabInstanceLicenseWithActiveUsers from) {
        return new GitLabInstanceLicenseWithActiveUsersBuilder()
                .id(from.id())
                .plan(from.plan())
                .createdAt(from.createdAt())
                .startsAt(from.startsAt())
                .expiresAt(from.expiresAt())
                .historicalMax(from.historicalMax())
                .maximumUserCount(from.maximumUserCount())
                .licensee(from.licensee())
                .addOns(from.addOns())
                .expired(from.expired())
                .overage(from.overage())
                .userLimit(from.userLimit())
                .activeUsers(from.activeUsers());
    }

    public GitLabInstanceLicenseWithActiveUsersBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabInstanceLicenseWithActiveUsersBuilder plan(final String plan) {
        this.plan = plan;
        return this;
    }

    public GitLabInstanceLicenseWithActiveUsersBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabInstanceLicenseWithActiveUsersBuilder startsAt(final LocalDate startsAt) {
        this.startsAt = startsAt;
        return this;
    }

    public GitLabInstanceLicenseWithActiveUsersBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabInstanceLicenseWithActiveUsersBuilder historicalMax(final Integer historicalMax) {
        this.historicalMax = historicalMax;
        return this;
    }

    public GitLabInstanceLicenseWithActiveUsersBuilder maximumUserCount(final Integer maximumUserCount) {
        this.maximumUserCount = maximumUserCount;
        return this;
    }

    public GitLabInstanceLicenseWithActiveUsersBuilder licensee(final Map<String, Object> licensee) {
        this.licensee = licensee;
        return this;
    }

    public GitLabInstanceLicenseWithActiveUsersBuilder addOns(final Map<String, Object> addOns) {
        this.addOns = addOns;
        return this;
    }

    public GitLabInstanceLicenseWithActiveUsersBuilder expired(final Boolean expired) {
        this.expired = expired;
        return this;
    }

    public GitLabInstanceLicenseWithActiveUsersBuilder overage(final Integer overage) {
        this.overage = overage;
        return this;
    }

    public GitLabInstanceLicenseWithActiveUsersBuilder userLimit(final Integer userLimit) {
        this.userLimit = userLimit;
        return this;
    }

    public GitLabInstanceLicenseWithActiveUsersBuilder activeUsers(final Integer activeUsers) {
        this.activeUsers = activeUsers;
        return this;
    }

    public GitLabInstanceLicenseWithActiveUsers build() {
        return new GitLabInstanceLicenseWithActiveUsers(id, plan, createdAt, startsAt, expiresAt, historicalMax, maximumUserCount, licensee, addOns, expired, overage, userLimit, activeUsers);
    }
}
