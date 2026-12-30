package io.github.piotr_janczukowicz.gitlab.api.projectstarring;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectStarringCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectStarringListFilterIsCopied() {
        final GitLabProjectStarringListFilter fixture = ProjectStarringCatalogFixtures.projectStarringListFilter();

        assertThat(GitLabProjectStarringListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserStarsProjectIsCopied() {
        final GitLabUserStarsProject fixture = ProjectStarringCatalogFixtures.userStarsProject();

        assertThat(GitLabUserStarsProjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
