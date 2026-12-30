package io.github.piotr_janczukowicz.gitlab.api.projects;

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
class GitLabProjectCreateUserPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectCreateUserPayloadBuilder builder = GitLabProjectCreateUserPayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectCreateUserPayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldCopyTagList_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectCreateUserPayload value = GitLabProjectCreateUserPayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectCreateUserPayload())
                .tagList(source)
                .build();

        source.clear();

        assertThat(value.tagList()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyTopics_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectCreateUserPayload value = GitLabProjectCreateUserPayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectCreateUserPayload())
                .topics(source)
                .build();

        source.clear();

        assertThat(value.topics()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenMrDefaultTitleTemplateIsTooLong() {
        final GitLabProjectCreateUserPayloadBuilder builder = GitLabProjectCreateUserPayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectCreateUserPayload())
                .mrDefaultTitleTemplate("x".repeat(101));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMrDefaultTitleTemplateHasTheMaximumLength() {
        final GitLabProjectCreateUserPayloadBuilder builder = GitLabProjectCreateUserPayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectCreateUserPayload())
                .mrDefaultTitleTemplate("x".repeat(100));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    private static GitLabProjectCreateUserPayloadBuilder valid() {
        return GitLabProjectCreateUserPayloadBuilder.builder(ProjectsCatalogFixtures.projectCreateUserPayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "import url with template name",
                        valid().importUrl("item").templateName("item").templateProjectId(null),
                        "importUrl and templateName must not both be given"),
                Arguments.of(
                        "import url with template project id",
                        valid().importUrl("item")
                                .templateProjectId(3_000_000_000L)
                                .templateName(null),
                        "importUrl and templateProjectId must not both be given"),
                Arguments.of(
                        "template name with template project id",
                        valid().templateName("item")
                                .templateProjectId(3_000_000_000L)
                                .importUrl(null),
                        "templateName and templateProjectId must not both be given"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitLabProjectCreateUserPayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "import url without template name",
                        valid().importUrl("item").templateName(null).templateProjectId(null)),
                Arguments.of(
                        "template name without import url",
                        valid().importUrl(null).templateName("item").templateProjectId(null)),
                Arguments.of(
                        "import url without template project id",
                        valid().importUrl("item").templateProjectId(null).templateName(null)),
                Arguments.of(
                        "template project id without import url",
                        valid().importUrl(null)
                                .templateProjectId(3_000_000_000L)
                                .templateName(null)),
                Arguments.of(
                        "template name without template project id",
                        valid().templateName("item").templateProjectId(null).importUrl(null)),
                Arguments.of(
                        "template project id without template name",
                        valid().templateName(null)
                                .templateProjectId(3_000_000_000L)
                                .importUrl(null)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabProjectCreateUserPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
