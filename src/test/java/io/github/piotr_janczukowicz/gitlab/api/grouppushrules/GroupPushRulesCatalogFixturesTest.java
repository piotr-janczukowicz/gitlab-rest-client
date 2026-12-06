package io.github.piotr_janczukowicz.gitlab.api.grouppushrules;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GroupPushRulesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupPushRuleIsCopied() {
        final GitLabGroupPushRule fixture = GroupPushRulesCatalogFixtures.groupPushRule();

        assertThat(GitLabGroupPushRuleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupPushRulesCreatePayloadIsCopied() {
        final GitLabGroupPushRulesCreatePayload fixture = GroupPushRulesCatalogFixtures.groupPushRulesCreatePayload();

        assertThat(GitLabGroupPushRulesCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupPushRulesUpdatePayloadIsCopied() {
        final GitLabGroupPushRulesUpdatePayload fixture = GroupPushRulesCatalogFixtures.groupPushRulesUpdatePayload();

        assertThat(GitLabGroupPushRulesUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
