package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectCreateManagedLicensePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectCreateManagedLicensePayloadBuilder builder =
                GitLabProjectCreateManagedLicensePayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateManagedLicensePayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenApprovalStatusIsNull() {
        final GitLabProjectCreateManagedLicensePayloadBuilder builder =
                GitLabProjectCreateManagedLicensePayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateManagedLicensePayload())
                        .approvalStatus(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("approvalStatus");
    }
}
