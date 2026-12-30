package io.github.piotr_janczukowicz.gitlab.api.geosites;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GeoSitesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteIsCopied() {
        final GitLabGeoSite fixture = GeoSitesCatalogFixtures.geoSite();

        assertThat(GitLabGeoSiteBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteLinksIsCopied() {
        final GitLabGeoSiteLinks fixture = GeoSitesCatalogFixtures.geoSiteLinks();

        assertThat(GitLabGeoSiteLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusIsCopied() {
        final GitLabGeoSiteStatus fixture = GeoSitesCatalogFixtures.geoSiteStatus();

        assertThat(GitLabGeoSiteStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusAbuseIsCopied() {
        final GitLabGeoSiteStatusAbuse fixture = GeoSitesCatalogFixtures.geoSiteStatusAbuse();

        assertThat(GitLabGeoSiteStatusAbuseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusAchievementIsCopied() {
        final GitLabGeoSiteStatusAchievement fixture = GeoSitesCatalogFixtures.geoSiteStatusAchievement();

        assertThat(GitLabGeoSiteStatusAchievementBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusAiIsCopied() {
        final GitLabGeoSiteStatusAi fixture = GeoSitesCatalogFixtures.geoSiteStatusAi();

        assertThat(GitLabGeoSiteStatusAiBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusAlertIsCopied() {
        final GitLabGeoSiteStatusAlert fixture = GeoSitesCatalogFixtures.geoSiteStatusAlert();

        assertThat(GitLabGeoSiteStatusAlertBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusAppearanceIsCopied() {
        final GitLabGeoSiteStatusAppearance fixture = GeoSitesCatalogFixtures.geoSiteStatusAppearance();

        assertThat(GitLabGeoSiteStatusAppearanceBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusBulkIsCopied() {
        final GitLabGeoSiteStatusBulk fixture = GeoSitesCatalogFixtures.geoSiteStatusBulk();

        assertThat(GitLabGeoSiteStatusBulkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusCiIsCopied() {
        final GitLabGeoSiteStatusCi fixture = GeoSitesCatalogFixtures.geoSiteStatusCi();

        assertThat(GitLabGeoSiteStatusCiBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusContainerIsCopied() {
        final GitLabGeoSiteStatusContainer fixture = GeoSitesCatalogFixtures.geoSiteStatusContainer();

        assertThat(GitLabGeoSiteStatusContainerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusDependencyIsCopied() {
        final GitLabGeoSiteStatusDependency fixture = GeoSitesCatalogFixtures.geoSiteStatusDependency();

        assertThat(GitLabGeoSiteStatusDependencyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusDesignIsCopied() {
        final GitLabGeoSiteStatusDesign fixture = GeoSitesCatalogFixtures.geoSiteStatusDesign();

        assertThat(GitLabGeoSiteStatusDesignBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusDuoIsCopied() {
        final GitLabGeoSiteStatusDuo fixture = GeoSitesCatalogFixtures.geoSiteStatusDuo();

        assertThat(GitLabGeoSiteStatusDuoBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusGroupIsCopied() {
        final GitLabGeoSiteStatusGroup fixture = GeoSitesCatalogFixtures.geoSiteStatusGroup();

        assertThat(GitLabGeoSiteStatusGroupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusImportIsCopied() {
        final GitLabGeoSiteStatusImport fixture = GeoSitesCatalogFixtures.geoSiteStatusImport();

        assertThat(GitLabGeoSiteStatusImportBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusIssuableIsCopied() {
        final GitLabGeoSiteStatusIssuable fixture = GeoSitesCatalogFixtures.geoSiteStatusIssuable();

        assertThat(GitLabGeoSiteStatusIssuableBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusJobIsCopied() {
        final GitLabGeoSiteStatusJob fixture = GeoSitesCatalogFixtures.geoSiteStatusJob();

        assertThat(GitLabGeoSiteStatusJobBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusLfsIsCopied() {
        final GitLabGeoSiteStatusLfs fixture = GeoSitesCatalogFixtures.geoSiteStatusLfs();

        assertThat(GitLabGeoSiteStatusLfsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusLinksIsCopied() {
        final GitLabGeoSiteStatusLinks fixture = GeoSitesCatalogFixtures.geoSiteStatusLinks();

        assertThat(GitLabGeoSiteStatusLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusMergeIsCopied() {
        final GitLabGeoSiteStatusMerge fixture = GeoSitesCatalogFixtures.geoSiteStatusMerge();

        assertThat(GitLabGeoSiteStatusMergeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusOrganizationIsCopied() {
        final GitLabGeoSiteStatusOrganization fixture = GeoSitesCatalogFixtures.geoSiteStatusOrganization();

        assertThat(GitLabGeoSiteStatusOrganizationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusOtherIsCopied() {
        final GitLabGeoSiteStatusOther fixture = GeoSitesCatalogFixtures.geoSiteStatusOther();

        assertThat(GitLabGeoSiteStatusOtherBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusPackageIsCopied() {
        final GitLabGeoSiteStatusPackage fixture = GeoSitesCatalogFixtures.geoSiteStatusPackage();

        assertThat(GitLabGeoSiteStatusPackageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusPackagesIsCopied() {
        final GitLabGeoSiteStatusPackages fixture = GeoSitesCatalogFixtures.geoSiteStatusPackages();

        assertThat(GitLabGeoSiteStatusPackagesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusPagesIsCopied() {
        final GitLabGeoSiteStatusPages fixture = GeoSitesCatalogFixtures.geoSiteStatusPages();

        assertThat(GitLabGeoSiteStatusPagesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusPersonalIsCopied() {
        final GitLabGeoSiteStatusPersonal fixture = GeoSitesCatalogFixtures.geoSiteStatusPersonal();

        assertThat(GitLabGeoSiteStatusPersonalBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusPipelineIsCopied() {
        final GitLabGeoSiteStatusPipeline fixture = GeoSitesCatalogFixtures.geoSiteStatusPipeline();

        assertThat(GitLabGeoSiteStatusPipelineBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusProjectIsCopied() {
        final GitLabGeoSiteStatusProject fixture = GeoSitesCatalogFixtures.geoSiteStatusProject();

        assertThat(GitLabGeoSiteStatusProjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusSnippetIsCopied() {
        final GitLabGeoSiteStatusSnippet fixture = GeoSitesCatalogFixtures.geoSiteStatusSnippet();

        assertThat(GitLabGeoSiteStatusSnippetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusSupplyIsCopied() {
        final GitLabGeoSiteStatusSupply fixture = GeoSitesCatalogFixtures.geoSiteStatusSupply();

        assertThat(GitLabGeoSiteStatusSupplyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusTerraformIsCopied() {
        final GitLabGeoSiteStatusTerraform fixture = GeoSitesCatalogFixtures.geoSiteStatusTerraform();

        assertThat(GitLabGeoSiteStatusTerraformBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusUploadsIsCopied() {
        final GitLabGeoSiteStatusUploads fixture = GeoSitesCatalogFixtures.geoSiteStatusUploads();

        assertThat(GitLabGeoSiteStatusUploadsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusUserIsCopied() {
        final GitLabGeoSiteStatusUser fixture = GeoSitesCatalogFixtures.geoSiteStatusUser();

        assertThat(GitLabGeoSiteStatusUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSiteStatusVulnerabilityIsCopied() {
        final GitLabGeoSiteStatusVulnerability fixture = GeoSitesCatalogFixtures.geoSiteStatusVulnerability();

        assertThat(GitLabGeoSiteStatusVulnerabilityBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSitesCreatePayloadIsCopied() {
        final GitLabGeoSitesCreatePayload fixture = GeoSitesCatalogFixtures.geoSitesCreatePayload();

        assertThat(GitLabGeoSitesCreatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSitesGetStatusFilterIsCopied() {
        final GitLabGeoSitesGetStatusFilter fixture = GeoSitesCatalogFixtures.geoSitesGetStatusFilter();

        assertThat(GitLabGeoSitesGetStatusFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoSitesUpdatePayloadIsCopied() {
        final GitLabGeoSitesUpdatePayload fixture = GeoSitesCatalogFixtures.geoSitesUpdatePayload();

        assertThat(GitLabGeoSitesUpdatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
