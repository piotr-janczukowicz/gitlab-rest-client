package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceMergeRequestsListApprovedByIdsTest {

    @Test
    void of_shouldGiveText() {
        final GitLabInstanceMergeRequestsListApprovedByIds value =
                GitLabInstanceMergeRequestsListApprovedByIds.of("text");

        assertThat(value).isEqualTo(new GitLabInstanceMergeRequestsListApprovedByIds.Text("text"));
    }

    @Test
    void of_shouldGiveIntegerValues() {
        final GitLabInstanceMergeRequestsListApprovedByIds value =
                GitLabInstanceMergeRequestsListApprovedByIds.of(List.of(1L, 2L));

        assertThat(value).isEqualTo(new GitLabInstanceMergeRequestsListApprovedByIds.IntegerValues(List.of(1L, 2L)));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabInstanceMergeRequestsListApprovedByIds.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenIntegerValuesValuesIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitLabInstanceMergeRequestsListApprovedByIds.IntegerValues(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }

    @Test
    void constructor_shouldRefuse_whenAIntegerValuesItemIsNull() {
        final Throwable thrown = catchThrowable(
                () -> new GitLabInstanceMergeRequestsListApprovedByIds.IntegerValues(Arrays.asList(1L, null)));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("must not contain null elements");
    }

    @Test
    void constructor_shouldCopyIntegerValues_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L, 2L));
        final GitLabInstanceMergeRequestsListApprovedByIds.IntegerValues value =
                new GitLabInstanceMergeRequestsListApprovedByIds.IntegerValues(source);

        source.clear();

        assertThat(value.values()).isEqualTo(List.of(1L, 2L));
    }
}
