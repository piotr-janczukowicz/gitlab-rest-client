package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabActiveContextUpdateCollectionPayloadTest {

    private static GitLabActiveContextUpdateCollectionPayloadBuilder valid() {
        return GitLabActiveContextUpdateCollectionPayloadBuilder.builder(
                ActiveContextCatalogFixtures.activeContextUpdateCollectionPayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given",
                        valid().queueShardCount(null).retryQueueShardCount(null).queueShardLimit(null),
                        "at least one of queueShardCount, retryQueueShardCount or queueShardLimit is required"),
                Arguments.of(
                        "queue shard count with retry queue shard count",
                        valid().queueShardCount(1).retryQueueShardCount(1),
                        "queueShardCount and retryQueueShardCount must not both be given"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitLabActiveContextUpdateCollectionPayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only queue shard count is given",
                        valid().queueShardCount(1).retryQueueShardCount(null).queueShardLimit(null)),
                Arguments.of(
                        "only retry queue shard count is given",
                        valid().queueShardCount(null).retryQueueShardCount(1).queueShardLimit(null)),
                Arguments.of(
                        "only queue shard limit is given",
                        valid().queueShardCount(null).retryQueueShardCount(null).queueShardLimit(1)),
                Arguments.of(
                        "queue shard count without retry queue shard count",
                        valid().queueShardCount(1).retryQueueShardCount(null)),
                Arguments.of(
                        "retry queue shard count without queue shard count",
                        valid().queueShardCount(null).retryQueueShardCount(1)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabActiveContextUpdateCollectionPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
