package io.github.piotr_janczukowicz.gitlab.api.codesnippets;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabCodeSnippetsCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitLabCodeSnippetsCreatePayloadBuilder builder = GitLabCodeSnippetsCreatePayloadBuilder.builder(
                        CodeSnippetsCatalogFixtures.codeSnippetsCreatePayload())
                .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }

    @Test
    void constructor_shouldRefuse_whenTitleIsTooShort() {
        final GitLabCodeSnippetsCreatePayloadBuilder builder = GitLabCodeSnippetsCreatePayloadBuilder.builder(
                        CodeSnippetsCatalogFixtures.codeSnippetsCreatePayload())
                .title("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTitleHasTheMinimumLength() {
        final GitLabCodeSnippetsCreatePayloadBuilder builder = GitLabCodeSnippetsCreatePayloadBuilder.builder(
                        CodeSnippetsCatalogFixtures.codeSnippetsCreatePayload())
                .title("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyFiles_whenSourceChanges() {
        final List<GitLabCodeSnippetsCreateFile> source =
                new ArrayList<>(List.of(CodeSnippetsCatalogFixtures.codeSnippetsCreateFile()));
        final GitLabCodeSnippetsCreatePayload value = GitLabCodeSnippetsCreatePayloadBuilder.builder(
                        CodeSnippetsCatalogFixtures.codeSnippetsCreatePayload())
                .content(null)
                .files(source)
                .build();

        source.clear();

        assertThat(value.files()).isEqualTo(List.of(CodeSnippetsCatalogFixtures.codeSnippetsCreateFile()));
    }

    @Test
    void constructor_shouldRefuse_whenContentIsTooShort() {
        final GitLabCodeSnippetsCreatePayloadBuilder builder = GitLabCodeSnippetsCreatePayloadBuilder.builder(
                        CodeSnippetsCatalogFixtures.codeSnippetsCreatePayload())
                .files(null)
                .fileName("item")
                .content("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenContentHasTheMinimumLength() {
        final GitLabCodeSnippetsCreatePayloadBuilder builder = GitLabCodeSnippetsCreatePayloadBuilder.builder(
                        CodeSnippetsCatalogFixtures.codeSnippetsCreatePayload())
                .files(null)
                .fileName("item")
                .content("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    private static GitLabCodeSnippetsCreatePayloadBuilder valid() {
        return GitLabCodeSnippetsCreatePayloadBuilder.builder(CodeSnippetsCatalogFixtures.codeSnippetsCreatePayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given",
                        valid().files(null).content(null),
                        "exactly one of files or content is required"),
                Arguments.of(
                        "files and content are given",
                        valid().files(List.of(CodeSnippetsCatalogFixtures.codeSnippetsCreateFile()))
                                .content("item"),
                        "exactly one of files or content is required"),
                Arguments.of(
                        "file name is missing and content is given",
                        valid().files(null).content("item").fileName(null),
                        "fileName is required when content is given"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitLabCodeSnippetsCreatePayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only files is given",
                        valid().files(List.of(CodeSnippetsCatalogFixtures.codeSnippetsCreateFile()))
                                .content(null)),
                Arguments.of("only content is given", valid().files(null).content("item")),
                Arguments.of(
                        "content is null and file name is null",
                        valid().files(List.of(CodeSnippetsCatalogFixtures.codeSnippetsCreateFile()))
                                .content(null)
                                .fileName(null)),
                Arguments.of(
                        "content and file name is given",
                        valid().files(null).content("item").fileName("item")));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabCodeSnippetsCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
