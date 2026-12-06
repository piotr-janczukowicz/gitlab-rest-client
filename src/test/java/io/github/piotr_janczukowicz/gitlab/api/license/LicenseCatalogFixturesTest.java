package io.github.piotr_janczukowicz.gitlab.api.license;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class LicenseCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenInstanceLicenseIsCopied() {
        final GitLabInstanceLicense fixture = LicenseCatalogFixtures.instanceLicense();

        assertThat(GitLabInstanceLicenseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceLicenseWithActiveUsersIsCopied() {
        final GitLabInstanceLicenseWithActiveUsers fixture = LicenseCatalogFixtures.instanceLicenseWithActiveUsers();

        assertThat(GitLabInstanceLicenseWithActiveUsersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLicenseCreatePayloadIsCopied() {
        final GitLabLicenseCreatePayload fixture = LicenseCatalogFixtures.licenseCreatePayload();

        assertThat(GitLabLicenseCreatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
