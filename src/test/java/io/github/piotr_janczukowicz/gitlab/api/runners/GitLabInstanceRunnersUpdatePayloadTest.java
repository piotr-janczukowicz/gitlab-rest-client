package io.github.piotr_janczukowicz.gitlab.api.runners;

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
class GitLabInstanceRunnersUpdatePayloadTest {

    @Test
    void constructor_shouldCopyTagList_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabInstanceRunnersUpdatePayload value = GitLabInstanceRunnersUpdatePayloadBuilder.builder(
                        RunnersCatalogFixtures.instanceRunnersUpdatePayload())
                .description(null)
                .active(null)
                .paused(null)
                .runUntagged(null)
                .locked(null)
                .accessLevel(null)
                .maximumTimeout(null)
                .maintenanceNote(null)
                .tagList(source)
                .build();

        source.clear();

        assertThat(value.tagList()).isEqualTo(List.of("item-0"));
    }

    private static GitLabInstanceRunnersUpdatePayloadBuilder valid() {
        return GitLabInstanceRunnersUpdatePayloadBuilder.builder(RunnersCatalogFixtures.instanceRunnersUpdatePayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given",
                        valid().description(null)
                                .active(null)
                                .paused(null)
                                .tagList(null)
                                .runUntagged(null)
                                .locked(null)
                                .accessLevel(null)
                                .maximumTimeout(null)
                                .maintenanceNote(null),
                        "at least one of description, active, paused, tagList, runUntagged, locked, accessLevel, maximumTimeout or maintenanceNote is required"),
                Arguments.of(
                        "active with paused",
                        valid().active(true).paused(true),
                        "active and paused must not both be given"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitLabInstanceRunnersUpdatePayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only description is given",
                        valid().description("item")
                                .active(null)
                                .paused(null)
                                .tagList(null)
                                .runUntagged(null)
                                .locked(null)
                                .accessLevel(null)
                                .maximumTimeout(null)
                                .maintenanceNote(null)),
                Arguments.of(
                        "only active is given",
                        valid().description(null)
                                .active(true)
                                .paused(null)
                                .tagList(null)
                                .runUntagged(null)
                                .locked(null)
                                .accessLevel(null)
                                .maximumTimeout(null)
                                .maintenanceNote(null)),
                Arguments.of(
                        "only paused is given",
                        valid().description(null)
                                .active(null)
                                .paused(true)
                                .tagList(null)
                                .runUntagged(null)
                                .locked(null)
                                .accessLevel(null)
                                .maximumTimeout(null)
                                .maintenanceNote(null)),
                Arguments.of(
                        "only tag list is given",
                        valid().description(null)
                                .active(null)
                                .paused(null)
                                .tagList(List.of("item-0"))
                                .runUntagged(null)
                                .locked(null)
                                .accessLevel(null)
                                .maximumTimeout(null)
                                .maintenanceNote(null)),
                Arguments.of(
                        "only run untagged is given",
                        valid().description(null)
                                .active(null)
                                .paused(null)
                                .tagList(null)
                                .runUntagged(true)
                                .locked(null)
                                .accessLevel(null)
                                .maximumTimeout(null)
                                .maintenanceNote(null)),
                Arguments.of(
                        "only locked is given",
                        valid().description(null)
                                .active(null)
                                .paused(null)
                                .tagList(null)
                                .runUntagged(null)
                                .locked(true)
                                .accessLevel(null)
                                .maximumTimeout(null)
                                .maintenanceNote(null)),
                Arguments.of(
                        "only access level is given",
                        valid().description(null)
                                .active(null)
                                .paused(null)
                                .tagList(null)
                                .runUntagged(null)
                                .locked(null)
                                .accessLevel(GitLabInstanceRunnersUpdateAccessLevel.NOT_PROTECTED)
                                .maximumTimeout(null)
                                .maintenanceNote(null)),
                Arguments.of(
                        "only maximum timeout is given",
                        valid().description(null)
                                .active(null)
                                .paused(null)
                                .tagList(null)
                                .runUntagged(null)
                                .locked(null)
                                .accessLevel(null)
                                .maximumTimeout(1)
                                .maintenanceNote(null)),
                Arguments.of(
                        "only maintenance note is given",
                        valid().description(null)
                                .active(null)
                                .paused(null)
                                .tagList(null)
                                .runUntagged(null)
                                .locked(null)
                                .accessLevel(null)
                                .maximumTimeout(null)
                                .maintenanceNote("item")),
                Arguments.of("active without paused", valid().active(true).paused(null)),
                Arguments.of("paused without active", valid().active(null).paused(true)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabInstanceRunnersUpdatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
