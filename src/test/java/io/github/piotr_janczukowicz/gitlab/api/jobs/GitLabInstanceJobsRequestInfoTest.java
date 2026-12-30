package io.github.piotr_janczukowicz.gitlab.api.jobs;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceJobsRequestInfoTest {

    @Test
    void constructor_shouldRefuse_whenVersionIsTooLong() {
        final GitLabInstanceJobsRequestInfoBuilder builder = GitLabInstanceJobsRequestInfoBuilder.builder(
                        JobsCatalogFixtures.instanceJobsRequestInfo())
                .version("x".repeat(2049));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenVersionHasTheMaximumLength() {
        final GitLabInstanceJobsRequestInfoBuilder builder = GitLabInstanceJobsRequestInfoBuilder.builder(
                        JobsCatalogFixtures.instanceJobsRequestInfo())
                .version("x".repeat(2048));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenRevisionIsTooLong() {
        final GitLabInstanceJobsRequestInfoBuilder builder = GitLabInstanceJobsRequestInfoBuilder.builder(
                        JobsCatalogFixtures.instanceJobsRequestInfo())
                .revision("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRevisionHasTheMaximumLength() {
        final GitLabInstanceJobsRequestInfoBuilder builder = GitLabInstanceJobsRequestInfoBuilder.builder(
                        JobsCatalogFixtures.instanceJobsRequestInfo())
                .revision("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPlatformIsTooLong() {
        final GitLabInstanceJobsRequestInfoBuilder builder = GitLabInstanceJobsRequestInfoBuilder.builder(
                        JobsCatalogFixtures.instanceJobsRequestInfo())
                .platform("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPlatformHasTheMaximumLength() {
        final GitLabInstanceJobsRequestInfoBuilder builder = GitLabInstanceJobsRequestInfoBuilder.builder(
                        JobsCatalogFixtures.instanceJobsRequestInfo())
                .platform("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenArchitectureIsTooLong() {
        final GitLabInstanceJobsRequestInfoBuilder builder = GitLabInstanceJobsRequestInfoBuilder.builder(
                        JobsCatalogFixtures.instanceJobsRequestInfo())
                .architecture("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenArchitectureHasTheMaximumLength() {
        final GitLabInstanceJobsRequestInfoBuilder builder = GitLabInstanceJobsRequestInfoBuilder.builder(
                        JobsCatalogFixtures.instanceJobsRequestInfo())
                .architecture("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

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
