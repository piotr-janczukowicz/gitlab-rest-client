package io.github.piotr_janczukowicz.gitlab.api.jiraforgeuserdelegation;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class JiraForgeUserDelegationCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenJiraForgeUserDelegationUserDelegationPayloadIsCopied() {
        final GitLabJiraForgeUserDelegationUserDelegationPayload fixture =
                JiraForgeUserDelegationCatalogFixtures.jiraForgeUserDelegationUserDelegationPayload();

        assertThat(GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
