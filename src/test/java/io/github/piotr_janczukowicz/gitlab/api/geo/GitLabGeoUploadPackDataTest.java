package io.github.piotr_janczukowicz.gitlab.api.geo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGeoUploadPackDataTest {

    @Test
    void constructor_shouldRefuseNull_whenGlIdIsNull() {
        final GitLabGeoUploadPackDataBuilder builder = GitLabGeoUploadPackDataBuilder.builder(
                        GeoCatalogFixtures.geoUploadPackData())
                .glId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("glId");
    }

    @Test
    void constructor_shouldRefuseNull_whenPrimaryRepoIsNull() {
        final GitLabGeoUploadPackDataBuilder builder = GitLabGeoUploadPackDataBuilder.builder(
                        GeoCatalogFixtures.geoUploadPackData())
                .primaryRepo(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("primaryRepo");
    }
}
