package io.github.piotr_janczukowicz.gitlab.api.projectsecuritysettings;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectSecuritySettingsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectSecuritySettingsUpdatePayloadIsCopied() {
        final GitLabProjectSecuritySettingsUpdatePayload fixture =
                ProjectSecuritySettingsCatalogFixtures.projectSecuritySettingsUpdatePayload();

        assertThat(GitLabProjectSecuritySettingsUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
