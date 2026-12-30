package io.github.piotr_janczukowicz.gitlab.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class OrganizationsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationIsCopied() {
        final GitLabOrganization fixture = OrganizationsCatalogFixtures.organization();

        assertThat(GitLabOrganizationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationUserIsCopied() {
        final GitLabOrganizationUser fixture = OrganizationsCatalogFixtures.organizationUser();

        assertThat(GitLabOrganizationUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationsCreatePayloadIsCopied() {
        final GitLabOrganizationsCreatePayload fixture = OrganizationsCatalogFixtures.organizationsCreatePayload();

        assertThat(GitLabOrganizationsCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationsCreateTransferUserPayloadIsCopied() {
        final GitLabOrganizationsCreateTransferUserPayload fixture =
                OrganizationsCatalogFixtures.organizationsCreateTransferUserPayload();

        assertThat(GitLabOrganizationsCreateTransferUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationsCreateUserPayloadIsCopied() {
        final GitLabOrganizationsCreateUserPayload fixture =
                OrganizationsCatalogFixtures.organizationsCreateUserPayload();

        assertThat(GitLabOrganizationsCreateUserPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationsListUsersFilterIsCopied() {
        final GitLabOrganizationsListUsersFilter fixture = OrganizationsCatalogFixtures.organizationsListUsersFilter();

        assertThat(GitLabOrganizationsListUsersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationsUpdateUserPayloadIsCopied() {
        final GitLabOrganizationsUpdateUserPayload fixture =
                OrganizationsCatalogFixtures.organizationsUpdateUserPayload();

        assertThat(GitLabOrganizationsUpdateUserPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
