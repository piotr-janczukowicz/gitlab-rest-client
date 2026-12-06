package io.github.piotr_janczukowicz.gitlab.api.issuelinks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectIssueLinksCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenTargetProjectIdIsNull() {
        final GitLabProjectIssueLinksCreatePayloadBuilder builder = GitLabProjectIssueLinksCreatePayloadBuilder.builder(
                        IssueLinksCatalogFixtures.projectIssueLinksCreatePayload())
                .targetProjectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("targetProjectId");
    }

    @Test
    void constructor_shouldRefuseNull_whenTargetIssueIidIsNull() {
        final GitLabProjectIssueLinksCreatePayloadBuilder builder = GitLabProjectIssueLinksCreatePayloadBuilder.builder(
                        IssueLinksCatalogFixtures.projectIssueLinksCreatePayload())
                .targetIssueIid(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("targetIssueIid");
    }
}
