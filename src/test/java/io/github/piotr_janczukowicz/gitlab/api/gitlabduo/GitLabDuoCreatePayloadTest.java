package io.github.piotr_janczukowicz.gitlab.api.gitlabduo;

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
class GitLabDuoCreatePayloadTest {

    private static GitLabDuoCreatePayloadBuilder valid() {
        return GitLabDuoCreatePayloadBuilder.builder(DuoCatalogFixtures.duoCreatePayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("diffs", valid().diffs(null)),
                Arguments.of("mrTitle", valid().mrTitle(null)),
                Arguments.of("mrDescription", valid().mrDescription(null)),
                Arguments.of("filesContent", valid().filesContent(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabDuoCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldKeepANullValue_whenFilesContentHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabDuoCreatePayload value = GitLabDuoCreatePayloadBuilder.builder(
                        DuoCatalogFixtures.duoCreatePayload())
                .filesContent(values)
                .build();

        assertThat(value.filesContent()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyFilesContent_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabDuoCreatePayload value = GitLabDuoCreatePayloadBuilder.builder(
                        DuoCatalogFixtures.duoCreatePayload())
                .filesContent(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.filesContent()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}
