package io.github.piotr_janczukowicz.gitlab.api.grouplevelvariables;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GroupLevelVariablesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupLevelVariablesCreatePayloadIsCopied() {
        final GitLabGroupLevelVariablesCreatePayload fixture =
                GroupLevelVariablesCatalogFixtures.groupLevelVariablesCreatePayload();

        assertThat(GitLabGroupLevelVariablesCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupLevelVariablesUpdatePayloadIsCopied() {
        final GitLabGroupLevelVariablesUpdatePayload fixture =
                GroupLevelVariablesCatalogFixtures.groupLevelVariablesUpdatePayload();

        assertThat(GitLabGroupLevelVariablesUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
