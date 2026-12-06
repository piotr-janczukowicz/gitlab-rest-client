package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;

@Generated
public final class GitLabNamespaceBuilder {

    private Long id;
    private String name;
    private String path;
    private String kind;
    private String fullPath;
    private Long parentId;
    private String avatarUrl;
    private String webUrl;
    private Integer membersCountWithDescendants;
    private Long rootRepositorySize;
    private Integer projectsCount;
    private Integer sharedRunnersMinutesLimit;
    private GitLabCiMinutesUsage ciMinutesUsage;
    private Integer extraSharedRunnersMinutesLimit;
    private Long additionalPurchasedStorageSize;
    private LocalDate additionalPurchasedStorageEndsOn;
    private Integer billableMembersCount;
    private Integer seatsInUse;
    private Integer maxSeatsUsed;
    private Instant maxSeatsUsedChangedAt;
    private LocalDate endDate;
    private String plan;
    private LocalDate trialEndsOn;
    private Boolean trial;

    private GitLabNamespaceBuilder() {}

    public static GitLabNamespaceBuilder builder() {
        return new GitLabNamespaceBuilder();
    }

    public static GitLabNamespaceBuilder builder(final GitLabNamespace from) {
        return new GitLabNamespaceBuilder()
                .id(from.id())
                .name(from.name())
                .path(from.path())
                .kind(from.kind())
                .fullPath(from.fullPath())
                .parentId(from.parentId())
                .avatarUrl(from.avatarUrl())
                .webUrl(from.webUrl())
                .membersCountWithDescendants(from.membersCountWithDescendants())
                .rootRepositorySize(from.rootRepositorySize())
                .projectsCount(from.projectsCount())
                .sharedRunnersMinutesLimit(from.sharedRunnersMinutesLimit())
                .ciMinutesUsage(from.ciMinutesUsage())
                .extraSharedRunnersMinutesLimit(from.extraSharedRunnersMinutesLimit())
                .additionalPurchasedStorageSize(from.additionalPurchasedStorageSize())
                .additionalPurchasedStorageEndsOn(from.additionalPurchasedStorageEndsOn())
                .billableMembersCount(from.billableMembersCount())
                .seatsInUse(from.seatsInUse())
                .maxSeatsUsed(from.maxSeatsUsed())
                .maxSeatsUsedChangedAt(from.maxSeatsUsedChangedAt())
                .endDate(from.endDate())
                .plan(from.plan())
                .trialEndsOn(from.trialEndsOn())
                .trial(from.trial());
    }

    public GitLabNamespaceBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabNamespaceBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabNamespaceBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabNamespaceBuilder kind(final String kind) {
        this.kind = kind;
        return this;
    }

    public GitLabNamespaceBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabNamespaceBuilder parentId(final Long parentId) {
        this.parentId = parentId;
        return this;
    }

    public GitLabNamespaceBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabNamespaceBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabNamespaceBuilder membersCountWithDescendants(final Integer membersCountWithDescendants) {
        this.membersCountWithDescendants = membersCountWithDescendants;
        return this;
    }

    public GitLabNamespaceBuilder rootRepositorySize(final Long rootRepositorySize) {
        this.rootRepositorySize = rootRepositorySize;
        return this;
    }

    public GitLabNamespaceBuilder projectsCount(final Integer projectsCount) {
        this.projectsCount = projectsCount;
        return this;
    }

    public GitLabNamespaceBuilder sharedRunnersMinutesLimit(final Integer sharedRunnersMinutesLimit) {
        this.sharedRunnersMinutesLimit = sharedRunnersMinutesLimit;
        return this;
    }

    public GitLabNamespaceBuilder ciMinutesUsage(final GitLabCiMinutesUsage ciMinutesUsage) {
        this.ciMinutesUsage = ciMinutesUsage;
        return this;
    }

    public GitLabNamespaceBuilder extraSharedRunnersMinutesLimit(final Integer extraSharedRunnersMinutesLimit) {
        this.extraSharedRunnersMinutesLimit = extraSharedRunnersMinutesLimit;
        return this;
    }

    public GitLabNamespaceBuilder additionalPurchasedStorageSize(final Long additionalPurchasedStorageSize) {
        this.additionalPurchasedStorageSize = additionalPurchasedStorageSize;
        return this;
    }

    public GitLabNamespaceBuilder additionalPurchasedStorageEndsOn(final LocalDate additionalPurchasedStorageEndsOn) {
        this.additionalPurchasedStorageEndsOn = additionalPurchasedStorageEndsOn;
        return this;
    }

    public GitLabNamespaceBuilder billableMembersCount(final Integer billableMembersCount) {
        this.billableMembersCount = billableMembersCount;
        return this;
    }

    public GitLabNamespaceBuilder seatsInUse(final Integer seatsInUse) {
        this.seatsInUse = seatsInUse;
        return this;
    }

    public GitLabNamespaceBuilder maxSeatsUsed(final Integer maxSeatsUsed) {
        this.maxSeatsUsed = maxSeatsUsed;
        return this;
    }

    public GitLabNamespaceBuilder maxSeatsUsedChangedAt(final Instant maxSeatsUsedChangedAt) {
        this.maxSeatsUsedChangedAt = maxSeatsUsedChangedAt;
        return this;
    }

    public GitLabNamespaceBuilder endDate(final LocalDate endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabNamespaceBuilder plan(final String plan) {
        this.plan = plan;
        return this;
    }

    public GitLabNamespaceBuilder trialEndsOn(final LocalDate trialEndsOn) {
        this.trialEndsOn = trialEndsOn;
        return this;
    }

    public GitLabNamespaceBuilder trial(final Boolean trial) {
        this.trial = trial;
        return this;
    }

    public GitLabNamespace build() {
        return new GitLabNamespace(id, name, path, kind, fullPath, parentId, avatarUrl, webUrl, membersCountWithDescendants, rootRepositorySize, projectsCount, sharedRunnersMinutesLimit, ciMinutesUsage, extraSharedRunnersMinutesLimit, additionalPurchasedStorageSize, additionalPurchasedStorageEndsOn, billableMembersCount, seatsInUse, maxSeatsUsed, maxSeatsUsedChangedAt, endDate, plan, trialEndsOn, trial);
    }
}
