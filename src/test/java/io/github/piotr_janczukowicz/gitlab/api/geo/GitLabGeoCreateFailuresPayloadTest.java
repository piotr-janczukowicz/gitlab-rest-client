package io.github.piotr_janczukowicz.gitlab.api.geo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGeoCreateFailuresPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenFailuresIsNull() {
        final GitLabGeoCreateFailuresPayloadBuilder builder = GitLabGeoCreateFailuresPayloadBuilder.builder(
                        GeoCatalogFixtures.geoCreateFailuresPayload())
                .failures(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("failures");
    }

    @Test
    void constructor_shouldCopyFailures_whenSourceChanges() {
        final List<GitLabGeoCreateFailure> source = new ArrayList<>(List.of(GeoCatalogFixtures.geoCreateFailure()));
        final GitLabGeoCreateFailuresPayload value = GitLabGeoCreateFailuresPayloadBuilder.builder(
                        GeoCatalogFixtures.geoCreateFailuresPayload())
                .failures(source)
                .build();

        source.clear();

        assertThat(value.failures()).isEqualTo(List.of(GeoCatalogFixtures.geoCreateFailure()));
    }
}
