package io.github.piotr_janczukowicz.gitlab.api.projectsnippets;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectSnippetsUpdatePayloadTest {

    @Test
    void constructor_shouldRefuse_whenContentIsTooShort() {
        final GitLabProjectSnippetsUpdatePayloadBuilder builder = GitLabProjectSnippetsUpdatePayloadBuilder.builder(
                        ProjectSnippetsCatalogFixtures.projectSnippetsUpdatePayload())
                .description(null)
                .fileName(null)
                .title(null)
                .visibility(null)
                .files(null)
                .files(null)
                .content("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenContentHasTheMinimumLength() {
        final GitLabProjectSnippetsUpdatePayloadBuilder builder = GitLabProjectSnippetsUpdatePayloadBuilder.builder(
                        ProjectSnippetsCatalogFixtures.projectSnippetsUpdatePayload())
                .description(null)
                .fileName(null)
                .title(null)
                .visibility(null)
                .files(null)
                .files(null)
                .content("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenTitleIsTooShort() {
        final GitLabProjectSnippetsUpdatePayloadBuilder builder = GitLabProjectSnippetsUpdatePayloadBuilder.builder(
                        ProjectSnippetsCatalogFixtures.projectSnippetsUpdatePayload())
                .content(null)
                .description(null)
                .fileName(null)
                .visibility(null)
                .files(null)
                .title("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTitleHasTheMinimumLength() {
        final GitLabProjectSnippetsUpdatePayloadBuilder builder = GitLabProjectSnippetsUpdatePayloadBuilder.builder(
                        ProjectSnippetsCatalogFixtures.projectSnippetsUpdatePayload())
                .content(null)
                .description(null)
                .fileName(null)
                .visibility(null)
                .files(null)
                .title("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyFiles_whenSourceChanges() {
        final List<GitLabProjectSnippetsUpdateFile> source =
                new ArrayList<>(List.of(ProjectSnippetsCatalogFixtures.projectSnippetsUpdateFile()));
        final GitLabProjectSnippetsUpdatePayload value = GitLabProjectSnippetsUpdatePayloadBuilder.builder(
                        ProjectSnippetsCatalogFixtures.projectSnippetsUpdatePayload())
                .content(null)
                .description(null)
                .fileName(null)
                .title(null)
                .visibility(null)
                .content(null)
                .fileName(null)
                .files(source)
                .build();

        source.clear();

        assertThat(value.files()).isEqualTo(List.of(ProjectSnippetsCatalogFixtures.projectSnippetsUpdateFile()));
    }

    private static GitLabProjectSnippetsUpdatePayloadBuilder valid() {
        return GitLabProjectSnippetsUpdatePayloadBuilder.builder(
                ProjectSnippetsCatalogFixtures.projectSnippetsUpdatePayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given",
                        valid().content(null)
                                .description(null)
                                .fileName(null)
                                .title(null)
                                .visibility(null)
                                .files(null),
                        "at least one of content, description, fileName, title, visibility or files is required"),
                Arguments.of(
                        "content with files",
                        valid().content("item")
                                .files(List.of(ProjectSnippetsCatalogFixtures.projectSnippetsUpdateFile()))
                                .fileName(null),
                        "content and files must not both be given"),
                Arguments.of(
                        "file name with files",
                        valid().fileName("item")
                                .files(List.of(ProjectSnippetsCatalogFixtures.projectSnippetsUpdateFile()))
                                .content(null),
                        "fileName and files must not both be given"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitLabProjectSnippetsUpdatePayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only content is given",
                        valid().content("item")
                                .description(null)
                                .fileName(null)
                                .title(null)
                                .visibility(null)
                                .files(null)),
                Arguments.of(
                        "only description is given",
                        valid().content(null)
                                .description("item")
                                .fileName(null)
                                .title(null)
                                .visibility(null)
                                .files(null)),
                Arguments.of(
                        "only file name is given",
                        valid().content(null)
                                .description(null)
                                .fileName("item")
                                .title(null)
                                .visibility(null)
                                .files(null)),
                Arguments.of(
                        "only title is given",
                        valid().content(null)
                                .description(null)
                                .fileName(null)
                                .title("item")
                                .visibility(null)
                                .files(null)),
                Arguments.of(
                        "only visibility is given",
                        valid().content(null)
                                .description(null)
                                .fileName(null)
                                .title(null)
                                .visibility(GitLabVisibility.PRIVATE)
                                .files(null)),
                Arguments.of(
                        "only files is given",
                        valid().content(null)
                                .description(null)
                                .fileName(null)
                                .title(null)
                                .visibility(null)
                                .files(List.of(ProjectSnippetsCatalogFixtures.projectSnippetsUpdateFile()))),
                Arguments.of("content without files", valid().content("item").files(null)),
                Arguments.of(
                        "files without content",
                        valid().content(null)
                                .files(List.of(ProjectSnippetsCatalogFixtures.projectSnippetsUpdateFile()))
                                .fileName(null)),
                Arguments.of("file name without files", valid().fileName("item").files(null)),
                Arguments.of(
                        "files without file name",
                        valid().fileName(null)
                                .files(List.of(ProjectSnippetsCatalogFixtures.projectSnippetsUpdateFile()))
                                .content(null)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabProjectSnippetsUpdatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
