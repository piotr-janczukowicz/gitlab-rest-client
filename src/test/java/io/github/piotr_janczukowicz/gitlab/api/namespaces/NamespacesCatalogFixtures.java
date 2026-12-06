package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

public final class NamespacesCatalogFixtures {

    private NamespacesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabCiMinutesUsage ciMinutesUsage() {
        return GitLabCiMinutesUsageBuilder.builder()
                .totalMinutesUsed(1)
                .monthlyMinutesUsed(1)
                .purchasedMinutesUsed(1)
                .build();
    }

    public static GitLabNamespace namespace() {
        return GitLabNamespaceBuilder.builder()
                .id(3_000_000_000L)
                .name("project")
                .path("my_project")
                .kind("project")
                .fullPath("group/my_project")
                .parentId(3_000_000_000L)
                .avatarUrl("https://example.com/avatar/12345")
                .webUrl("https://example.com/group/my_project")
                .membersCountWithDescendants(1)
                .rootRepositorySize(3_000_000_000L)
                .projectsCount(1)
                .sharedRunnersMinutesLimit(1)
                .ciMinutesUsage(ciMinutesUsage())
                .extraSharedRunnersMinutesLimit(1)
                .additionalPurchasedStorageSize(3_000_000_000L)
                .additionalPurchasedStorageEndsOn(LocalDate.parse("2026-01-01"))
                .billableMembersCount(1)
                .seatsInUse(1)
                .maxSeatsUsed(1)
                .maxSeatsUsedChangedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .endDate(LocalDate.parse("2026-01-01"))
                .plan("default")
                .trialEndsOn(LocalDate.parse("2026-01-01"))
                .trial(true)
                .build();
    }

    public static GitLabNamespaceExistence namespaceExistence() {
        return GitLabNamespaceExistenceBuilder.builder()
                .exists(true)
                .suggests(List.of("my-group1"))
                .build();
    }

    public static GitLabNamespaceStorageLimitExclusion namespaceStorageLimitExclusion() {
        return GitLabNamespaceStorageLimitExclusionBuilder.builder()
                .id(3_000_000_000L)
                .namespaceId(3_000_000_000L)
                .namespaceName("GitLab")
                .reason("a reason")
                .build();
    }

    public static GitLabNamespacesCreateStorageLimitExclusionPayload namespacesCreateStorageLimitExclusionPayload() {
        return GitLabNamespacesCreateStorageLimitExclusionPayloadBuilder.builder()
                .reason("reason")
                .build();
    }

    public static GitLabNamespacesGetExistsFilter namespacesGetExistsFilter() {
        return GitLabNamespacesGetExistsFilterBuilder.builder()
                .parentId(3_000_000_000L)
                .build();
    }

    public static GitLabNamespacesListFilter namespacesListFilter() {
        return GitLabNamespacesListFilterBuilder.builder()
                .search("search")
                .ownedOnly(true)
                .topLevelOnly(true)
                .fullPathSearch(true)
                .requestedHostedPlan("requested_hosted_plan")
                .build();
    }

    public static GitLabNamespacesUpdateGitlabSubscriptionAttributes namespacesUpdateGitlabSubscriptionAttributes() {
        return GitLabNamespacesUpdateGitlabSubscriptionAttributesBuilder.builder()
                .startDate(LocalDate.parse("2026-01-01"))
                .seats(1)
                .maxSeatsUsed(1)
                .planCode("plan_code")
                .endDate(LocalDate.parse("2026-01-01"))
                .autoRenew(true)
                .trial(true)
                .trialEndsOn(LocalDate.parse("2026-01-01"))
                .trialStartsOn(LocalDate.parse("2026-01-01"))
                .trialExtensionType(1)
                .build();
    }

    public static GitLabNamespacesUpdatePayload namespacesUpdatePayload() {
        return GitLabNamespacesUpdatePayloadBuilder.builder()
                .sharedRunnersMinutesLimit(1)
                .extraSharedRunnersMinutesLimit(1)
                .additionalPurchasedStorageSize(3_000_000_000L)
                .additionalPurchasedStorageEndsOn(LocalDate.parse("2026-01-01"))
                .gitlabSubscriptionAttributes(namespacesUpdateGitlabSubscriptionAttributes())
                .build();
    }

    public static GitLabSubscription subscription() {
        return GitLabSubscriptionBuilder.builder()
                .plan(subscriptionPlan())
                .usage(subscriptionUsage())
                .billing(subscriptionBilling())
                .build();
    }

    public static GitLabSubscriptionBilling subscriptionBilling() {
        return GitLabSubscriptionBillingBuilder.builder()
                .subscriptionStartDate(LocalDate.parse("2026-01-01"))
                .subscriptionEndDate(LocalDate.parse("2026-01-01"))
                .trialEndsOn(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitLabSubscriptionPlan subscriptionPlan() {
        return GitLabSubscriptionPlanBuilder.builder()
                .code("code")
                .name("name")
                .trial(true)
                .autoRenew(true)
                .upgradable(true)
                .excludeGuests(true)
                .build();
    }

    public static GitLabSubscriptionUsage subscriptionUsage() {
        return GitLabSubscriptionUsageBuilder.builder()
                .seatsInSubscription(1)
                .seatsInUse(1)
                .maxSeatsUsed(1)
                .seatsOwed(1)
                .build();
    }
}
