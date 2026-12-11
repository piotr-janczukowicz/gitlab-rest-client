package io.github.piotr_janczukowicz.gitlab.api.gitlabduochatcompletions;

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
class GitLabDuoChatCompletionsCreateAdditionalContextTest {

    private static GitLabDuoChatCompletionsCreateAdditionalContextBuilder valid() {
        return GitLabDuoChatCompletionsCreateAdditionalContextBuilder.builder(
                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreateAdditionalContext());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("category", valid().category(null)),
                Arguments.of("id", valid().id(null)),
                Arguments.of("content", valid().content(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabDuoChatCompletionsCreateAdditionalContextBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenIdIsTooShort() {
        final GitLabDuoChatCompletionsCreateAdditionalContextBuilder builder =
                GitLabDuoChatCompletionsCreateAdditionalContextBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreateAdditionalContext())
                        .id("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenIdHasTheMinimumLength() {
        final GitLabDuoChatCompletionsCreateAdditionalContextBuilder builder =
                GitLabDuoChatCompletionsCreateAdditionalContextBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreateAdditionalContext())
                        .id("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenIdIsTooLong() {
        final GitLabDuoChatCompletionsCreateAdditionalContextBuilder builder =
                GitLabDuoChatCompletionsCreateAdditionalContextBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreateAdditionalContext())
                        .id("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenIdHasTheMaximumLength() {
        final GitLabDuoChatCompletionsCreateAdditionalContextBuilder builder =
                GitLabDuoChatCompletionsCreateAdditionalContextBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreateAdditionalContext())
                        .id("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenContentIsTooShort() {
        final GitLabDuoChatCompletionsCreateAdditionalContextBuilder builder =
                GitLabDuoChatCompletionsCreateAdditionalContextBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreateAdditionalContext())
                        .content("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenContentHasTheMinimumLength() {
        final GitLabDuoChatCompletionsCreateAdditionalContextBuilder builder =
                GitLabDuoChatCompletionsCreateAdditionalContextBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreateAdditionalContext())
                        .content("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenContentIsTooLong() {
        final GitLabDuoChatCompletionsCreateAdditionalContextBuilder builder =
                GitLabDuoChatCompletionsCreateAdditionalContextBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreateAdditionalContext())
                        .content("x".repeat(600_001));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenContentHasTheMaximumLength() {
        final GitLabDuoChatCompletionsCreateAdditionalContextBuilder builder =
                GitLabDuoChatCompletionsCreateAdditionalContextBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreateAdditionalContext())
                        .content("x".repeat(600_000));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveMetadataNull_whenMetadataIsNull() {
        final GitLabDuoChatCompletionsCreateAdditionalContext value =
                GitLabDuoChatCompletionsCreateAdditionalContextBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreateAdditionalContext())
                        .metadata(null)
                        .build();

        assertThat(value.metadata()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenMetadataHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabDuoChatCompletionsCreateAdditionalContext value =
                GitLabDuoChatCompletionsCreateAdditionalContextBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreateAdditionalContext())
                        .metadata(values)
                        .build();

        assertThat(value.metadata()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyMetadata_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabDuoChatCompletionsCreateAdditionalContext value =
                GitLabDuoChatCompletionsCreateAdditionalContextBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreateAdditionalContext())
                        .metadata(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.metadata()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}
