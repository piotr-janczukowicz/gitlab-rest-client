package io.github.piotr_janczukowicz.gitlab.api.vscode;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class VsCodeCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenApiVsCodeSettingsEntitiesVsCodeManifestIsCopied() {
        final GitLabApiVsCodeSettingsEntitiesVsCodeManifest fixture =
                VsCodeCatalogFixtures.apiVsCodeSettingsEntitiesVsCodeManifest();

        assertThat(GitLabApiVsCodeSettingsEntitiesVsCodeManifestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApiVsCodeSettingsEntitiesVsCodeSettingIsCopied() {
        final GitLabApiVsCodeSettingsEntitiesVsCodeSetting fixture =
                VsCodeCatalogFixtures.apiVsCodeSettingsEntitiesVsCodeSetting();

        assertThat(GitLabApiVsCodeSettingsEntitiesVsCodeSettingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApiVsCodeSettingsEntitiesVsCodeSettingReferenceIsCopied() {
        final GitLabApiVsCodeSettingsEntitiesVsCodeSettingReference fixture =
                VsCodeCatalogFixtures.apiVsCodeSettingsEntitiesVsCodeSettingReference();

        assertThat(GitLabApiVsCodeSettingsEntitiesVsCodeSettingReferenceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
