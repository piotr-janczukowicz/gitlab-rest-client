package io.github.piotr_janczukowicz.gitlab.api.issues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class IssuesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupIssuesListFilterIsCopied() {
        final GitLabGroupIssuesListFilter fixture = IssuesCatalogFixtures.groupIssuesListFilter();

        assertThat(GitLabGroupIssuesListFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceIssuesCallIssuesStatisticsFilterIsCopied() {
        final GitLabInstanceIssuesCallIssuesStatisticsFilter fixture =
                IssuesCatalogFixtures.instanceIssuesCallIssuesStatisticsFilter();

        assertThat(GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceIssuesListFilterIsCopied() {
        final GitLabInstanceIssuesListFilter fixture = IssuesCatalogFixtures.instanceIssuesListFilter();

        assertThat(GitLabInstanceIssuesListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssuableMetricImageIsCopied() {
        final GitLabIssuableMetricImage fixture = IssuesCatalogFixtures.issuableMetricImage();

        assertThat(GitLabIssuableMetricImageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueIsCopied() {
        final GitLabIssue fixture = IssuesCatalogFixtures.issue();

        assertThat(GitLabIssueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueDetailsIsCopied() {
        final GitLabIssueDetails fixture = IssuesCatalogFixtures.issueDetails();

        assertThat(GitLabIssueDetailsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueDetailsLinksIsCopied() {
        final GitLabIssueDetailsLinks fixture = IssuesCatalogFixtures.issueDetailsLinks();

        assertThat(GitLabIssueDetailsLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueLinksIsCopied() {
        final GitLabIssueLinks fixture = IssuesCatalogFixtures.issueLinks();

        assertThat(GitLabIssueLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIssuesAddSpentTimePayloadIsCopied() {
        final GitLabProjectIssuesAddSpentTimePayload fixture = IssuesCatalogFixtures.projectIssuesAddSpentTimePayload();

        assertThat(GitLabProjectIssuesAddSpentTimePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIssuesCreatePayloadIsCopied() {
        final GitLabProjectIssuesCreatePayload fixture = IssuesCatalogFixtures.projectIssuesCreatePayload();

        assertThat(GitLabProjectIssuesCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIssuesDoClonePayloadIsCopied() {
        final GitLabProjectIssuesDoClonePayload fixture = IssuesCatalogFixtures.projectIssuesDoClonePayload();

        assertThat(GitLabProjectIssuesDoClonePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIssuesListFilterIsCopied() {
        final GitLabProjectIssuesListFilter fixture = IssuesCatalogFixtures.projectIssuesListFilter();

        assertThat(GitLabProjectIssuesListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIssuesMovePayloadIsCopied() {
        final GitLabProjectIssuesMovePayload fixture = IssuesCatalogFixtures.projectIssuesMovePayload();

        assertThat(GitLabProjectIssuesMovePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIssuesReorderPayloadIsCopied() {
        final GitLabProjectIssuesReorderPayload fixture = IssuesCatalogFixtures.projectIssuesReorderPayload();

        assertThat(GitLabProjectIssuesReorderPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIssuesTimeEstimatePayloadIsCopied() {
        final GitLabProjectIssuesTimeEstimatePayload fixture = IssuesCatalogFixtures.projectIssuesTimeEstimatePayload();

        assertThat(GitLabProjectIssuesTimeEstimatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIssuesUpdateMetricImagePayloadIsCopied() {
        final GitLabProjectIssuesUpdateMetricImagePayload fixture =
                IssuesCatalogFixtures.projectIssuesUpdateMetricImagePayload();

        assertThat(GitLabProjectIssuesUpdateMetricImagePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIssuesUpdatePayloadIsCopied() {
        final GitLabProjectIssuesUpdatePayload fixture = IssuesCatalogFixtures.projectIssuesUpdatePayload();

        assertThat(GitLabProjectIssuesUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
