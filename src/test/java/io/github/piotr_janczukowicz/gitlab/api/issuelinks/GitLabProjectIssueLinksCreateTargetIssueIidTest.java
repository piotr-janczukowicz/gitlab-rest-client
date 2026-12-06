package io.github.piotr_janczukowicz.gitlab.api.issuelinks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectIssueLinksCreateTargetIssueIidTest {

    @Test
    void of_shouldGiveText() {
        final GitLabProjectIssueLinksCreateTargetIssueIid value =
                GitLabProjectIssueLinksCreateTargetIssueIid.of("text");

        assertThat(value).isEqualTo(new GitLabProjectIssueLinksCreateTargetIssueIid.Text("text"));
    }

    @Test
    void of_shouldGiveIntegerValue() {
        final GitLabProjectIssueLinksCreateTargetIssueIid value = GitLabProjectIssueLinksCreateTargetIssueIid.of(2L);

        assertThat(value).isEqualTo(new GitLabProjectIssueLinksCreateTargetIssueIid.IntegerValue(2L));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectIssueLinksCreateTargetIssueIid.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
