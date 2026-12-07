package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupIntegrationsGitlabSlackApplicationPayloadTest {

    @Test
    void constructor_shouldLeaveFilterNull_whenFilterIsNull() {
        final GitLabGroupIntegrationsGitlabSlackApplicationPayload value =
                GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder.builder(
                                GroupIntegrationsCatalogFixtures.groupIntegrationsGitlabSlackApplicationPayload())
                        .filter(null)
                        .build();

        assertThat(value.filter()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenFilterHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabGroupIntegrationsGitlabSlackApplicationPayload value =
                GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder.builder(
                                GroupIntegrationsCatalogFixtures.groupIntegrationsGitlabSlackApplicationPayload())
                        .filter(values)
                        .build();

        assertThat(value.filter()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyFilter_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabGroupIntegrationsGitlabSlackApplicationPayload value =
                GitLabGroupIntegrationsGitlabSlackApplicationPayloadBuilder.builder(
                                GroupIntegrationsCatalogFixtures.groupIntegrationsGitlabSlackApplicationPayload())
                        .filter(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.filter()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}
