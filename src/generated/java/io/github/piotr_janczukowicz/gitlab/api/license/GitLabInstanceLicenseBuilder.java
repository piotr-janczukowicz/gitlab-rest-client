package io.github.piotr_janczukowicz.gitlab.api.license;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Map;

@Generated
public final class GitLabInstanceLicenseBuilder {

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

    private GitLabInstanceLicenseBuilder() {}

    public static GitLabInstanceLicenseBuilder builder() {
        return new GitLabInstanceLicenseBuilder();
    }

    public static GitLabInstanceLicenseBuilder builder(final GitLabInstanceLicense from) {
        return new GitLabInstanceLicenseBuilder()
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
                .userLimit(from.userLimit());
    }

    public GitLabInstanceLicenseBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabInstanceLicenseBuilder plan(final String plan) {
        this.plan = plan;
        return this;
    }

    public GitLabInstanceLicenseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabInstanceLicenseBuilder startsAt(final LocalDate startsAt) {
        this.startsAt = startsAt;
        return this;
    }

    public GitLabInstanceLicenseBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabInstanceLicenseBuilder historicalMax(final Integer historicalMax) {
        this.historicalMax = historicalMax;
        return this;
    }

    public GitLabInstanceLicenseBuilder maximumUserCount(final Integer maximumUserCount) {
        this.maximumUserCount = maximumUserCount;
        return this;
    }

    public GitLabInstanceLicenseBuilder licensee(final Map<String, Object> licensee) {
        this.licensee = licensee;
        return this;
    }

    public GitLabInstanceLicenseBuilder addOns(final Map<String, Object> addOns) {
        this.addOns = addOns;
        return this;
    }

    public GitLabInstanceLicenseBuilder expired(final Boolean expired) {
        this.expired = expired;
        return this;
    }

    public GitLabInstanceLicenseBuilder overage(final Integer overage) {
        this.overage = overage;
        return this;
    }

    public GitLabInstanceLicenseBuilder userLimit(final Integer userLimit) {
        this.userLimit = userLimit;
        return this;
    }

    public GitLabInstanceLicense build() {
        return new GitLabInstanceLicense(id, plan, createdAt, startsAt, expiresAt, historicalMax, maximumUserCount, licensee, addOns, expired, overage, userLimit);
    }
}
