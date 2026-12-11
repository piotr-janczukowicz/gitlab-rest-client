package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectMergeRequestsListApprovedByIdsTest {

    @Test
    void of_shouldGiveText() {
        final GitLabProjectMergeRequestsListApprovedByIds value =
                GitLabProjectMergeRequestsListApprovedByIds.of("text");

        assertThat(value).isEqualTo(new GitLabProjectMergeRequestsListApprovedByIds.Text("text"));
    }

    @Test
    void of_shouldGiveIntegerValues() {
        final GitLabProjectMergeRequestsListApprovedByIds value =
                GitLabProjectMergeRequestsListApprovedByIds.of(List.of(1L, 2L));

        assertThat(value).isEqualTo(new GitLabProjectMergeRequestsListApprovedByIds.IntegerValues(List.of(1L, 2L)));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectMergeRequestsListApprovedByIds.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenIntegerValuesValuesIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitLabProjectMergeRequestsListApprovedByIds.IntegerValues(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }

    @Test
    void constructor_shouldRefuse_whenAIntegerValuesItemIsNull() {
        final Throwable thrown = catchThrowable(
                () -> new GitLabProjectMergeRequestsListApprovedByIds.IntegerValues(Arrays.asList(1L, null)));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("must not contain null elements");
    }

    @Test
    void constructor_shouldCopyIntegerValues_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L, 2L));
        final GitLabProjectMergeRequestsListApprovedByIds.IntegerValues value =
                new GitLabProjectMergeRequestsListApprovedByIds.IntegerValues(source);

        source.clear();

        assertThat(value.values()).isEqualTo(List.of(1L, 2L));
    }
}
