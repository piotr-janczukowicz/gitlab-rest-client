package io.github.piotr_janczukowicz.gitlab.api.userapplications;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserApplicationsUpdatePayloadTest {

    @Test
    void constructor_shouldRefuse_whenScopesIsTooShort() {
        final GitLabUserApplicationsUpdatePayloadBuilder builder = GitLabUserApplicationsUpdatePayloadBuilder.builder(
                        UserApplicationsCatalogFixtures.userApplicationsUpdatePayload())
                .scopes("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenScopesHasTheMinimumLength() {
        final GitLabUserApplicationsUpdatePayloadBuilder builder = GitLabUserApplicationsUpdatePayloadBuilder.builder(
                        UserApplicationsCatalogFixtures.userApplicationsUpdatePayload())
                .scopes("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
