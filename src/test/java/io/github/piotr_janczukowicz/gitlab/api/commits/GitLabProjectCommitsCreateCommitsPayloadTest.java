package io.github.piotr_janczukowicz.gitlab.api.commits;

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
class GitLabProjectCommitsCreateCommitsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenBranchIsNull() {
        final GitLabProjectCommitsCreateCommitsPayloadBuilder builder =
                GitLabProjectCommitsCreateCommitsPayloadBuilder.builder(
                                CommitsCatalogFixtures.projectCommitsCreateCommitsPayload())
                        .branch(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("branch");
    }

    @Test
    void constructor_shouldRefuseNull_whenCommitMessageIsNull() {
        final GitLabProjectCommitsCreateCommitsPayloadBuilder builder =
                GitLabProjectCommitsCreateCommitsPayloadBuilder.builder(
                                CommitsCatalogFixtures.projectCommitsCreateCommitsPayload())
                        .commitMessage(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("commitMessage");
    }

    @Test
    void constructor_shouldCopyActions_whenSourceChanges() {
        final List<GitLabProjectCommitsCreateCommitsAction> source =
                new ArrayList<>(List.of(CommitsCatalogFixtures.projectCommitsCreateCommitsAction()));
        final GitLabProjectCommitsCreateCommitsPayload value = GitLabProjectCommitsCreateCommitsPayloadBuilder.builder(
                        CommitsCatalogFixtures.projectCommitsCreateCommitsPayload())
                .actions(source)
                .build();

        source.clear();

        assertThat(value.actions()).isEqualTo(List.of(CommitsCatalogFixtures.projectCommitsCreateCommitsAction()));
    }

    @Test
    void constructor_shouldRefuse_whenStartBranchWithStartSha() {
        final GitLabProjectCommitsCreateCommitsPayloadBuilder builder =
                GitLabProjectCommitsCreateCommitsPayloadBuilder.builder(
                                CommitsCatalogFixtures.projectCommitsCreateCommitsPayload())
                        .startBranch("item")
                        .startSha("item");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("startBranch and startSha must not both be given");
    }

    private static GitLabProjectCommitsCreateCommitsPayloadBuilder valid() {
        return GitLabProjectCommitsCreateCommitsPayloadBuilder.builder(
                CommitsCatalogFixtures.projectCommitsCreateCommitsPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "start branch without start sha",
                        valid().startBranch("item").startSha(null)),
                Arguments.of(
                        "start sha without start branch",
                        valid().startBranch(null).startSha("item")));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabProjectCommitsCreateCommitsPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
