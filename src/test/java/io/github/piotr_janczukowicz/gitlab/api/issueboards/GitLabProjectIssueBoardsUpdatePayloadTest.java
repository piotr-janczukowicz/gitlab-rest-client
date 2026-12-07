package io.github.piotr_janczukowicz.gitlab.api.issueboards;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectIssueBoardsUpdatePayloadTest {

    @Test
    void constructor_shouldRefuse_whenNameIsTooLong() {
        final GitLabProjectIssueBoardsUpdatePayloadBuilder builder =
                GitLabProjectIssueBoardsUpdatePayloadBuilder.builder(
                                IssueBoardsCatalogFixtures.projectIssueBoardsUpdatePayload())
                        .name("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMaximumLength() {
        final GitLabProjectIssueBoardsUpdatePayloadBuilder builder =
                GitLabProjectIssueBoardsUpdatePayloadBuilder.builder(
                                IssueBoardsCatalogFixtures.projectIssueBoardsUpdatePayload())
                        .name("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
