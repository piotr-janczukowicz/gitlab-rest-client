package io.github.piotr_janczukowicz.gitlab.api.commits;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectCommitsRevertPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenBranchIsNull() {
        final GitLabProjectCommitsRevertPayloadBuilder builder = GitLabProjectCommitsRevertPayloadBuilder.builder(
                        CommitsCatalogFixtures.projectCommitsRevertPayload())
                .branch(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("branch");
    }

    @Test
    void constructor_shouldRefuse_whenBranchIsTooShort() {
        final GitLabProjectCommitsRevertPayloadBuilder builder = GitLabProjectCommitsRevertPayloadBuilder.builder(
                        CommitsCatalogFixtures.projectCommitsRevertPayload())
                .branch("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenBranchHasTheMinimumLength() {
        final GitLabProjectCommitsRevertPayloadBuilder builder = GitLabProjectCommitsRevertPayloadBuilder.builder(
                        CommitsCatalogFixtures.projectCommitsRevertPayload())
                .branch("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
