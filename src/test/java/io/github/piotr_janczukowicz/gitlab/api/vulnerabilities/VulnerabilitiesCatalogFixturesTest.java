package io.github.piotr_janczukowicz.gitlab.api.vulnerabilities;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class VulnerabilitiesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupVulnerabilityExportPayloadIsCopied() {
        final GitLabGroupVulnerabilityExportPayload fixture =
                VulnerabilitiesCatalogFixtures.groupVulnerabilityExportPayload();

        assertThat(GitLabGroupVulnerabilityExportPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupVulnerabilityExportReportDataIsCopied() {
        final GitLabGroupVulnerabilityExportReportData fixture =
                VulnerabilitiesCatalogFixtures.groupVulnerabilityExportReportData();

        assertThat(GitLabGroupVulnerabilityExportReportDataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountIsCopied() {
        final GitLabGroupVulnerabilityExportReportDataVulnerabilitiesBySeverityCount fixture =
                VulnerabilitiesCatalogFixtures.groupVulnerabilityExportReportDataVulnerabilitiesBySeverityCount();

        assertThat(GitLabGroupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenGroupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountCriticalIsCopied() {
        final GitLabGroupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountCritical fixture =
                VulnerabilitiesCatalogFixtures
                        .groupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountCritical();

        assertThat(GitLabGroupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountCriticalBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenGroupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountHighIsCopied() {
        final GitLabGroupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountHigh fixture =
                VulnerabilitiesCatalogFixtures.groupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountHigh();

        assertThat(GitLabGroupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountHighBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenGroupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountInfoIsCopied() {
        final GitLabGroupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountInfo fixture =
                VulnerabilitiesCatalogFixtures.groupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountInfo();

        assertThat(GitLabGroupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountInfoBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenGroupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountLowIsCopied() {
        final GitLabGroupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountLow fixture =
                VulnerabilitiesCatalogFixtures.groupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountLow();

        assertThat(GitLabGroupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountLowBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenGroupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountMediumIsCopied() {
        final GitLabGroupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountMedium fixture =
                VulnerabilitiesCatalogFixtures.groupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountMedium();

        assertThat(GitLabGroupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountMediumBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenGroupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountUnknownIsCopied() {
        final GitLabGroupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountUnknown fixture =
                VulnerabilitiesCatalogFixtures
                        .groupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountUnknown();

        assertThat(GitLabGroupVulnerabilityExportReportDataVulnerabilitiesBySeverityCountUnknownBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectVulnerabilityArchiveExportPayloadIsCopied() {
        final GitLabProjectVulnerabilityArchiveExportPayload fixture =
                VulnerabilitiesCatalogFixtures.projectVulnerabilityArchiveExportPayload();

        assertThat(GitLabProjectVulnerabilityArchiveExportPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectVulnerabilityExportFiltersIsCopied() {
        final GitLabProjectVulnerabilityExportFilters fixture =
                VulnerabilitiesCatalogFixtures.projectVulnerabilityExportFilters();

        assertThat(GitLabProjectVulnerabilityExportFiltersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectVulnerabilityExportPayloadIsCopied() {
        final GitLabProjectVulnerabilityExportPayload fixture =
                VulnerabilitiesCatalogFixtures.projectVulnerabilityExportPayload();

        assertThat(GitLabProjectVulnerabilityExportPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectVulnerabilityExportReportDataIsCopied() {
        final GitLabProjectVulnerabilityExportReportData fixture =
                VulnerabilitiesCatalogFixtures.projectVulnerabilityExportReportData();

        assertThat(GitLabProjectVulnerabilityExportReportDataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenProjectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountIsCopied() {
        final GitLabProjectVulnerabilityExportReportDataVulnerabilitiesBySeverityCount fixture =
                VulnerabilitiesCatalogFixtures.projectVulnerabilityExportReportDataVulnerabilitiesBySeverityCount();

        assertThat(GitLabProjectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenProjectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountCriticalIsCopied() {
        final GitLabProjectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountCritical fixture =
                VulnerabilitiesCatalogFixtures
                        .projectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountCritical();

        assertThat(GitLabProjectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountCriticalBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenProjectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountHighIsCopied() {
        final GitLabProjectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountHigh fixture =
                VulnerabilitiesCatalogFixtures.projectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountHigh();

        assertThat(GitLabProjectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountHighBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenProjectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountInfoIsCopied() {
        final GitLabProjectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountInfo fixture =
                VulnerabilitiesCatalogFixtures.projectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountInfo();

        assertThat(GitLabProjectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountInfoBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenProjectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountLowIsCopied() {
        final GitLabProjectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountLow fixture =
                VulnerabilitiesCatalogFixtures.projectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountLow();

        assertThat(GitLabProjectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountLowBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenProjectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountMediumIsCopied() {
        final GitLabProjectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountMedium fixture =
                VulnerabilitiesCatalogFixtures
                        .projectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountMedium();

        assertThat(GitLabProjectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountMediumBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenProjectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountUnknownIsCopied() {
        final GitLabProjectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountUnknown fixture =
                VulnerabilitiesCatalogFixtures
                        .projectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountUnknown();

        assertThat(GitLabProjectVulnerabilityExportReportDataVulnerabilitiesBySeverityCountUnknownBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilitiesAiDetectionFlagPayloadIsCopied() {
        final GitLabVulnerabilitiesAiDetectionFlagPayload fixture =
                VulnerabilitiesCatalogFixtures.vulnerabilitiesAiDetectionFlagPayload();

        assertThat(GitLabVulnerabilitiesAiDetectionFlagPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilitiesConfirmPayloadIsCopied() {
        final GitLabVulnerabilitiesConfirmPayload fixture =
                VulnerabilitiesCatalogFixtures.vulnerabilitiesConfirmPayload();

        assertThat(GitLabVulnerabilitiesConfirmPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilitiesCreateIssueLinkPayloadIsCopied() {
        final GitLabVulnerabilitiesCreateIssueLinkPayload fixture =
                VulnerabilitiesCatalogFixtures.vulnerabilitiesCreateIssueLinkPayload();

        assertThat(GitLabVulnerabilitiesCreateIssueLinkPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilitiesResolvePayloadIsCopied() {
        final GitLabVulnerabilitiesResolvePayload fixture =
                VulnerabilitiesCatalogFixtures.vulnerabilitiesResolvePayload();

        assertThat(GitLabVulnerabilitiesResolvePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilitiesRevertPayloadIsCopied() {
        final GitLabVulnerabilitiesRevertPayload fixture =
                VulnerabilitiesCatalogFixtures.vulnerabilitiesRevertPayload();

        assertThat(GitLabVulnerabilitiesRevertPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityArchiveExportIsCopied() {
        final GitLabVulnerabilityArchiveExport fixture = VulnerabilitiesCatalogFixtures.vulnerabilityArchiveExport();

        assertThat(GitLabVulnerabilityArchiveExportBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityArchiveExportLinksIsCopied() {
        final GitLabVulnerabilityArchiveExportLinks fixture =
                VulnerabilitiesCatalogFixtures.vulnerabilityArchiveExportLinks();

        assertThat(GitLabVulnerabilityArchiveExportLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityExportIsCopied() {
        final GitLabVulnerabilityExport fixture = VulnerabilitiesCatalogFixtures.vulnerabilityExport();

        assertThat(GitLabVulnerabilityExportBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityExportLinksIsCopied() {
        final GitLabVulnerabilityExportLinks fixture = VulnerabilitiesCatalogFixtures.vulnerabilityExportLinks();

        assertThat(GitLabVulnerabilityExportLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityExportPayloadIsCopied() {
        final GitLabVulnerabilityExportPayload fixture = VulnerabilitiesCatalogFixtures.vulnerabilityExportPayload();

        assertThat(GitLabVulnerabilityExportPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityIssueLinkIsCopied() {
        final GitLabVulnerabilityIssueLink fixture = VulnerabilitiesCatalogFixtures.vulnerabilityIssueLink();

        assertThat(GitLabVulnerabilityIssueLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVulnerabilityRelatedIssueIsCopied() {
        final GitLabVulnerabilityRelatedIssue fixture = VulnerabilitiesCatalogFixtures.vulnerabilityRelatedIssue();

        assertThat(GitLabVulnerabilityRelatedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
