package io.github.piotr_janczukowicz.gitlab.api.groupepicboards;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GroupEpicBoardsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenEpicBoardIsCopied() {
        final GitLabEpicBoard fixture = GroupEpicBoardsCatalogFixtures.epicBoard();

        assertThat(GitLabEpicBoardBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicBoardsListIsCopied() {
        final GitLabEpicBoardsList fixture = GroupEpicBoardsCatalogFixtures.epicBoardsList();

        assertThat(GitLabEpicBoardsListBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEpicBoardsListDetailsIsCopied() {
        final GitLabEpicBoardsListDetails fixture = GroupEpicBoardsCatalogFixtures.epicBoardsListDetails();

        assertThat(GitLabEpicBoardsListDetailsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
