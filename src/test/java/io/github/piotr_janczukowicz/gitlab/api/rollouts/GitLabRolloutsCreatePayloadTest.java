package io.github.piotr_janczukowicz.gitlab.api.rollouts;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabRolloutsCreatePayloadTest {

    @Test
    void constructor_shouldRefuse_whenTypeIsTooLong() {
        final GitLabRolloutsCreatePayloadBuilder builder = GitLabRolloutsCreatePayloadBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreatePayload())
                .type("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTypeHasTheMaximumLength() {
        final GitLabRolloutsCreatePayloadBuilder builder = GitLabRolloutsCreatePayloadBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreatePayload())
                .type("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValueNull_whenValueIsNull() {
        final GitLabRolloutsCreatePayload value = GitLabRolloutsCreatePayloadBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreatePayload())
                .data(RolloutsCatalogFixtures.rolloutsCreateData())
                .value(null)
                .build();

        assertThat(value.value()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenValueHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabRolloutsCreatePayload value = GitLabRolloutsCreatePayloadBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreatePayload())
                .data(null)
                .value(values)
                .build();

        assertThat(value.value()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyValue_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabRolloutsCreatePayload value = GitLabRolloutsCreatePayloadBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreatePayload())
                .data(null)
                .value(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.value()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldCopyChannelTokens_whenSourceChanges() {
        final List<GitLabRolloutsCreateChannelToken> source =
                new ArrayList<>(List.of(RolloutsCatalogFixtures.rolloutsCreateChannelToken()));
        final GitLabRolloutsCreatePayload value = GitLabRolloutsCreatePayloadBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreatePayload())
                .channelTokens(source)
                .build();

        source.clear();

        assertThat(value.channelTokens()).isEqualTo(List.of(RolloutsCatalogFixtures.rolloutsCreateChannelToken()));
    }

    private static GitLabRolloutsCreatePayloadBuilder valid() {
        return GitLabRolloutsCreatePayloadBuilder.builder(RolloutsCatalogFixtures.rolloutsCreatePayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given",
                        valid().data(null).value(null),
                        "exactly one of data or value is required"),
                Arguments.of(
                        "data and value are given",
                        valid().data(RolloutsCatalogFixtures.rolloutsCreateData())
                                .value(Map.of("key", "value")),
                        "exactly one of data or value is required"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitLabRolloutsCreatePayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only data is given",
                        valid().data(RolloutsCatalogFixtures.rolloutsCreateData())
                                .value(null)),
                Arguments.of("only value is given", valid().data(null).value(Map.of("key", "value"))));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabRolloutsCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
