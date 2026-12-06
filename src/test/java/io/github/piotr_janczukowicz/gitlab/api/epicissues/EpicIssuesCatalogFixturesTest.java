package io.github.piotr_janczukowicz.gitlab.api.epicissues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class EpicIssuesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenEpicIssueLinkIsCopied() {
        final GitLabEpicIssueLink fixture = EpicIssuesCatalogFixtures.epicIssueLink();

        assertThat(GitLabEpicIssueLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupEpicIssuesUpdatePayloadIsCopied() {
        final GitLabGroupEpicIssuesUpdatePayload fixture = EpicIssuesCatalogFixtures.groupEpicIssuesUpdatePayload();

        assertThat(GitLabGroupEpicIssuesUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
