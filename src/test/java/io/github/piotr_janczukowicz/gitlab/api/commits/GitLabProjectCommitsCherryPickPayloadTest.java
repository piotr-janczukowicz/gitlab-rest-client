package io.github.piotr_janczukowicz.gitlab.api.commits;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectCommitsCherryPickPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenBranchIsNull() {
        final GitLabProjectCommitsCherryPickPayloadBuilder builder =
                GitLabProjectCommitsCherryPickPayloadBuilder.builder(
                                CommitsCatalogFixtures.projectCommitsCherryPickPayload())
                        .branch(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("branch");
    }

    @Test
    void constructor_shouldRefuse_whenBranchIsTooShort() {
        final GitLabProjectCommitsCherryPickPayloadBuilder builder =
                GitLabProjectCommitsCherryPickPayloadBuilder.builder(
                                CommitsCatalogFixtures.projectCommitsCherryPickPayload())
                        .branch("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenBranchHasTheMinimumLength() {
        final GitLabProjectCommitsCherryPickPayloadBuilder builder =
                GitLabProjectCommitsCherryPickPayloadBuilder.builder(
                                CommitsCatalogFixtures.projectCommitsCherryPickPayload())
                        .branch("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
