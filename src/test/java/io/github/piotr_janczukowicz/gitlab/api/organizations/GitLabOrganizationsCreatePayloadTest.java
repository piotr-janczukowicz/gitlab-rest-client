package io.github.piotr_janczukowicz.gitlab.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrganizationsCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabOrganizationsCreatePayloadBuilder builder = GitLabOrganizationsCreatePayloadBuilder.builder(
                        OrganizationsCatalogFixtures.organizationsCreatePayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenPathIsNull() {
        final GitLabOrganizationsCreatePayloadBuilder builder = GitLabOrganizationsCreatePayloadBuilder.builder(
                        OrganizationsCatalogFixtures.organizationsCreatePayload())
                .path(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("path");
    }
}
