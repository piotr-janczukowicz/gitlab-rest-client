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
class GitLabProjectUpdatePayloadTest {

    @Test
    void constructor_shouldCopyTagList_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectUpdatePayload value = GitLabProjectUpdatePayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectUpdatePayload())
                .tagList(source)
                .build();

        source.clear();

        assertThat(value.tagList()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyTopics_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectUpdatePayload value = GitLabProjectUpdatePayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectUpdatePayload())
                .topics(source)
                .build();

        source.clear();

        assertThat(value.topics()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenMrDefaultTitleTemplateIsTooLong() {
        final GitLabProjectUpdatePayloadBuilder builder = GitLabProjectUpdatePayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectUpdatePayload())
                .mrDefaultTitleTemplate("x".repeat(101));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMrDefaultTitleTemplateHasTheMaximumLength() {
        final GitLabProjectUpdatePayloadBuilder builder = GitLabProjectUpdatePayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectUpdatePayload())
                .mrDefaultTitleTemplate("x".repeat(100));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyCiIdTokenSubClaimComponents_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectUpdatePayload value = GitLabProjectUpdatePayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectUpdatePayload())
                .ciIdTokenSubClaimComponents(source)
                .build();

        source.clear();

        assertThat(value.ciIdTokenSubClaimComponents()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenOnlyMirrorProtectedBranchesWithMirrorBranchRegex() {
        final GitLabProjectUpdatePayloadBuilder builder = GitLabProjectUpdatePayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectUpdatePayload())
                .onlyMirrorProtectedBranches(true)
                .mirrorBranchRegex("item");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("onlyMirrorProtectedBranches and mirrorBranchRegex must not both be given");
    }

    private static GitLabProjectUpdatePayloadBuilder valid() {
        return GitLabProjectUpdatePayloadBuilder.builder(ProjectsCatalogFixtures.projectUpdatePayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only mirror protected branches without mirror branch regex",
                        valid().onlyMirrorProtectedBranches(true).mirrorBranchRegex(null)),
                Arguments.of(
                        "mirror branch regex without only mirror protected branches",
                        valid().onlyMirrorProtectedBranches(null).mirrorBranchRegex("item")));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabProjectUpdatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
