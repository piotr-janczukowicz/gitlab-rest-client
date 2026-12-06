package io.github.piotr_janczukowicz.gitlab.api.remotemirrors;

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
class GitLabProjectRemoteMirrorsCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitLabProjectRemoteMirrorsCreatePayloadBuilder builder =
                GitLabProjectRemoteMirrorsCreatePayloadBuilder.builder(
                                RemoteMirrorsCatalogFixtures.projectRemoteMirrorsCreatePayload())
                        .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }

    @Test
    void constructor_shouldCopyHostKeys_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectRemoteMirrorsCreatePayload value = GitLabProjectRemoteMirrorsCreatePayloadBuilder.builder(
                        RemoteMirrorsCatalogFixtures.projectRemoteMirrorsCreatePayload())
                .hostKeys(source)
                .build();

        source.clear();

        assertThat(value.hostKeys()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenOnlyProtectedBranchesWithMirrorBranchRegex() {
        final GitLabProjectRemoteMirrorsCreatePayloadBuilder builder =
                GitLabProjectRemoteMirrorsCreatePayloadBuilder.builder(
                                RemoteMirrorsCatalogFixtures.projectRemoteMirrorsCreatePayload())
                        .onlyProtectedBranches(true)
                        .mirrorBranchRegex("item");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("onlyProtectedBranches and mirrorBranchRegex must not both be given");
    }

    private static GitLabProjectRemoteMirrorsCreatePayloadBuilder valid() {
        return GitLabProjectRemoteMirrorsCreatePayloadBuilder.builder(
                RemoteMirrorsCatalogFixtures.projectRemoteMirrorsCreatePayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only protected branches without mirror branch regex",
                        valid().onlyProtectedBranches(true).mirrorBranchRegex(null)),
                Arguments.of(
                        "mirror branch regex without only protected branches",
                        valid().onlyProtectedBranches(null).mirrorBranchRegex("item")));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabProjectRemoteMirrorsCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
