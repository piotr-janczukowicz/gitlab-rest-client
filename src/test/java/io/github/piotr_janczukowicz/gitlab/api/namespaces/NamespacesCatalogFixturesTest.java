package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class NamespacesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCiMinutesUsageIsCopied() {
        final GitLabCiMinutesUsage fixture = NamespacesCatalogFixtures.ciMinutesUsage();

        assertThat(GitLabCiMinutesUsageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceIsCopied() {
        final GitLabNamespace fixture = NamespacesCatalogFixtures.namespace();

        assertThat(GitLabNamespaceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceExistenceIsCopied() {
        final GitLabNamespaceExistence fixture = NamespacesCatalogFixtures.namespaceExistence();

        assertThat(GitLabNamespaceExistenceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespaceStorageLimitExclusionIsCopied() {
        final GitLabNamespaceStorageLimitExclusion fixture = NamespacesCatalogFixtures.namespaceStorageLimitExclusion();

        assertThat(GitLabNamespaceStorageLimitExclusionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespacesCreateStorageLimitExclusionPayloadIsCopied() {
        final GitLabNamespacesCreateStorageLimitExclusionPayload fixture =
                NamespacesCatalogFixtures.namespacesCreateStorageLimitExclusionPayload();

        assertThat(GitLabNamespacesCreateStorageLimitExclusionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespacesGetExistsFilterIsCopied() {
        final GitLabNamespacesGetExistsFilter fixture = NamespacesCatalogFixtures.namespacesGetExistsFilter();

        assertThat(GitLabNamespacesGetExistsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespacesListFilterIsCopied() {
        final GitLabNamespacesListFilter fixture = NamespacesCatalogFixtures.namespacesListFilter();

        assertThat(GitLabNamespacesListFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespacesUpdateGitlabSubscriptionAttributesIsCopied() {
        final GitLabNamespacesUpdateGitlabSubscriptionAttributes fixture =
                NamespacesCatalogFixtures.namespacesUpdateGitlabSubscriptionAttributes();

        assertThat(GitLabNamespacesUpdateGitlabSubscriptionAttributesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNamespacesUpdatePayloadIsCopied() {
        final GitLabNamespacesUpdatePayload fixture = NamespacesCatalogFixtures.namespacesUpdatePayload();

        assertThat(GitLabNamespacesUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSubscriptionIsCopied() {
        final GitLabSubscription fixture = NamespacesCatalogFixtures.subscription();

        assertThat(GitLabSubscriptionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSubscriptionBillingIsCopied() {
        final GitLabSubscriptionBilling fixture = NamespacesCatalogFixtures.subscriptionBilling();

        assertThat(GitLabSubscriptionBillingBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSubscriptionPlanIsCopied() {
        final GitLabSubscriptionPlan fixture = NamespacesCatalogFixtures.subscriptionPlan();

        assertThat(GitLabSubscriptionPlanBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSubscriptionUsageIsCopied() {
        final GitLabSubscriptionUsage fixture = NamespacesCatalogFixtures.subscriptionUsage();

        assertThat(GitLabSubscriptionUsageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
