package io.github.piotr_janczukowicz.gitlab.api.repositorysubmodules;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectRepositorySubmodulesUpdatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenCommitShaIsNull() {
        final GitLabProjectRepositorySubmodulesUpdatePayloadBuilder builder =
                GitLabProjectRepositorySubmodulesUpdatePayloadBuilder.builder(
                                RepositorySubmodulesCatalogFixtures.projectRepositorySubmodulesUpdatePayload())
                        .commitSha(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("commitSha");
    }

    @Test
    void constructor_shouldRefuseNull_whenBranchIsNull() {
        final GitLabProjectRepositorySubmodulesUpdatePayloadBuilder builder =
                GitLabProjectRepositorySubmodulesUpdatePayloadBuilder.builder(
                                RepositorySubmodulesCatalogFixtures.projectRepositorySubmodulesUpdatePayload())
                        .branch(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("branch");
    }
}
