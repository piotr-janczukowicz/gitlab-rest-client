package io.github.piotr_janczukowicz.gitlab.api.experiments;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabExperimentsCreateAssignmentPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenVariantIsNull() {
        final GitLabExperimentsCreateAssignmentPayloadBuilder builder =
                GitLabExperimentsCreateAssignmentPayloadBuilder.builder(
                                ExperimentsCatalogFixtures.experimentsCreateAssignmentPayload())
                        .variant(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("variant");
    }

    @Test
    void constructor_shouldRefuse_whenVariantIsTooShort() {
        final GitLabExperimentsCreateAssignmentPayloadBuilder builder =
                GitLabExperimentsCreateAssignmentPayloadBuilder.builder(
                                ExperimentsCatalogFixtures.experimentsCreateAssignmentPayload())
                        .variant("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenVariantHasTheMinimumLength() {
        final GitLabExperimentsCreateAssignmentPayloadBuilder builder =
                GitLabExperimentsCreateAssignmentPayloadBuilder.builder(
                                ExperimentsCatalogFixtures.experimentsCreateAssignmentPayload())
                        .variant("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveContextNull_whenContextIsNull() {
        final GitLabExperimentsCreateAssignmentPayload value = GitLabExperimentsCreateAssignmentPayloadBuilder.builder(
                        ExperimentsCatalogFixtures.experimentsCreateAssignmentPayload())
                .context(null)
                .build();

        assertThat(value.context()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenContextHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabExperimentsCreateAssignmentPayload value = GitLabExperimentsCreateAssignmentPayloadBuilder.builder(
                        ExperimentsCatalogFixtures.experimentsCreateAssignmentPayload())
                .context(values)
                .build();

        assertThat(value.context()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyContext_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabExperimentsCreateAssignmentPayload value = GitLabExperimentsCreateAssignmentPayloadBuilder.builder(
                        ExperimentsCatalogFixtures.experimentsCreateAssignmentPayload())
                .context(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.context()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}
