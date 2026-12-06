package io.github.piotr_janczukowicz.gitlab.api.discussions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectDiscussionsCreateRequestsDiscussionsPositionTest {

    private static GitLabProjectDiscussionsCreateRequestsDiscussionsPositionBuilder valid() {
        return GitLabProjectDiscussionsCreateRequestsDiscussionsPositionBuilder.builder(
                DiscussionsCatalogFixtures.projectDiscussionsCreateRequestsDiscussionsPosition());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("baseSha", valid().baseSha(null)),
                Arguments.of("startSha", valid().startSha(null)),
                Arguments.of("headSha", valid().headSha(null)),
                Arguments.of("positionType", valid().positionType(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabProjectDiscussionsCreateRequestsDiscussionsPositionBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
