package io.github.piotr_janczukowicz.gitlab.api.pullmirroring;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectPullMirroringUpdatePayloadTest {

    private static GitLabProjectPullMirroringUpdatePayloadBuilder valid() {
        return GitLabProjectPullMirroringUpdatePayloadBuilder.builder(
                PullMirroringCatalogFixtures.projectPullMirroringUpdatePayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given",
                        valid().enabled(null)
                                .url(null)
                                .authUser(null)
                                .authPassword(null)
                                .mirrorTriggerBuilds(null)
                                .onlyMirrorProtectedBranches(null)
                                .mirrorOverwritesDivergedBranches(null)
                                .mirrorBranchRegex(null),
                        "at least one of enabled, url, authUser, authPassword, mirrorTriggerBuilds, onlyMirrorProtectedBranches, mirrorOverwritesDivergedBranches or mirrorBranchRegex is required"),
                Arguments.of(
                        "only mirror protected branches with mirror branch regex",
                        valid().onlyMirrorProtectedBranches(true).mirrorBranchRegex("item"),
                        "onlyMirrorProtectedBranches and mirrorBranchRegex must not both be given"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitLabProjectPullMirroringUpdatePayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only enabled is given",
                        valid().enabled(true)
                                .url(null)
                                .authUser(null)
                                .authPassword(null)
                                .mirrorTriggerBuilds(null)
                                .onlyMirrorProtectedBranches(null)
                                .mirrorOverwritesDivergedBranches(null)
                                .mirrorBranchRegex(null)),
                Arguments.of(
                        "only url is given",
                        valid().enabled(null)
                                .url("item")
                                .authUser(null)
                                .authPassword(null)
                                .mirrorTriggerBuilds(null)
                                .onlyMirrorProtectedBranches(null)
                                .mirrorOverwritesDivergedBranches(null)
                                .mirrorBranchRegex(null)),
                Arguments.of(
                        "only auth user is given",
                        valid().enabled(null)
                                .url(null)
                                .authUser("item")
                                .authPassword(null)
                                .mirrorTriggerBuilds(null)
                                .onlyMirrorProtectedBranches(null)
                                .mirrorOverwritesDivergedBranches(null)
                                .mirrorBranchRegex(null)),
                Arguments.of(
                        "only auth password is given",
                        valid().enabled(null)
                                .url(null)
                                .authUser(null)
                                .authPassword("item")
                                .mirrorTriggerBuilds(null)
                                .onlyMirrorProtectedBranches(null)
                                .mirrorOverwritesDivergedBranches(null)
                                .mirrorBranchRegex(null)),
                Arguments.of(
                        "only mirror trigger builds is given",
                        valid().enabled(null)
                                .url(null)
                                .authUser(null)
                                .authPassword(null)
                                .mirrorTriggerBuilds(true)
                                .onlyMirrorProtectedBranches(null)
                                .mirrorOverwritesDivergedBranches(null)
                                .mirrorBranchRegex(null)),
                Arguments.of(
                        "only only mirror protected branches is given",
                        valid().enabled(null)
                                .url(null)
                                .authUser(null)
                                .authPassword(null)
                                .mirrorTriggerBuilds(null)
                                .onlyMirrorProtectedBranches(true)
                                .mirrorOverwritesDivergedBranches(null)
                                .mirrorBranchRegex(null)),
                Arguments.of(
                        "only mirror overwrites diverged branches is given",
                        valid().enabled(null)
                                .url(null)
                                .authUser(null)
                                .authPassword(null)
                                .mirrorTriggerBuilds(null)
                                .onlyMirrorProtectedBranches(null)
                                .mirrorOverwritesDivergedBranches(true)
                                .mirrorBranchRegex(null)),
                Arguments.of(
                        "only mirror branch regex is given",
                        valid().enabled(null)
                                .url(null)
                                .authUser(null)
                                .authPassword(null)
                                .mirrorTriggerBuilds(null)
                                .onlyMirrorProtectedBranches(null)
                                .mirrorOverwritesDivergedBranches(null)
                                .mirrorBranchRegex("item")),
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
            final String name, final GitLabProjectPullMirroringUpdatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toString_shouldMaskTheValue_whenAuthPasswordIsACredential() {
        final GitLabProjectPullMirroringUpdatePayload value = GitLabProjectPullMirroringUpdatePayloadBuilder.builder(
                        PullMirroringCatalogFixtures.projectPullMirroringUpdatePayload())
                .enabled(null)
                .url(null)
                .authUser(null)
                .mirrorTriggerBuilds(null)
                .onlyMirrorProtectedBranches(null)
                .mirrorOverwritesDivergedBranches(null)
                .mirrorBranchRegex(null)
                .authPassword("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("authPassword=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.authPassword()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
