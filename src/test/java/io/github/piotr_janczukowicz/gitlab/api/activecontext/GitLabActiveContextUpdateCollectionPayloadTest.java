package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabActiveContextUpdateCollectionPayloadTest {

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitLabActiveContextUpdateCollectionPayloadBuilder builder =
                GitLabActiveContextUpdateCollectionPayloadBuilder.builder(
                                ActiveContextCatalogFixtures.activeContextUpdateCollectionPayload())
                        .queueShardCount(null)
                        .queueShardLimit(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of queueShardCount or queueShardLimit is required");
    }

    private static GitLabActiveContextUpdateCollectionPayloadBuilder valid() {
        return GitLabActiveContextUpdateCollectionPayloadBuilder.builder(
                ActiveContextCatalogFixtures.activeContextUpdateCollectionPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only queue shard count is given",
                        valid().queueShardCount(1).queueShardLimit(null)),
                Arguments.of(
                        "only queue shard limit is given",
                        valid().queueShardCount(null).queueShardLimit(1)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabActiveContextUpdateCollectionPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
