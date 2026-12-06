package io.github.piotr_janczukowicz.gitlab.api.releases;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectReleasesUpdateMilestoneIdsTest {

    @Test
    void of_shouldGiveText() {
        final GitLabProjectReleasesUpdateMilestoneIds value = GitLabProjectReleasesUpdateMilestoneIds.of("text");

        assertThat(value).isEqualTo(new GitLabProjectReleasesUpdateMilestoneIds.Text("text"));
    }

    @Test
    void of_shouldGiveIntegerValue() {
        final GitLabProjectReleasesUpdateMilestoneIds value = GitLabProjectReleasesUpdateMilestoneIds.of(2L);

        assertThat(value).isEqualTo(new GitLabProjectReleasesUpdateMilestoneIds.IntegerValue(2L));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectReleasesUpdateMilestoneIds.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
