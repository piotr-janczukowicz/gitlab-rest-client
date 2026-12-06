package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectRepositoryFilesDeleteFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenBranchIsNull() {
        final GitLabProjectRepositoryFilesDeleteFilterBuilder builder =
                GitLabProjectRepositoryFilesDeleteFilterBuilder.builder(
                                GitLabProjectRepositoryFilesDeleteFilterBuilder.builder()
                                        .branch("branch")
                                        .commitMessage("commit_message")
                                        .startBranch("start_branch")
                                        .authorEmail("author_email")
                                        .authorName("author_name")
                                        .lastCommitId("last_commit_id")
                                        .build())
                        .branch(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("branch");
    }

    @Test
    void constructor_shouldRefuseBlank_whenBranchIsBlank() {
        final GitLabProjectRepositoryFilesDeleteFilterBuilder builder =
                GitLabProjectRepositoryFilesDeleteFilterBuilder.builder(
                                GitLabProjectRepositoryFilesDeleteFilterBuilder.builder()
                                        .branch("branch")
                                        .commitMessage("commit_message")
                                        .startBranch("start_branch")
                                        .authorEmail("author_email")
                                        .authorName("author_name")
                                        .lastCommitId("last_commit_id")
                                        .build())
                        .branch(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("branch");
    }

    @Test
    void constructor_shouldRefuse_whenBranchIsTooShort() {
        final GitLabProjectRepositoryFilesDeleteFilterBuilder builder =
                GitLabProjectRepositoryFilesDeleteFilterBuilder.builder(
                                GitLabProjectRepositoryFilesDeleteFilterBuilder.builder()
                                        .branch("branch")
                                        .commitMessage("commit_message")
                                        .startBranch("start_branch")
                                        .authorEmail("author_email")
                                        .authorName("author_name")
                                        .lastCommitId("last_commit_id")
                                        .build())
                        .branch("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenBranchHasTheMinimumLength() {
        final GitLabProjectRepositoryFilesDeleteFilterBuilder builder =
                GitLabProjectRepositoryFilesDeleteFilterBuilder.builder(
                                GitLabProjectRepositoryFilesDeleteFilterBuilder.builder()
                                        .branch("branch")
                                        .commitMessage("commit_message")
                                        .startBranch("start_branch")
                                        .authorEmail("author_email")
                                        .authorName("author_name")
                                        .lastCommitId("last_commit_id")
                                        .build())
                        .branch("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenCommitMessageIsNull() {
        final GitLabProjectRepositoryFilesDeleteFilterBuilder builder =
                GitLabProjectRepositoryFilesDeleteFilterBuilder.builder(
                                GitLabProjectRepositoryFilesDeleteFilterBuilder.builder()
                                        .branch("branch")
                                        .commitMessage("commit_message")
                                        .startBranch("start_branch")
                                        .authorEmail("author_email")
                                        .authorName("author_name")
                                        .lastCommitId("last_commit_id")
                                        .build())
                        .commitMessage(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("commitMessage");
    }

    @Test
    void constructor_shouldRefuseBlank_whenCommitMessageIsBlank() {
        final GitLabProjectRepositoryFilesDeleteFilterBuilder builder =
                GitLabProjectRepositoryFilesDeleteFilterBuilder.builder(
                                GitLabProjectRepositoryFilesDeleteFilterBuilder.builder()
                                        .branch("branch")
                                        .commitMessage("commit_message")
                                        .startBranch("start_branch")
                                        .authorEmail("author_email")
                                        .authorName("author_name")
                                        .lastCommitId("last_commit_id")
                                        .build())
                        .commitMessage(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("commitMessage");
    }

    @Test
    void constructor_shouldRefuse_whenCommitMessageIsTooShort() {
        final GitLabProjectRepositoryFilesDeleteFilterBuilder builder =
                GitLabProjectRepositoryFilesDeleteFilterBuilder.builder(
                                GitLabProjectRepositoryFilesDeleteFilterBuilder.builder()
                                        .branch("branch")
                                        .commitMessage("commit_message")
                                        .startBranch("start_branch")
                                        .authorEmail("author_email")
                                        .authorName("author_name")
                                        .lastCommitId("last_commit_id")
                                        .build())
                        .commitMessage("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenCommitMessageHasTheMinimumLength() {
        final GitLabProjectRepositoryFilesDeleteFilterBuilder builder =
                GitLabProjectRepositoryFilesDeleteFilterBuilder.builder(
                                GitLabProjectRepositoryFilesDeleteFilterBuilder.builder()
                                        .branch("branch")
                                        .commitMessage("commit_message")
                                        .startBranch("start_branch")
                                        .authorEmail("author_email")
                                        .authorName("author_name")
                                        .lastCommitId("last_commit_id")
                                        .build())
                        .commitMessage("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectRepositoryFilesDeleteFilter filter =
                GitLabProjectRepositoryFilesDeleteFilterBuilder.builder()
                        .branch("branch")
                        .commitMessage("commit_message")
                        .startBranch("start_branch")
                        .authorEmail("author_email")
                        .authorName("author_name")
                        .lastCommitId("last_commit_id")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("branch", "branch"),
                        Map.entry("commit_message", "commit_message"),
                        Map.entry("start_branch", "start_branch"),
                        Map.entry("author_email", "author_email"),
                        Map.entry("author_name", "author_name"),
                        Map.entry("last_commit_id", "last_commit_id"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectRepositoryFilesDeleteFilter filter =
                GitLabProjectRepositoryFilesDeleteFilter.of("branch", "commit_message");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("branch", "branch"), Map.entry("commit_message", "commit_message"));
    }
}
