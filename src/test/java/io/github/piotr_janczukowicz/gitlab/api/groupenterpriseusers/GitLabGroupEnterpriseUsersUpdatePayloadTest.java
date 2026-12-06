package io.github.piotr_janczukowicz.gitlab.api.groupenterpriseusers;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupEnterpriseUsersUpdatePayloadTest {

    @Test
    void constructor_shouldRefuse_whenProjectsLimitIsBelowTheMinimum() {
        final GitLabGroupEnterpriseUsersUpdatePayloadBuilder builder =
                GitLabGroupEnterpriseUsersUpdatePayloadBuilder.builder(
                                GroupEnterpriseUsersCatalogFixtures.groupEnterpriseUsersUpdatePayload())
                        .projectsLimit(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenProjectsLimitIsTheMinimum() {
        final GitLabGroupEnterpriseUsersUpdatePayloadBuilder builder =
                GitLabGroupEnterpriseUsersUpdatePayloadBuilder.builder(
                                GroupEnterpriseUsersCatalogFixtures.groupEnterpriseUsersUpdatePayload())
                        .projectsLimit(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
