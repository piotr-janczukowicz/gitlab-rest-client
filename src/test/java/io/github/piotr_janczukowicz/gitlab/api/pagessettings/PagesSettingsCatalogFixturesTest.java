package io.github.piotr_janczukowicz.gitlab.api.pagessettings;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PagesSettingsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenPagesDeploymentsIsCopied() {
        final GitLabPagesDeployments fixture = PagesSettingsCatalogFixtures.pagesDeployments();

        assertThat(GitLabPagesDeploymentsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPagesProjectSettingsIsCopied() {
        final GitLabPagesProjectSettings fixture = PagesSettingsCatalogFixtures.pagesProjectSettings();

        assertThat(GitLabPagesProjectSettingsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPagesSettingsUpdatePayloadIsCopied() {
        final GitLabProjectPagesSettingsUpdatePayload fixture =
                PagesSettingsCatalogFixtures.projectPagesSettingsUpdatePayload();

        assertThat(GitLabProjectPagesSettingsUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
