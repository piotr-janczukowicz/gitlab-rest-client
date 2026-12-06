package io.github.piotr_janczukowicz.gitlab.api.groupreleases;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GroupReleasesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupReleasesListFilterIsCopied() {
        final GitLabGroupReleasesListFilter fixture = GroupReleasesCatalogFixtures.groupReleasesListFilter();

        assertThat(GitLabGroupReleasesListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
