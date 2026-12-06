package io.github.piotr_janczukowicz.gitlab.api.groupapplications;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupApplicationsUpdatePayloadTest {

    @Test
    void constructor_shouldRefuse_whenScopesIsTooShort() {
        final GitLabGroupApplicationsUpdatePayloadBuilder builder = GitLabGroupApplicationsUpdatePayloadBuilder.builder(
                        GroupApplicationsCatalogFixtures.groupApplicationsUpdatePayload())
                .scopes("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenScopesHasTheMinimumLength() {
        final GitLabGroupApplicationsUpdatePayloadBuilder builder = GitLabGroupApplicationsUpdatePayloadBuilder.builder(
                        GroupApplicationsCatalogFixtures.groupApplicationsUpdatePayload())
                .scopes("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
