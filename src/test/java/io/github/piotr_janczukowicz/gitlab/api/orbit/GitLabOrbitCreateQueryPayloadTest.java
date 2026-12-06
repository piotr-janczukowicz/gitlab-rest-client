package io.github.piotr_janczukowicz.gitlab.api.orbit;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitCreateQueryPayloadTest {

    @Test
    void constructor_shouldLeaveParametersNull_whenParametersIsNull() {
        final GitLabOrbitCreateQueryPayload value = GitLabOrbitCreateQueryPayloadBuilder.builder(
                        OrbitCatalogFixtures.orbitCreateQueryPayload())
                .parameters(null)
                .build();

        assertThat(value.parameters()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenParametersHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabOrbitCreateQueryPayload value = GitLabOrbitCreateQueryPayloadBuilder.builder(
                        OrbitCatalogFixtures.orbitCreateQueryPayload())
                .parameters(values)
                .build();

        assertThat(value.parameters()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyParameters_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabOrbitCreateQueryPayload value = GitLabOrbitCreateQueryPayloadBuilder.builder(
                        OrbitCatalogFixtures.orbitCreateQueryPayload())
                .parameters(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.parameters()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}
