package io.github.piotr_janczukowicz.gitlab.api.releaselinks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectReleaseLinksUpdatePayloadTest {

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitLabProjectReleaseLinksUpdatePayloadBuilder builder =
                GitLabProjectReleaseLinksUpdatePayloadBuilder.builder(
                                ReleaseLinksCatalogFixtures.projectReleaseLinksUpdatePayload())
                        .name(null)
                        .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of name or url is required");
    }

    private static GitLabProjectReleaseLinksUpdatePayloadBuilder valid() {
        return GitLabProjectReleaseLinksUpdatePayloadBuilder.builder(
                ReleaseLinksCatalogFixtures.projectReleaseLinksUpdatePayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of("only name is given", valid().name("item").url(null)),
                Arguments.of("only url is given", valid().name(null).url("item")));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabProjectReleaseLinksUpdatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
