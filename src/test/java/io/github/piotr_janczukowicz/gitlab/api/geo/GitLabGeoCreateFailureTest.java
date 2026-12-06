package io.github.piotr_janczukowicz.gitlab.api.geo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGeoCreateFailureTest {

    @Test
    void constructor_shouldRefuseNull_whenErrorTypeIsNull() {
        final GitLabGeoCreateFailureBuilder builder = GitLabGeoCreateFailureBuilder.builder(
                        GeoCatalogFixtures.geoCreateFailure())
                .errorType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("errorType");
    }

    @Test
    void constructor_shouldRefuseNull_whenReplicableNameIsNull() {
        final GitLabGeoCreateFailureBuilder builder = GitLabGeoCreateFailureBuilder.builder(
                        GeoCatalogFixtures.geoCreateFailure())
                .replicableName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("replicableName");
    }

    @Test
    void constructor_shouldLeaveContextNull_whenContextIsNull() {
        final GitLabGeoCreateFailure value = GitLabGeoCreateFailureBuilder.builder(
                        GeoCatalogFixtures.geoCreateFailure())
                .context(null)
                .build();

        assertThat(value.context()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenContextHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabGeoCreateFailure value = GitLabGeoCreateFailureBuilder.builder(
                        GeoCatalogFixtures.geoCreateFailure())
                .context(values)
                .build();

        assertThat(value.context()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyContext_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabGeoCreateFailure value = GitLabGeoCreateFailureBuilder.builder(
                        GeoCatalogFixtures.geoCreateFailure())
                .context(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.context()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}
