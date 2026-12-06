package io.github.piotr_janczukowicz.gitlab.api.runners;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabInstanceRunnersCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenTokenIsNull() {
        final GitLabInstanceRunnersCreatePayloadBuilder builder = GitLabInstanceRunnersCreatePayloadBuilder.builder(
                        RunnersCatalogFixtures.instanceRunnersCreatePayload())
                .token(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("token");
    }

    @Test
    void constructor_shouldCopyTagList_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabInstanceRunnersCreatePayload value = GitLabInstanceRunnersCreatePayloadBuilder.builder(
                        RunnersCatalogFixtures.instanceRunnersCreatePayload())
                .tagList(source)
                .build();

        source.clear();

        assertThat(value.tagList()).isEqualTo(List.of("item-0"));
    }

    private static GitLabInstanceRunnersCreatePayloadBuilder valid() {
        return GitLabInstanceRunnersCreatePayloadBuilder.builder(RunnersCatalogFixtures.instanceRunnersCreatePayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "maintainer note with maintenance note",
                        valid().maintainerNote("item").maintenanceNote("item"),
                        "maintainerNote and maintenanceNote must not both be given"),
                Arguments.of(
                        "active with paused",
                        valid().active(true).paused(true),
                        "active and paused must not both be given"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitLabInstanceRunnersCreatePayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "maintainer note without maintenance note",
                        valid().maintainerNote("item").maintenanceNote(null)),
                Arguments.of(
                        "maintenance note without maintainer note",
                        valid().maintainerNote(null).maintenanceNote("item")),
                Arguments.of("active without paused", valid().active(true).paused(null)),
                Arguments.of("paused without active", valid().active(null).paused(true)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabInstanceRunnersCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabInstanceRunnersCreatePayload value = GitLabInstanceRunnersCreatePayloadBuilder.builder(
                        RunnersCatalogFixtures.instanceRunnersCreatePayload())
                .token("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("token=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.token()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
