package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventTest {

    private static GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventBuilder valid() {
        return GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventBuilder.builder(
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowsAuditEvent());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("id", valid().id(null)),
                Arguments.of("type", valid().type(null)),
                Arguments.of("source", valid().source(null)),
                Arguments.of("time", valid().time(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldLeaveDataNull_whenDataIsNull() {
        final GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEvent value =
                GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowsAuditEvent())
                        .data(null)
                        .build();

        assertThat(value.data()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenDataHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEvent value =
                GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowsAuditEvent())
                        .data(values)
                        .build();

        assertThat(value.data()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyData_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEvent value =
                GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowsAuditEvent())
                        .data(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.data()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}
