package io.github.piotr_janczukowicz.gitlab.api.commits;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectCommitsCreateCommitsActionTest {

    @Test
    void constructor_shouldRefuseNull_whenActionIsNull() {
        final GitLabProjectCommitsCreateCommitsActionBuilder builder =
                GitLabProjectCommitsCreateCommitsActionBuilder.builder(
                                CommitsCatalogFixtures.projectCommitsCreateCommitsAction())
                        .action(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("action");
    }

    @Test
    void constructor_shouldRefuseNull_whenFilePathIsNull() {
        final GitLabProjectCommitsCreateCommitsActionBuilder builder =
                GitLabProjectCommitsCreateCommitsActionBuilder.builder(
                                CommitsCatalogFixtures.projectCommitsCreateCommitsAction())
                        .filePath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filePath");
    }
}
