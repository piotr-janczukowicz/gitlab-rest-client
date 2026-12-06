package io.github.piotr_janczukowicz.gitlab.api.jobs;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceJobsRequestInfoTest {

    @Test
    void constructor_shouldLeaveFeaturesNull_whenFeaturesIsNull() {
        final GitLabInstanceJobsRequestInfo value = GitLabInstanceJobsRequestInfoBuilder.builder(
                        JobsCatalogFixtures.instanceJobsRequestInfo())
                .features(null)
                .build();

        assertThat(value.features()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenFeaturesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabInstanceJobsRequestInfo value = GitLabInstanceJobsRequestInfoBuilder.builder(
                        JobsCatalogFixtures.instanceJobsRequestInfo())
                .features(values)
                .build();

        assertThat(value.features()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyFeatures_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabInstanceJobsRequestInfo value = GitLabInstanceJobsRequestInfoBuilder.builder(
                        JobsCatalogFixtures.instanceJobsRequestInfo())
                .features(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.features()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldLeaveLabelsNull_whenLabelsIsNull() {
        final GitLabInstanceJobsRequestInfo value = GitLabInstanceJobsRequestInfoBuilder.builder(
                        JobsCatalogFixtures.instanceJobsRequestInfo())
                .labels(null)
                .build();

        assertThat(value.labels()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenLabelsHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabInstanceJobsRequestInfo value = GitLabInstanceJobsRequestInfoBuilder.builder(
                        JobsCatalogFixtures.instanceJobsRequestInfo())
                .labels(values)
                .build();

        assertThat(value.labels()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyLabels_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabInstanceJobsRequestInfo value = GitLabInstanceJobsRequestInfoBuilder.builder(
                        JobsCatalogFixtures.instanceJobsRequestInfo())
                .labels(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.labels()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}
