package io.github.piotr_janczukowicz.gitlab.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DeploymentsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentApprovalIsCopied() {
        final GitLabDeploymentApproval fixture = DeploymentsCatalogFixtures.deploymentApproval();

        assertThat(GitLabDeploymentApprovalBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentApprovalSummaryIsCopied() {
        final GitLabDeploymentApprovalSummary fixture = DeploymentsCatalogFixtures.deploymentApprovalSummary();

        assertThat(GitLabDeploymentApprovalSummaryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentExtendedIsCopied() {
        final GitLabDeploymentExtended fixture = DeploymentsCatalogFixtures.deploymentExtended();

        assertThat(GitLabDeploymentExtendedBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDeploymentsApprovalPayloadIsCopied() {
        final GitLabProjectDeploymentsApprovalPayload fixture =
                DeploymentsCatalogFixtures.projectDeploymentsApprovalPayload();

        assertThat(GitLabProjectDeploymentsApprovalPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDeploymentsCreatePayloadIsCopied() {
        final GitLabProjectDeploymentsCreatePayload fixture =
                DeploymentsCatalogFixtures.projectDeploymentsCreatePayload();

        assertThat(GitLabProjectDeploymentsCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDeploymentsListFilterIsCopied() {
        final GitLabProjectDeploymentsListFilter fixture = DeploymentsCatalogFixtures.projectDeploymentsListFilter();

        assertThat(GitLabProjectDeploymentsListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDeploymentsListMergeRequestsFilterIsCopied() {
        final GitLabProjectDeploymentsListMergeRequestsFilter fixture =
                DeploymentsCatalogFixtures.projectDeploymentsListMergeRequestsFilter();

        assertThat(GitLabProjectDeploymentsListMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDeploymentsUpdatePayloadIsCopied() {
        final GitLabProjectDeploymentsUpdatePayload fixture =
                DeploymentsCatalogFixtures.projectDeploymentsUpdatePayload();

        assertThat(GitLabProjectDeploymentsUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProtectedEnvironmentsApprovalRuleForSummaryIsCopied() {
        final GitLabProtectedEnvironmentsApprovalRuleForSummary fixture =
                DeploymentsCatalogFixtures.protectedEnvironmentsApprovalRuleForSummary();

        assertThat(GitLabProtectedEnvironmentsApprovalRuleForSummaryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
