package io.github.piotr_janczukowicz.gitlab.api.commits;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectCommitsCreateCommentPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNoteIsNull() {
        final GitLabProjectCommitsCreateCommentPayloadBuilder builder =
                GitLabProjectCommitsCreateCommentPayloadBuilder.builder(
                                CommitsCatalogFixtures.projectCommitsCreateCommentPayload())
                        .note(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("note");
    }

    @Test
    void constructor_shouldRefuse_whenLineIsMissingAndPathIsGiven() {
        final GitLabProjectCommitsCreateCommentPayloadBuilder builder =
                GitLabProjectCommitsCreateCommentPayloadBuilder.builder(
                                CommitsCatalogFixtures.projectCommitsCreateCommentPayload())
                        .path("item")
                        .line(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("line is required when path is given");
    }

    private static GitLabProjectCommitsCreateCommentPayloadBuilder valid() {
        return GitLabProjectCommitsCreateCommentPayloadBuilder.builder(
                CommitsCatalogFixtures.projectCommitsCreateCommentPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of("path is null and line is null", valid().path(null).line(null)),
                Arguments.of("path and line is given", valid().path("item").line(1)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabProjectCommitsCreateCommentPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
