package io.github.piotr_janczukowicz.gitlab.api.issueboards;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class IssueBoardsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectIssueBoardsCreateListPayloadIsCopied() {
        final GitLabProjectIssueBoardsCreateListPayload fixture =
                IssueBoardsCatalogFixtures.projectIssueBoardsCreateListPayload();

        assertThat(GitLabProjectIssueBoardsCreateListPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIssueBoardsCreatePayloadIsCopied() {
        final GitLabProjectIssueBoardsCreatePayload fixture =
                IssueBoardsCatalogFixtures.projectIssueBoardsCreatePayload();

        assertThat(GitLabProjectIssueBoardsCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIssueBoardsUpdateListPayloadIsCopied() {
        final GitLabProjectIssueBoardsUpdateListPayload fixture =
                IssueBoardsCatalogFixtures.projectIssueBoardsUpdateListPayload();

        assertThat(GitLabProjectIssueBoardsUpdateListPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIssueBoardsUpdatePayloadIsCopied() {
        final GitLabProjectIssueBoardsUpdatePayload fixture =
                IssueBoardsCatalogFixtures.projectIssueBoardsUpdatePayload();

        assertThat(GitLabProjectIssueBoardsUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
