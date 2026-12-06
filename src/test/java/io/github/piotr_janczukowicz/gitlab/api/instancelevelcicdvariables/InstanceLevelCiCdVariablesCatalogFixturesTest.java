package io.github.piotr_janczukowicz.gitlab.api.instancelevelcicdvariables;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class InstanceLevelCiCdVariablesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenInstanceLevelCiCdVariablesCreatePayloadIsCopied() {
        final GitLabInstanceLevelCiCdVariablesCreatePayload fixture =
                InstanceLevelCiCdVariablesCatalogFixtures.instanceLevelCiCdVariablesCreatePayload();

        assertThat(GitLabInstanceLevelCiCdVariablesCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceLevelCiCdVariablesUpdatePayloadIsCopied() {
        final GitLabInstanceLevelCiCdVariablesUpdatePayload fixture =
                InstanceLevelCiCdVariablesCatalogFixtures.instanceLevelCiCdVariablesUpdatePayload();

        assertThat(GitLabInstanceLevelCiCdVariablesUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
