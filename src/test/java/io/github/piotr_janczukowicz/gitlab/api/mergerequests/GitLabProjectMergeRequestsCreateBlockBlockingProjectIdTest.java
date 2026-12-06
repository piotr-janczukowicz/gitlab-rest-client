package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectMergeRequestsCreateBlockBlockingProjectIdTest {

    @Test
    void of_shouldGiveText() {
        final GitLabProjectMergeRequestsCreateBlockBlockingProjectId value =
                GitLabProjectMergeRequestsCreateBlockBlockingProjectId.of("text");

        assertThat(value).isEqualTo(new GitLabProjectMergeRequestsCreateBlockBlockingProjectId.Text("text"));
    }

    @Test
    void of_shouldGiveIntegerValue() {
        final GitLabProjectMergeRequestsCreateBlockBlockingProjectId value =
                GitLabProjectMergeRequestsCreateBlockBlockingProjectId.of(2L);

        assertThat(value).isEqualTo(new GitLabProjectMergeRequestsCreateBlockBlockingProjectId.IntegerValue(2L));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitLabProjectMergeRequestsCreateBlockBlockingProjectId.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
