package io.github.piotr_janczukowicz.gitlab.api.releases;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectReleasesCreateMilestoneIdsTest {

    @Test
    void of_shouldGiveText() {
        final GitLabProjectReleasesCreateMilestoneIds value = GitLabProjectReleasesCreateMilestoneIds.of("text");

        assertThat(value).isEqualTo(new GitLabProjectReleasesCreateMilestoneIds.Text("text"));
    }

    @Test
    void of_shouldGiveIntegerValue() {
        final GitLabProjectReleasesCreateMilestoneIds value = GitLabProjectReleasesCreateMilestoneIds.of(2L);

        assertThat(value).isEqualTo(new GitLabProjectReleasesCreateMilestoneIds.IntegerValue(2L));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectReleasesCreateMilestoneIds.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
