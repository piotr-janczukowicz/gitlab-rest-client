package io.github.piotr_janczukowicz.gitlab.api.releases;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectReleasesCreateAssetsTest {

    @Test
    void constructor_shouldCopyLinks_whenSourceChanges() {
        final List<GitLabProjectReleasesCreateAssetsLink> source =
                new ArrayList<>(List.of(ReleasesCatalogFixtures.projectReleasesCreateAssetsLink()));
        final GitLabProjectReleasesCreateAssets value = GitLabProjectReleasesCreateAssetsBuilder.builder(
                        ReleasesCatalogFixtures.projectReleasesCreateAssets())
                .links(source)
                .build();

        source.clear();

        assertThat(value.links()).isEqualTo(List.of(ReleasesCatalogFixtures.projectReleasesCreateAssetsLink()));
    }
}
