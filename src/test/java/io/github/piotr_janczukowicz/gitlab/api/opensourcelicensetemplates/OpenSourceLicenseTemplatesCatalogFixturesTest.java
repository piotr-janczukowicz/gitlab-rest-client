package io.github.piotr_janczukowicz.gitlab.api.opensourcelicensetemplates;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class OpenSourceLicenseTemplatesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenLicenseIsCopied() {
        final GitLabLicense fixture = OpenSourceLicenseTemplatesCatalogFixtures.license();

        assertThat(GitLabLicenseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOpenSourceLicenseTemplatesGetFilterIsCopied() {
        final GitLabOpenSourceLicenseTemplatesGetFilter fixture =
                OpenSourceLicenseTemplatesCatalogFixtures.openSourceLicenseTemplatesGetFilter();

        assertThat(GitLabOpenSourceLicenseTemplatesGetFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOpenSourceLicenseTemplatesListFilterIsCopied() {
        final GitLabOpenSourceLicenseTemplatesListFilter fixture =
                OpenSourceLicenseTemplatesCatalogFixtures.openSourceLicenseTemplatesListFilter();

        assertThat(GitLabOpenSourceLicenseTemplatesListFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
