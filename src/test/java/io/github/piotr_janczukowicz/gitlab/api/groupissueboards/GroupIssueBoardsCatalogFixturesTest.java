package io.github.piotr_janczukowicz.gitlab.api.groupissueboards;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GroupIssueBoardsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupIssueBoardsCreateListPayloadIsCopied() {
        final GitLabGroupIssueBoardsCreateListPayload fixture =
                GroupIssueBoardsCatalogFixtures.groupIssueBoardsCreateListPayload();

        assertThat(GitLabGroupIssueBoardsCreateListPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIssueBoardsCreatePayloadIsCopied() {
        final GitLabGroupIssueBoardsCreatePayload fixture =
                GroupIssueBoardsCatalogFixtures.groupIssueBoardsCreatePayload();

        assertThat(GitLabGroupIssueBoardsCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIssueBoardsUpdateListPayloadIsCopied() {
        final GitLabGroupIssueBoardsUpdateListPayload fixture =
                GroupIssueBoardsCatalogFixtures.groupIssueBoardsUpdateListPayload();

        assertThat(GitLabGroupIssueBoardsUpdateListPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIssueBoardsUpdatePayloadIsCopied() {
        final GitLabGroupIssueBoardsUpdatePayload fixture =
                GroupIssueBoardsCatalogFixtures.groupIssueBoardsUpdatePayload();

        assertThat(GitLabGroupIssueBoardsUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
