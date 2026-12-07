package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectRepositoryFilesUpdatePayloadTest {

    private static GitLabProjectRepositoryFilesUpdatePayloadBuilder valid() {
        return GitLabProjectRepositoryFilesUpdatePayloadBuilder.builder(
                RepositoryFilesCatalogFixtures.projectRepositoryFilesUpdatePayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("branch", valid().branch(null)),
                Arguments.of("commitMessage", valid().commitMessage(null)),
                Arguments.of("content", valid().content(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabProjectRepositoryFilesUpdatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
