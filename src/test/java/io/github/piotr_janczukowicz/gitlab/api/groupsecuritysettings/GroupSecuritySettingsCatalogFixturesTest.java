package io.github.piotr_janczukowicz.gitlab.api.groupsecuritysettings;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GroupSecuritySettingsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupSecuritySettingsUpdatePayloadIsCopied() {
        final GitLabGroupSecuritySettingsUpdatePayload fixture =
                GroupSecuritySettingsCatalogFixtures.groupSecuritySettingsUpdatePayload();

        assertThat(GitLabGroupSecuritySettingsUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
