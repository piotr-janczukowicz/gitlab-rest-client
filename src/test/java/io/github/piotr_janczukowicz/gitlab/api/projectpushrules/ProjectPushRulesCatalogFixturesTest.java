package io.github.piotr_janczukowicz.gitlab.api.projectpushrules;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectPushRulesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectPushRuleIsCopied() {
        final GitLabProjectPushRule fixture = ProjectPushRulesCatalogFixtures.projectPushRule();

        assertThat(GitLabProjectPushRuleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPushRulesCreatePayloadIsCopied() {
        final GitLabProjectPushRulesCreatePayload fixture =
                ProjectPushRulesCatalogFixtures.projectPushRulesCreatePayload();

        assertThat(GitLabProjectPushRulesCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPushRulesUpdatePayloadIsCopied() {
        final GitLabProjectPushRulesUpdatePayload fixture =
                ProjectPushRulesCatalogFixtures.projectPushRulesUpdatePayload();

        assertThat(GitLabProjectPushRulesUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
