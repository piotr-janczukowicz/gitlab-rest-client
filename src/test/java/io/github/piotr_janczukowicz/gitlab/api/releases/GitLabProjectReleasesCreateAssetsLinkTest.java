package io.github.piotr_janczukowicz.gitlab.api.releases;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectReleasesCreateAssetsLinkTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectReleasesCreateAssetsLinkBuilder builder =
                GitLabProjectReleasesCreateAssetsLinkBuilder.builder(
                                ReleasesCatalogFixtures.projectReleasesCreateAssetsLink())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitLabProjectReleasesCreateAssetsLinkBuilder builder =
                GitLabProjectReleasesCreateAssetsLinkBuilder.builder(
                                ReleasesCatalogFixtures.projectReleasesCreateAssetsLink())
                        .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }
}
