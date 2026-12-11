package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectMergeRequestsListApproverIdsTest {

    @Test
    void of_shouldGiveText() {
        final GitLabProjectMergeRequestsListApproverIds value = GitLabProjectMergeRequestsListApproverIds.of("text");

        assertThat(value).isEqualTo(new GitLabProjectMergeRequestsListApproverIds.Text("text"));
    }

    @Test
    void of_shouldGiveIntegerValues() {
        final GitLabProjectMergeRequestsListApproverIds value =
                GitLabProjectMergeRequestsListApproverIds.of(List.of(1L, 2L));

        assertThat(value).isEqualTo(new GitLabProjectMergeRequestsListApproverIds.IntegerValues(List.of(1L, 2L)));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectMergeRequestsListApproverIds.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenIntegerValuesValuesIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitLabProjectMergeRequestsListApproverIds.IntegerValues(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }

    @Test
    void constructor_shouldRefuse_whenAIntegerValuesItemIsNull() {
        final Throwable thrown = catchThrowable(
                () -> new GitLabProjectMergeRequestsListApproverIds.IntegerValues(Arrays.asList(1L, null)));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("must not contain null elements");
    }

    @Test
    void constructor_shouldCopyIntegerValues_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L, 2L));
        final GitLabProjectMergeRequestsListApproverIds.IntegerValues value =
                new GitLabProjectMergeRequestsListApproverIds.IntegerValues(source);

        source.clear();

        assertThat(value.values()).isEqualTo(List.of(1L, 2L));
    }
}
