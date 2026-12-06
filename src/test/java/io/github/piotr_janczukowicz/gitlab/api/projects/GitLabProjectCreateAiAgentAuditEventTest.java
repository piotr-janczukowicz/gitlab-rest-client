package io.github.piotr_janczukowicz.gitlab.api.projects;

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
class GitLabProjectCreateAiAgentAuditEventTest {

    private static GitLabProjectCreateAiAgentAuditEventBuilder valid() {
        return GitLabProjectCreateAiAgentAuditEventBuilder.builder(
                ProjectsCatalogFixtures.projectCreateAiAgentAuditEvent());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("eventName", valid().eventName(null)),
                Arguments.of("cloudEventId", valid().cloudEventId(null)),
                Arguments.of("occurredAt", valid().occurredAt(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabProjectCreateAiAgentAuditEventBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenEventNameIsTooShort() {
        final GitLabProjectCreateAiAgentAuditEventBuilder builder = GitLabProjectCreateAiAgentAuditEventBuilder.builder(
                        ProjectsCatalogFixtures.projectCreateAiAgentAuditEvent())
                .eventName("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenEventNameHasTheMinimumLength() {
        final GitLabProjectCreateAiAgentAuditEventBuilder builder = GitLabProjectCreateAiAgentAuditEventBuilder.builder(
                        ProjectsCatalogFixtures.projectCreateAiAgentAuditEvent())
                .eventName("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenCloudEventIdIsTooShort() {
        final GitLabProjectCreateAiAgentAuditEventBuilder builder = GitLabProjectCreateAiAgentAuditEventBuilder.builder(
                        ProjectsCatalogFixtures.projectCreateAiAgentAuditEvent())
                .cloudEventId("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenCloudEventIdDoesNotMatchThePattern() {
        final GitLabProjectCreateAiAgentAuditEventBuilder builder = GitLabProjectCreateAiAgentAuditEventBuilder.builder(
                        ProjectsCatalogFixtures.projectCreateAiAgentAuditEvent())
                .cloudEventId("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("cloudEventId");
    }

    @Test
    void constructor_shouldLeaveDetailsNull_whenDetailsIsNull() {
        final GitLabProjectCreateAiAgentAuditEvent value = GitLabProjectCreateAiAgentAuditEventBuilder.builder(
                        ProjectsCatalogFixtures.projectCreateAiAgentAuditEvent())
                .details(null)
                .build();

        assertThat(value.details()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenDetailsHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabProjectCreateAiAgentAuditEvent value = GitLabProjectCreateAiAgentAuditEventBuilder.builder(
                        ProjectsCatalogFixtures.projectCreateAiAgentAuditEvent())
                .details(values)
                .build();

        assertThat(value.details()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyDetails_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabProjectCreateAiAgentAuditEvent value = GitLabProjectCreateAiAgentAuditEventBuilder.builder(
                        ProjectsCatalogFixtures.projectCreateAiAgentAuditEvent())
                .details(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.details()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}
