package io.github.piotr_janczukowicz.gitlab.api.projectforks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectForksCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectForksCreatePayloadIsCopied() {
        final GitLabProjectForksCreatePayload fixture = ProjectForksCatalogFixtures.projectForksCreatePayload();

        assertThat(GitLabProjectForksCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectForksListFilterIsCopied() {
        final GitLabProjectForksListFilter fixture = ProjectForksCatalogFixtures.projectForksListFilter();

        assertThat(GitLabProjectForksListFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
