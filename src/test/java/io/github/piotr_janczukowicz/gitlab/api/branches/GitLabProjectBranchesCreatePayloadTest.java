package io.github.piotr_janczukowicz.gitlab.api.branches;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectBranchesCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenBranchIsNull() {
        final GitLabProjectBranchesCreatePayloadBuilder builder = GitLabProjectBranchesCreatePayloadBuilder.builder(
                        BranchesCatalogFixtures.projectBranchesCreatePayload())
                .branch(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("branch");
    }

    @Test
    void constructor_shouldRefuse_whenBranchIsTooShort() {
        final GitLabProjectBranchesCreatePayloadBuilder builder = GitLabProjectBranchesCreatePayloadBuilder.builder(
                        BranchesCatalogFixtures.projectBranchesCreatePayload())
                .branch("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenBranchHasTheMinimumLength() {
        final GitLabProjectBranchesCreatePayloadBuilder builder = GitLabProjectBranchesCreatePayloadBuilder.builder(
                        BranchesCatalogFixtures.projectBranchesCreatePayload())
                .branch("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenRefIsNull() {
        final GitLabProjectBranchesCreatePayloadBuilder builder = GitLabProjectBranchesCreatePayloadBuilder.builder(
                        BranchesCatalogFixtures.projectBranchesCreatePayload())
                .ref(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ref");
    }

    @Test
    void constructor_shouldRefuse_whenRefIsTooShort() {
        final GitLabProjectBranchesCreatePayloadBuilder builder = GitLabProjectBranchesCreatePayloadBuilder.builder(
                        BranchesCatalogFixtures.projectBranchesCreatePayload())
                .ref("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRefHasTheMinimumLength() {
        final GitLabProjectBranchesCreatePayloadBuilder builder = GitLabProjectBranchesCreatePayloadBuilder.builder(
                        BranchesCatalogFixtures.projectBranchesCreatePayload())
                .ref("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
