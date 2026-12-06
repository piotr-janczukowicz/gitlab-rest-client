package io.github.piotr_janczukowicz.gitlab.api.issuelinks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectIssueLinksCreateTargetProjectIdTest {

    @Test
    void of_shouldGiveText() {
        final GitLabProjectIssueLinksCreateTargetProjectId value =
                GitLabProjectIssueLinksCreateTargetProjectId.of("text");

        assertThat(value).isEqualTo(new GitLabProjectIssueLinksCreateTargetProjectId.Text("text"));
    }

    @Test
    void of_shouldGiveIntegerValue() {
        final GitLabProjectIssueLinksCreateTargetProjectId value = GitLabProjectIssueLinksCreateTargetProjectId.of(2L);

        assertThat(value).isEqualTo(new GitLabProjectIssueLinksCreateTargetProjectId.IntegerValue(2L));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectIssueLinksCreateTargetProjectId.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
